package greenfoot;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * A picture file (or pixels drawn by the game) and its textures.
 * Textures are made when they are first drawn. When they take too much memory, the ones that were not drawn for the
 * longest time are thrown away and made again when needed: the animated backgrounds alone would need 300 MB.
 */
final class Sheet {
    private static final int TILE = 2048;                       // bigger pictures are cut up, old phones can't take them whole
    private static final long BUDGET = 160L * 1024 * 1024;
    private static final HashMap<String, Sheet> files = new HashMap<>();
    private static final ArrayList<Sheet> loaded = new ArrayList<>();
    private static long used = 0, clock = 0;

    final String path;
    int width, height;
    int[] pixels;                                               // RGBA8888; null for a file until somebody asks
    private TextureRegion[] tiles;
    private int across;
    private long lastDrawn;

    private Sheet(String path, int width, int height, int[] pixels) {
        this.path = path; this.width = width; this.height = height; this.pixels = pixels;
    }

    static Sheet file(String path, int width, int height) {
        Sheet s = files.get(path);
        if (s == null) files.put(path, s = new Sheet(path, width, height, null));
        return s;
    }
    static Sheet blank(int width, int height) { return new Sheet(null, width, height, new int[width * height]); }

    /** Call after changing the pixels. */
    void changed() { unload(); loaded.remove(this); }

    int[] read() {
        if (pixels != null) return pixels;
        Pixmap p = new Pixmap(Gdx.files.internal(path));
        int[] out = new int[width * height];
        for (int y = 0, i = 0; y < height; y++) for (int x = 0; x < width; x++) out[i++] = p.getPixel(x, y);
        p.dispose();
        return out;                                             // not kept: files are only read back once in a while
    }

    private void load() {
        Pixmap all;
        if (pixels != null) {
            all = new Pixmap(width, height, Pixmap.Format.RGBA8888);
            all.setBlending(Pixmap.Blending.None);
            for (int y = 0, i = 0; y < height; y++) for (int x = 0; x < width; x++) all.drawPixel(x, y, pixels[i++]);
        } else all = new Pixmap(Gdx.files.internal(path));
        across = (width + TILE - 1) / TILE;
        int down = (height + TILE - 1) / TILE;
        tiles = new TextureRegion[across * down];
        for (int j = 0; j < down; j++) for (int i = 0; i < across; i++) {
            int w = Math.min(TILE, width - i * TILE), h = Math.min(TILE, height - j * TILE);
            Pixmap part = all;
            if (tiles.length > 1) {
                part = new Pixmap(w, h, Pixmap.Format.RGBA8888);
                part.setBlending(Pixmap.Blending.None);
                part.drawPixmap(all, 0, 0, i * TILE, j * TILE, w, h);
            }
            Texture t = new Texture(part);
            t.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
            tiles[j * across + i] = new TextureRegion(t);
            if (part != all) part.dispose();
        }
        all.dispose();
        loaded.add(this);
        used += (long) width * height * 4;
    }
    private void unload() {
        if (tiles == null) return;
        for (TextureRegion t : tiles) t.getTexture().dispose();
        tiles = null;
        used -= (long) width * height * 4;
    }

    /** Once per frame: forget old textures while there are too many, and drawn-by-the-game pictures nobody shows any more. */
    static void tidy() {
        clock++;
        for (int i = loaded.size() - 1; i >= 0; i--) {
            Sheet s = loaded.get(i);
            if (s.path == null && clock - s.lastDrawn > 240) { s.unload(); loaded.remove(i); }
        }
        while (used > BUDGET) {
            Sheet old = null;
            for (Sheet s : loaded) if (old == null || s.lastDrawn < old.lastDrawn) old = s;
            if (old == null || clock - old.lastDrawn < 2) return;
            old.unload();
            loaded.remove(old);
        }
    }
    static void forgetAll() {
        for (Sheet s : loaded) s.unload();
        loaded.clear();
        files.clear();
    }

    /**
     * Draws part (sx, sy, sw, sh) of the sheet into the rectangle x, y, w, h, with y pointing down as in Greenfoot.
     * The rectangle turns by `turn` degrees around (cx, cy); a picture that doesn't turn can be cut off at 0..clipW, 0..clipH.
     */
    void draw(Batch batch, int sx, int sy, int sw, int sh, float x, float y, float w, float h, int turn, float cx, float cy, int clipW, int clipH) {
        if (w <= 0 || h <= 0) return;
        if (tiles == null) load();
        lastDrawn = clock;
        float kx = w / sw, ky = h / sh;
        for (int j = sy / TILE; j <= (sy + sh - 1) / TILE; j++) for (int i = sx / TILE; i <= (sx + sw - 1) / TILE; i++) {
            float a = Math.max(sx, i * TILE), b = Math.max(sy, j * TILE), c = Math.min(sx + sw, (i + 1) * TILE), d = Math.min(sy + sh, (j + 1) * TILE);
            if (clipW > 0) {
                a = Math.max(a, sx - x / kx); b = Math.max(b, sy - y / ky);
                c = Math.min(c, sx + (clipW - x) / kx); d = Math.min(d, sy + (clipH - y) / ky);
            }
            if (c <= a || d <= b) continue;
            Texture t = tiles[j * across + i].getTexture();
            float dx = x + (a - sx) * kx, dy = y + (b - sy) * ky, dw = (c - a) * kx, dh = (d - b) * ky;
            float u = (a - i * TILE) / t.getWidth(), v = (b - j * TILE) / t.getHeight(), u2 = (c - i * TILE) / t.getWidth(), v2 = (d - j * TILE) / t.getHeight();
            cut.setTexture(t);
            cut.setRegion(u, v2, u2, v);                        // upside down, because the camera's y points down
            cut.flip(false, false);
            batch.draw(cut, dx, dy, cx - dx, cy - dy, dw, dh, 1, 1, turn);
        }
    }
    private static final TextureRegion cut = new TextureRegion();
}
