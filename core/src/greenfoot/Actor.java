package greenfoot;

import java.util.ArrayList;
import java.util.List;

/** Same behaviour as Greenfoot's Actor: whole-number positions with y pointing down, and collisions between (turned) image boxes. */
public abstract class Actor {
    World world;
    private int x, y, rotation;
    private GreenfootImage image;

    // the box around the image; its corners as well when it is turned
    private boolean fresh;
    private int left, top, right, bottom;
    private final int[] cornerX = new int[4], cornerY = new int[4];

    public void act() { }
    protected void addedToWorld(World world) { }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getRotation() { return rotation; }
    public World getWorld() { return world; }
    public GreenfootImage getImage() { return image; }

    public void setImage(String file) { setImage(new GreenfootImage(file)); }
    public void setImage(GreenfootImage i) {
        if (i == image) return;
        image = i;
        fresh = false;
    }

    public void setLocation(int nx, int ny) {
        if (world != null) {                                      // Greenfoot keeps actors inside the world
            nx = Math.max(0, Math.min(world.getWidth() - 1, nx));
            ny = Math.max(0, Math.min(world.getHeight() - 1, ny));
        }
        if (nx == x && ny == y) return;
        x = nx; y = ny;
        fresh = false;
    }
    public void setRotation(int r) {
        r %= 360;
        if (r < 0) r += 360;
        if (r != rotation) { rotation = r; fresh = false; }
    }
    public void turn(int by) { setRotation(rotation + by); }
    public void turnTowards(int tx, int ty) { setRotation((int) Math.toDegrees(Math.atan2(ty - y, tx - x))); }
    public void move(int distance) {
        double a = Math.toRadians(rotation);
        setLocation((int) Math.round(x + Math.cos(a) * distance), (int) Math.round(y + Math.sin(a) * distance));
    }
    public boolean isAtEdge() { return world != null && (x <= 0 || y <= 0 || x >= world.getWidth() - 1 || y >= world.getHeight() - 1); }

    // ---------------------------------------------------------------- collisions
    private void box() {
        if (fresh) return;
        fresh = true;
        int w = image == null ? 0 : image.getWidth(), h = image == null ? 0 : image.getHeight();
        if (rotation % 90 == 0) {
            if (rotation % 180 != 0) { int t = w; w = h; h = t; }
            left = x + (1 - w - 1) / 2;
            top = y + (1 - h - 1) / 2;
            right = left + w;
            bottom = top + h;
            cornerX[0] = cornerX[3] = left; cornerX[1] = cornerX[2] = right - 1;
            cornerY[0] = cornerY[1] = top; cornerY[2] = cornerY[3] = bottom - 1;
            return;
        }
        double a = Math.toRadians(rotation), cos = Math.cos(a), sin = Math.sin(a);
        left = top = Integer.MAX_VALUE;
        right = bottom = Integer.MIN_VALUE;
        for (int i = 0; i < 4; i++) {
            double px = (i == 0 || i == 3 ? -1 : 1) * w / 2.0, py = (i < 2 ? -1 : 1) * h / 2.0;
            cornerX[i] = (int) Math.round(x + px * cos - py * sin);
            cornerY[i] = (int) Math.round(y + px * sin + py * cos);
            left = Math.min(left, cornerX[i]); right = Math.max(right, cornerX[i] + 1);
            top = Math.min(top, cornerY[i]); bottom = Math.max(bottom, cornerY[i] + 1);
        }
    }
    /** Is the other box completely on the outer side of one of my edges? */
    private static boolean outside(Actor me, Actor o) {
        for (int v = 0; v < 4; v++) {
            int v1 = (v + 1) & 3, ex = me.cornerX[v1] - me.cornerX[v], ey = me.cornerY[v1] - me.cornerY[v];
            boolean all = true;
            for (int i = 0; i < 4 && all; i++) {
                long side = (long) ex * (o.cornerY[i] - me.cornerY[v]) - (long) ey * (o.cornerX[i] - me.cornerX[v]);
                if (side >= 0) all = false;
            }
            if (all) return true;
        }
        return false;
    }
    protected boolean intersects(Actor o) {
        if (image == null) return o.image == null ? x == o.x && y == o.y : o.covers(x, y);
        if (o.image == null) return covers(o.x, o.y);
        box();
        o.box();
        if (left >= o.right || right <= o.left || top >= o.bottom || bottom <= o.top) return false;
        return rotation == 0 && o.rotation == 0 || !outside(this, o) && !outside(o, this);
    }
    /** Is this point of the world on the image? */
    boolean covers(int px, int py) {
        if (image == null) return false;
        box();
        if (px < left || px >= right || py < top || py >= bottom) return false;
        if (rotation % 90 == 0) return true;
        for (int v = 0; v < 4; v++) {
            int v1 = (v + 1) & 3;
            if ((long) (cornerX[v1] - cornerX[v]) * (py - cornerY[v]) - (long) (cornerY[v1] - cornerY[v]) * (px - cornerX[v]) < 0) return false;
        }
        return true;
    }

    private Actor touching(Class<?> cls) {
        if (world == null) return null;
        for (Actor a : world.actors) if (a != this && (cls == null || cls.isInstance(a)) && intersects(a)) return a;
        return null;
    }
    protected boolean isTouching(Class<?> cls) { return touching(cls) != null; }
    protected Actor getOneIntersectingObject(Class<?> cls) { return touching(cls); }
    protected void removeTouching(Class<?> cls) {                  // one of them, like Greenfoot
        Actor a = touching(cls);
        if (a != null) world.removeObject(a);
    }
    @SuppressWarnings("unchecked")
    protected <A> List<A> getIntersectingObjects(Class<A> cls) {
        List<A> out = new ArrayList<>();
        if (world != null) for (Actor a : world.actors) if (a != this && (cls == null || cls.isInstance(a)) && intersects(a)) out.add((A) a);
        return out;
    }
    protected Actor getOneObjectAtOffset(int dx, int dy, Class<?> cls) {
        if (world != null) for (Actor a : world.actors) if (a != this && (cls == null || cls.isInstance(a)) && a.covers(x + dx, y + dy)) return a;
        return null;
    }

    void place(World w, int px, int py) {
        world = w;
        fresh = false;
        x = Integer.MIN_VALUE;                                     // so that setLocation always applies the limits
        setLocation(px, py);
        addedToWorld(w);
    }
}
