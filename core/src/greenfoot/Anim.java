package greenfoot;

import com.badlogic.gdx.Gdx;

import java.util.HashMap;

/** What tools/convert_assets.py wrote about each picture: size, frames, how long each frame stays, and where it is. */
public final class Anim {
    private static HashMap<String, Anim> all;

    public final int width, height, frames;
    public final int[] delay;                                    // milliseconds
    private final String[] files;                                // one strip for all frames, or one file per frame
    private final int columns;

    private Anim(String[] f) {
        width = Integer.parseInt(f[1]);
        height = Integer.parseInt(f[2]);
        columns = Integer.parseInt(f[3]);
        String[] d = f[4].split(",");
        frames = d.length;
        delay = new int[frames];
        for (int i = 0; i < frames; i++) delay[i] = Integer.parseInt(d[i]);
        files = f[5].split(",");
    }

    public static Anim of(String name) {
        if (all == null) {
            all = new HashMap<>();
            for (String line : Gdx.files.internal("images/index.txt").readString("UTF-8").split("\n")) {
                if (line.trim().isEmpty()) continue;
                String[] f = line.trim().split("\\|");
                all.put(f[0], new Anim(f));
            }
        }
        Anim a = Greenfoot.isTranslated() ? all.get("en:" + name) : null;   // pictures with text have an English version
        if (a == null) a = all.get(name);
        if (a == null) throw new IllegalArgumentException("No such picture: " + name + ". Run tools/convert_assets.py after adding one.");
        return a;
    }
    static void forgetAll() { all = null; }

    public GreenfootImage frame(int n) { return new GreenfootImage(this, n); }

    Sheet sheet(int n) {
        if (files.length > 1) return Sheet.file("images/" + files[n], width, height);
        int rows = (frames + columns - 1) / columns;
        return Sheet.file("images/" + files[0], width * columns, height * rows);
    }
    int x(int n) { return files.length > 1 ? 0 : n % columns * width; }
    int y(int n) { return files.length > 1 ? 0 : n / columns * height; }
}
