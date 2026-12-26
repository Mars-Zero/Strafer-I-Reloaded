package greenfoot;

import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Same behaviour as Greenfoot's World. Actors act and are drawn in the order in which they were added. */
public abstract class World {
    final ArrayList<Actor> actors = new ArrayList<>();
    private final int width, height;
    private GreenfootImage background;
    private final LinkedHashMap<Long, Text> texts = new LinkedHashMap<>();

    private static final class Text { String text; GreenfootImage image; int x, y; }

    public World(int width, int height, int cellSize) { this.width = width; this.height = height; }

    public void act() { }
    public void started() { }
    public void stopped() { }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getCellSize() { return 1; }

    public void addObject(Actor a, int x, int y) {
        if (a.world == this) return;
        if (a.world != null) a.world.removeObject(a);
        actors.add(a);
        a.place(this, x, y);
    }
    public void removeObject(Actor a) {
        if (a == null || a.world != this) return;
        actors.remove(a);
        a.world = null;
    }
    public void removeObjects(Collection<? extends Actor> list) { for (Actor a : new ArrayList<>(list)) removeObject(a); }

    @SuppressWarnings("unchecked")
    public <A> List<A> getObjects(Class<A> cls) {
        List<A> out = new ArrayList<>();
        for (Actor a : actors) if (cls == null || cls.isInstance(a)) out.add((A) a);
        return out;
    }
    public int numberOfObjects() { return actors.size(); }

    public void setBackground(String file) { setBackground(new GreenfootImage(file)); }
    public void setBackground(GreenfootImage i) {
        if (i != null && (i.getWidth() < width || i.getHeight() < height)) {   // small pictures are repeated
            GreenfootImage all = new GreenfootImage(width, height);
            for (int x = 0; x < width; x += i.getWidth()) for (int y = 0; y < height; y += i.getHeight()) all.drawImage(i, x, y);
            i = all;
        }
        background = i;
    }
    public GreenfootImage getBackground() {
        if (background == null) background = new GreenfootImage(width, height);
        return background;
    }

    public void showText(String text, int x, int y) {
        text = Greenfoot.translated(text);
        long key = (long) x << 32 | y;
        if (text == null || text.isEmpty()) { texts.remove(key); return; }
        Text t = texts.get(key);
        if (t != null && t.text.equals(text)) return;
        t = new Text();
        t.text = text; t.x = x; t.y = y;
        t.image = new GreenfootImage(text, 25, Color.WHITE, null, Color.BLACK);
        texts.put(key, t);
    }

    /** One step of the simulation. */
    void step() {
        try { act(); } catch (RuntimeException e) { Greenfoot.report(this, e); }
        for (Actor a : new ArrayList<>(actors)) if (a.world == this) {
            try { a.act(); } catch (RuntimeException e) { Greenfoot.report(a, e); }
        }
    }
    void draw(Batch batch) {
        if (background != null) background.draw(batch, 0, 0, 0, width, height);
        for (Actor a : actors) {
            GreenfootImage i = a.getImage();
            if (i != null) i.draw(batch, a.getX() - i.getWidth() / 2, a.getY() - i.getHeight() / 2, a.getRotation(), 0, 0);
        }
        for (Map.Entry<Long, Text> e : texts.entrySet()) {
            Text t = e.getValue();
            t.image.draw(batch, t.x - t.image.getWidth() / 2, t.y - t.image.getHeight() / 2, 0, 0, 0);
        }
    }
    /** The topmost actor at a point. */
    Actor at(int x, int y) {
        for (int i = actors.size() - 1; i >= 0; i--) if (actors.get(i).covers(x, y)) return actors.get(i);
        return null;
    }
}
