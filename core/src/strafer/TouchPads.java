package strafer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;

import greenfoot.Greenfoot;
import greenfoot.World;

/**
 * Buttons for phones, only in the levels: the menus are tapped directly.
 * Left pad: move (WASD). Right pad on the planet: look that way (arrows) and use the weapon. In the ship: a fire button.
 * The small button switches between laser (space) and sword (Q), once the sword is found. The two bars pause (P).
 */
class TouchPads {
    private static final String[] LOOK = {"right", "down", "left", "up"};
    private final ShapeRenderer shapes = new ShapeRenderer();
    private float w, h, size;
    private int left = -1, right = -1, small = -1;                 // which finger is on which pad
    private int moveX, moveY, look = -1;                           // look: 0 to 3 as in LOOK, 4 for the ship's fire button
    private boolean laser = true, ship, on;

    void resize(int width, int height) { w = width; h = height; size = Math.min(w * 0.13f, h * 0.24f); }

    /** Called before every picture: which buttons does this screen need? */
    void update() {
        World now = Greenfoot.getWorld();
        ship = now instanceof Nivel1 || now instanceof EndlessSpace;
        on = now instanceof Niveluri;
        if (!on) { left = right = small = -1; walk(0, 0); aim(-1); }
        if (!hasSword()) laser = true;
    }
    private static boolean hasSword() { return Astroneer.iteme.contains("sabie"); }

    private float leftX() { return size * 1.25f; }
    private float rightX() { return w - size * 1.25f; }
    private float padY() { return h - size * 1.3f; }
    private static boolean near(float x, float y, float cx, float cy, float r) { return (x - cx) * (x - cx) + (y - cy) * (y - cy) < r * r; }

    boolean down(int x, int y, int finger) {
        if (!on) return false;
        if (near(x, y, leftX(), padY(), size * 1.35f)) { left = finger; walkTowards(x, y); return true; }
        if (near(x, y, rightX(), padY(), size * 1.35f)) { right = finger; aimTowards(x, y); return true; }
        if (!ship && hasSword() && near(x, y, rightX(), padY() - size * 1.9f, size * 0.5f)) { small = finger; int now = look; aim(-1); laser = !laser; aim(now); return true; }
        if (near(x, y, w - size * 0.6f, size * 0.5f, size * 0.5f)) { small = finger; Greenfoot.press("p"); Greenfoot.release("p"); return true; }
        return false;
    }
    boolean dragged(int x, int y, int finger) {
        if (finger == left) { walkTowards(x, y); return true; }
        if (finger == right) { aimTowards(x, y); return true; }
        return finger == small;
    }
    boolean up(int finger) {
        if (finger == left) { left = -1; walk(0, 0); return true; }
        if (finger == right) { right = -1; aim(-1); return true; }
        if (finger == small) { small = -1; return true; }
        return false;
    }

    /** Eight directions. */
    private void walkTowards(float x, float y) {
        float dx = x - leftX(), dy = y - padY();
        if (dx * dx + dy * dy < size * size * 0.04f) { walk(0, 0); return; }
        walk(Math.abs(dx) > Math.abs(dy) * 0.45f ? (dx > 0 ? 1 : -1) : 0, Math.abs(dy) > Math.abs(dx) * 0.45f ? (dy > 0 ? 1 : -1) : 0);
    }
    private void walk(int x, int y) {
        if (x != moveX) { if (moveX != 0) Greenfoot.release(moveX > 0 ? "d" : "a"); if (x != 0) Greenfoot.press(x > 0 ? "d" : "a"); moveX = x; }
        if (y != moveY) { if (moveY != 0) Greenfoot.release(moveY > 0 ? "s" : "w"); if (y != 0) Greenfoot.press(y > 0 ? "s" : "w"); moveY = y; }
    }
    private void aimTowards(float x, float y) {
        float dx = x - rightX(), dy = y - padY();
        aim(ship ? 4 : Math.abs(dx) >= Math.abs(dy) ? (dx >= 0 ? 0 : 2) : dy >= 0 ? 1 : 3);
    }
    private void aim(int to) {
        if (to == look) return;
        if (look >= 0 && look < 4) Greenfoot.release(LOOK[look]);
        if (to >= 0 && to < 4) Greenfoot.press(LOOK[to]);
        String weapon = laser || to == 4 || look == 4 ? "space" : "q";
        if (to >= 0) Greenfoot.press(weapon); else Greenfoot.release(weapon);
        look = to;
    }

    void draw(Matrix4 camera) {
        if (!on) return;
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shapes.setProjectionMatrix(camera);
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        float y = h - padY();
        pad(leftX(), y, moveX > 0, moveY > 0, moveX < 0, moveY < 0);
        if (ship) {
            shapes.setColor(1, 1, 1, look == 4 ? 0.55f : 0.2f);
            shapes.circle(rightX(), y, size * 0.8f, 40);
            shapes.setColor(0.3f, 0.85f, 0.95f, 0.9f);
            shapes.rect(rightX() - size * 0.4f, y - size * 0.07f, size * 0.8f, size * 0.14f);
        } else pad(rightX(), y, look == 0, look == 1, look == 2, look == 3);
        if (!ship && hasSword()) {
            float bx = rightX(), by = y + size * 1.9f, s = size * 0.4f;
            box(bx, by, s, false);
            shapes.setColor(laser ? 0.3f : 0.95f, laser ? 0.85f : 0.95f, 0.95f, 0.9f);
            shapes.rect(bx - s * 0.6f, by - s * 0.14f, s * 1.2f, s * 0.28f);
            if (!laser) shapes.rect(bx - s * 0.4f, by - s * 0.4f, s * 0.2f, s * 0.8f);   // the sword has a guard
        }
        float px = w - size * 0.6f, py = h - size * 0.5f;
        shapes.setColor(1, 1, 1, 0.6f);
        shapes.rect(px - size * 0.18f, py - size * 0.2f, size * 0.12f, size * 0.4f);
        shapes.rect(px + size * 0.06f, py - size * 0.2f, size * 0.12f, size * 0.4f);
        shapes.end();
    }
    private void box(float cx, float cy, float s, boolean lit) {
        shapes.setColor(1, 1, 1, lit ? 0.55f : 0.2f);
        shapes.rect(cx - s, cy - s, s * 2, s * 2);
    }
    private void pad(float cx, float cy, boolean r, boolean d, boolean l, boolean u) {
        float s = size * 0.38f, k = size * 0.8f, t = s * 0.45f;
        box(cx + k, cy, s, r); box(cx, cy - k, s, d); box(cx - k, cy, s, l); box(cx, cy + k, s, u);
        shapes.setColor(0.07f, 0.05f, 0.1f, 0.8f);
        shapes.triangle(cx + k - t, cy - t, cx + k - t, cy + t, cx + k + t, cy);
        shapes.triangle(cx - t, cy - k + t, cx + t, cy - k + t, cx, cy - k - t);
        shapes.triangle(cx - k + t, cy - t, cx - k + t, cy + t, cx - k - t, cy);
        shapes.triangle(cx - t, cy + k - t, cx + t, cy + k - t, cx, cy + k + t);
    }
    void dispose() { shapes.dispose(); }
}
