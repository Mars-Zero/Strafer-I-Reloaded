package strafer;

/**
 * The game's clock ("ceas"), in milliseconds. It moves on with every step, about 14.3 ms each, instead of following the
 * real one. The original adds an asteroid when the elapsed time is a multiple of 20 ms, which worked because Greenfoot's
 * steps are a little irregular. A screen redraws so evenly that this could be true every time, or never. So the steps are
 * made a little irregular here on purpose.
 */
public class Ceas {
    /** project.greenfoot has simulation.speed=51, which Greenfoot turns into this many milliseconds per step. */
    static final float PAS = 14.3f;
    private static double timp = 1000;

    static void pas() { timp += PAS + (Math.random() - 0.5) * 6; }
    static long acum() { return (long) timp; }
}
