package strafer;

import greenfoot.Anim;
import greenfoot.GreenfootImage;

import java.util.ArrayList;
import java.util.List;

/** Same as the GifImage class of the Greenfoot project, but the frames were unpacked beforehand by tools/convert_assets.py. */
public class GifImage {
    private final GreenfootImage[] images;
    private final int[] delay;
    private int currentIndex = 0;
    private long time = Ceas.acum();
    private boolean pause = false;

    public GifImage(String file) {
        Anim a = Anim.of(file);
        images = new GreenfootImage[a.frames];
        for (int i = 0; i < a.frames; i++) images[i] = a.frame(i);
        delay = a.delay;
    }

    public List<GreenfootImage> getImages() {
        ArrayList<GreenfootImage> list = new ArrayList<>(images.length);
        for (GreenfootImage i : images) list.add(i);
        return list;
    }
    public void pause() { pause = true; }
    public void resume() { pause = false; time = Ceas.acum(); }
    public boolean isRunning() { return !pause; }

    public GreenfootImage getCurrentImage() {
        long delta = Ceas.acum() - time;
        while (delta >= delay[currentIndex] && !pause) {
            delta -= delay[currentIndex];
            time += delay[currentIndex];
            currentIndex = (currentIndex + 1) % images.length;
        }
        return images[currentIndex];
    }
}
