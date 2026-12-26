package greenfoot;

import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.ArrayList;

/**
 * An image of an actor or a background. Works like the one in Greenfoot, with one difference inside: images made from
 * the same file share their pixels until one of them is drawn on.
 */
public class GreenfootImage {
    private Sheet sheet;
    private int sx, sy, sw, sh;                                  // which part of the sheet
    private int width, height;                                   // how big it is after scale()
    private int transparency = 255;
    private Color color = Color.BLACK;
    private ArrayList<Pasted> pasted;                            // big images drawn on this one

    private static final class Pasted {
        Sheet sheet; int sx, sy, sw, sh, x, y, w, h;
        boolean same(Pasted o) { return sheet == o.sheet && sx == o.sx && sy == o.sy && x == o.x && y == o.y && w == o.w && h == o.h; }
    }

    public GreenfootImage(String file) { this(Anim.of(file), 0); }

    public GreenfootImage(int width, int height) {
        sheet = Sheet.blank(Math.max(1, width), Math.max(1, height));
        sw = this.width = sheet.width;
        sh = this.height = sheet.height;
    }

    public GreenfootImage(GreenfootImage o) {
        sheet = o.sheet; sx = o.sx; sy = o.sy; sw = o.sw; sh = o.sh; width = o.width; height = o.height;
        transparency = o.transparency; color = o.color;
        if (sheet.path == null) own();
        if (o.pasted != null) pasted = new ArrayList<>(o.pasted);
    }

    /** One line of text, `size` pixels high. */
    public GreenfootImage(String text, int size, Color front, Color back) { this(Greenfoot.translated(text), size, front, back, null); }

    public GreenfootImage(String text, int size, Color front, Color back, Color outline) {
        this(Letters.width(text, size, outline != null), Letters.height(size, outline != null));
        if (back != null && back.getAlpha() > 0) { setColor(back); fill(); }
        Letters.write(sheet.pixels, width, height, text, size, front, outline);
    }

    /** Frame n of an animation. */
    GreenfootImage(Anim a, int n) {
        sheet = a.sheet(n); sx = a.x(n); sy = a.y(n); sw = width = a.width; sh = height = a.height;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setTransparency(int t) { transparency = Math.max(0, Math.min(255, t)); }
    public int getTransparency() { return transparency; }
    public void setColor(Color c) { color = c; }
    public Color getColor() { return color; }

    public void scale(int w, int h) {
        if (pasted != null) flatten();
        width = Math.max(1, w);
        height = Math.max(1, h);
    }

    // ---------------------------------------------------------------- drawing on it
    /** Makes sure this image has pixels of its own, at its present size. */
    private void own() {
        if (sheet.path == null && sx == 0 && sy == 0 && sw == width && sh == height && sheet.width == width && sheet.height == height && !shared) return;
        Sheet mine = Sheet.blank(width, height);
        blend(mine.pixels, width, height, sheet, sx, sy, sw, sh, 0, 0, width, height, 255);
        sheet = mine; sx = sy = 0; sw = width; sh = height; shared = false;
    }
    private boolean shared = false;

    private void flatten() {
        own();
        ArrayList<Pasted> list = pasted;
        pasted = null;
        if (list != null) for (Pasted p : list) blend(sheet.pixels, width, height, p.sheet, p.sx, p.sy, p.sw, p.sh, p.x, p.y, p.w, p.h, 255);
        sheet.changed();
    }

    public void fill() { fillRect(0, 0, width, height); }

    public void clear() {
        flatten();
        java.util.Arrays.fill(sheet.pixels, 0);
        sheet.changed();
    }

    public void fillRect(int x, int y, int w, int h) {
        flatten();
        int c = color.rgba();
        for (int j = Math.max(0, y); j < Math.min(height, y + h); j++)
            for (int i = Math.max(0, x); i < Math.min(width, x + w); i++) sheet.pixels[j * width + i] = over(c, sheet.pixels[j * width + i], 255);
        sheet.changed();
    }

    public void drawRect(int x, int y, int w, int h) {
        fillRect(x, y, w + 1, 1);
        fillRect(x, y + h, w + 1, 1);
        fillRect(x, y + 1, 1, h - 1);
        fillRect(x + w, y + 1, 1, h - 1);
    }

    public void drawImage(GreenfootImage o, int x, int y) {
        if (o.pasted != null) o.flatten();
        if ((long) o.width * o.height > 40000 && o.sheet.path != null) {
            // Big pictures are remembered and drawn on top, instead of mixing half a million pixels every frame.
            Pasted p = new Pasted();
            p.sheet = o.sheet; p.sx = o.sx; p.sy = o.sy; p.sw = o.sw; p.sh = o.sh; p.x = x; p.y = y; p.w = o.width; p.h = o.height;
            if (pasted == null) pasted = new ArrayList<>();
            for (int i = pasted.size() - 1; i >= 0; i--) if (pasted.get(i).same(p)) pasted.remove(i);
            pasted.add(p);
            return;
        }
        flatten();
        blend(sheet.pixels, width, height, o.sheet, o.sx, o.sy, o.sw, o.sh, x, y, o.width, o.height, o.transparency);
        sheet.changed();
    }

    private static void blend(int[] to, int tw, int th, Sheet from, int sx, int sy, int sw, int sh, int x, int y, int w, int h, int alpha) {
        int[] px = from.read();
        for (int j = Math.max(0, -y); j < h && y + j < th; j++) {
            int row = (sy + j * sh / h) * from.width + sx;
            for (int i = Math.max(0, -x); i < w && x + i < tw; i++) {
                int at = (y + j) * tw + x + i;
                to[at] = over(px[row + i * sw / w], to[at], alpha);
            }
        }
    }
    /** Colour a on top of colour b. */
    static int over(int a, int b, int alpha) {
        int aa = (a & 255) * alpha / 255, ba = b & 255;
        if (aa == 255) return a;
        if (aa == 0) return b;
        int rest = ba * (255 - aa) / 255, out = aa + rest;
        int r = ((a >>> 24) * aa + (b >>> 24) * rest) / out, g = ((a >>> 16 & 255) * aa + (b >>> 16 & 255) * rest) / out, l = ((a >>> 8 & 255) * aa + (b >>> 8 & 255) * rest) / out;
        return r << 24 | g << 16 | l << 8 | out;
    }

    // ---------------------------------------------------------------- showing it
    /** With its top left corner at (x, y), turned clockwise around its middle. */
    void draw(Batch batch, float x, float y, int turn, int clipW, int clipH) {
        batch.setColor(1, 1, 1, transparency / 255f);
        float cx = x + width / 2f, cy = y + height / 2f;
        sheet.draw(batch, sx, sy, sw, sh, x, y, width, height, turn, cx, cy, turn == 0 ? clipW : 0, clipH);
        if (pasted != null) for (Pasted p : pasted)
            p.sheet.draw(batch, p.sx, p.sy, p.sw, p.sh, x + p.x, y + p.y, p.w, p.h, turn, cx, cy, turn == 0 ? clipW : 0, clipH);
    }
}
