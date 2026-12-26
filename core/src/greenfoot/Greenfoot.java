package greenfoot;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

/** The Greenfoot class the game talks to, and the part that runs it: steps, keys and mouse. */
public class Greenfoot {
    private static final Random random = new Random();
    private static final HashMap<Integer, String> names = new HashMap<>();
    private static final HashSet<String> held = new HashSet<>(), pressed = new HashSet<>();
    private static final ArrayDeque<String> typed = new ArrayDeque<>();
    private static final MouseInfo mouse = new MouseInfo();
    private static World world;
    private static Runnable onStop = () -> { };

    private static boolean moved, clicked, movedNext, clickedNext;
    private static Actor over, clickedOn;

    static {
        for (int c = 0; c < 26; c++) names.put(Input.Keys.A + c, String.valueOf((char) ('a' + c)));
        for (int d = 0; d < 10; d++) names.put(Input.Keys.NUM_0 + d, String.valueOf(d));
        names.put(Input.Keys.UP, "up"); names.put(Input.Keys.DOWN, "down"); names.put(Input.Keys.LEFT, "left"); names.put(Input.Keys.RIGHT, "right");
        names.put(Input.Keys.SPACE, "space"); names.put(Input.Keys.ENTER, "enter"); names.put(Input.Keys.ESCAPE, "escape");
    }

    // ---------------------------------------------------------------- what the game uses
    public static void setWorld(World w) { if (w != null) world = w; }
    public static World getWorld() { return world; }
    public static int getRandomNumber(int limit) { return random.nextInt(limit); }
    /** A key that was tapped between two steps counts as held for one step, so quick taps are never lost. */
    public static boolean isKeyDown(String key) { return held.contains(key) || pressed.contains(key); }
    public static String getKey() { return typed.poll(); }
    public static MouseInfo getMouseInfo() { return mouse; }
    public static boolean mouseMoved(Object o) { return moved && (o == null || o == over); }
    public static boolean mouseClicked(Object o) { return clicked && (o == null || o == clickedOn); }
    public static void playSound(String file) { new GreenfootSound(file).play(); }
    public static void start() { }
    public static void stop() { onStop.run(); }

    // ---------------------------------------------------------------- the translation
    private static java.util.function.UnaryOperator<String> words;
    /** Gives every text the game shows to this function first, and uses the English pictures. null: as in the original. */
    public static void translate(java.util.function.UnaryOperator<String> f) { words = f; }
    static boolean isTranslated() { return words != null; }
    static String translated(String text) { return words == null || text == null ? text : words.apply(text); }

    // ---------------------------------------------------------------- what the launcher uses
    public static void onStop(Runnable r) { onStop = r; }
    public static boolean keyDown(int code) { String k = names.get(code); if (k != null) press(k); return k != null; }
    public static boolean keyUp(int code) { String k = names.get(code); if (k != null) release(k); return k != null; }
    public static void press(String key) { if (held.add(key)) { pressed.add(key); if (typed.size() < 8) typed.add(key); } }
    public static void release(String key) { held.remove(key); }
    public static void releaseAll() { held.clear(); pressed.clear(); }
    public static void mouse(int x, int y, boolean click) {
        mouse.x = x; mouse.y = y; mouse.button = click ? 1 : 0;
        movedNext = true;
        clickedNext |= click;
    }

    /** Runs the simulation once. */
    public static void step() {
        World now = world;
        moved = movedNext; clicked = clickedNext;
        movedNext = clickedNext = false;
        if (moved || clicked) over = now.at(mouse.x, mouse.y);
        if (clicked) clickedOn = over;
        now.step();
        pressed.clear();
        if (world != now) { typed.clear(); moved = clicked = false; over = clickedOn = null; }
    }
    /** A mistake in one actor is written down; the game goes on. */
    static void report(Object who, RuntimeException e) { Gdx.app.error("Strafer", "Error in " + who.getClass().getName(), e); }
    public static void draw(Batch batch) { if (world != null) world.draw(batch); Sheet.tidy(); }
    public static void pause() { releaseAll(); GreenfootSound.quiet(); }
    public static void dispose() { Sheet.forgetAll(); GreenfootSound.forgetAll(); Anim.forgetAll(); world = null; }
}
