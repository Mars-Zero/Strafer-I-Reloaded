package greenfoot;

/** Same as greenfoot.Color: red, green, blue and alpha from 0 to 255. */
public class Color {
    public static final Color BLACK = new Color(0, 0, 0);
    public static final Color WHITE = new Color(255, 255, 255);
    public static final Color RED = new Color(255, 0, 0);
    public static final Color GREEN = new Color(0, 255, 0);
    public static final Color BLUE = new Color(0, 0, 255);

    private final int r, g, b, a;

    public Color(int r, int g, int b) { this(r, g, b, 255); }
    public Color(int r, int g, int b, int a) { this.r = r; this.g = g; this.b = b; this.a = a; }

    public int getRed() { return r; }
    public int getGreen() { return g; }
    public int getBlue() { return b; }
    public int getAlpha() { return a; }

    /** The colour as libGDX pixmaps store it: RGBA8888. */
    int rgba() { return r << 24 | g << 16 | b << 8 | a; }
}
