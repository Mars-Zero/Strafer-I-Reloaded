package greenfoot;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;

/** Writes text into pixels. The letters come from assets/fonts/text.png: ASCII 32 to 126, white on transparent, in cells. */
final class Letters {
    private static final int CELL = 32, COLUMNS = 16, BASE = 25;  // drawn for Greenfoot's size 25, scaled for others
    private static byte[] ink;
    private static int[] advance;
    private static int sheetWidth;

    private static void load() {
        if (ink != null) return;
        Pixmap p = new Pixmap(Gdx.files.internal("fonts/text.png"));
        sheetWidth = p.getWidth();
        ink = new byte[sheetWidth * p.getHeight()];
        for (int y = 0; y < p.getHeight(); y++) for (int x = 0; x < sheetWidth; x++) ink[y * sheetWidth + x] = (byte) (p.getPixel(x, y) & 255);
        p.dispose();
        String[] w = Gdx.files.internal("fonts/text.txt").readString("UTF-8").trim().split(",");
        advance = new int[w.length];
        for (int i = 0; i < w.length; i++) advance[i] = Integer.parseInt(w[i]);
    }
    private static int glyph(char c) { return c < 32 || c > 126 ? '?' - 32 : c - 32; }

    static int width(String s, int size, boolean outline) {
        load();
        int w = 0;
        for (int i = 0; i < s.length(); i++) w += advance[glyph(s.charAt(i))];
        return (int) Math.ceil(w * size / (float) BASE) + (outline ? 2 : 0);
    }
    static int height(int size, boolean outline) { return size + (outline ? 2 : 0); }

    static void write(int[] to, int w, int h, String s, int size, Color front, Color outline) {
        load();
        if (outline != null) for (int dx = 0; dx < 3; dx++) for (int dy = 0; dy < 3; dy++) if (dx != 1 || dy != 1) line(to, w, h, s, size, outline, dx, dy);
        line(to, w, h, s, size, front, outline != null ? 1 : 0, outline != null ? 1 : 0);
    }
    private static void line(int[] to, int w, int h, String s, int size, Color c, int x0, int y0) {
        float k = size / (float) BASE, x = x0;
        for (int n = 0; n < s.length(); n++) {
            int g = glyph(s.charAt(n)), gx = g % COLUMNS * CELL, gy = g / COLUMNS * CELL, wide = Math.round(CELL * k);
            for (int j = 0; j < size + 4 && y0 + j < h; j++) for (int i = 0; i < wide; i++) {
                int px = Math.round(x) + i;
                if (px >= w) break;
                int sx = (int) ((i + .5f) / k), sy = (int) ((j + .5f) / k);
                if (sx >= CELL || sy >= CELL) continue;
                int a = ink[(gy + sy) * sheetWidth + gx + sx] & 255;
                if (a > 0) to[(y0 + j) * w + px] = GreenfootImage.over(c.rgba(), to[(y0 + j) * w + px], a);
            }
            x += advance[g] * k;
        }
    }
}
