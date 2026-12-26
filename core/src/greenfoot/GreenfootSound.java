package greenfoot;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

import java.util.HashMap;

/** Short sounds are .mp3 in the original and may overlap; the long .wav tunes are music, one copy of each. */
public class GreenfootSound {
    private static final HashMap<String, Sound> sounds = new HashMap<>();
    private static final HashMap<String, Music> tunes = new HashMap<>();
    /** Browsers only allow sound after the player has pressed something. */
    public static boolean allowed = true;

    private final String file;
    private final boolean tune;
    private float volume = 1;

    public GreenfootSound(String name) {
        tune = name.endsWith(".wav");
        file = "sounds/" + name.substring(0, name.lastIndexOf('.')) + ".mp3";
    }
    private Music music() {
        Music m = tunes.get(file);
        if (m == null) tunes.put(file, m = Gdx.audio.newMusic(Gdx.files.internal(file)));
        return m;
    }

    public void play() {
        if (!allowed) return;
        if (tune) {
            Music m = music();
            if (m.isPlaying()) return;
            m.setVolume(volume);
            m.play();
        } else {
            Sound s = sounds.get(file);
            if (s == null) sounds.put(file, s = Gdx.audio.newSound(Gdx.files.internal(file)));
            s.play(volume);
        }
    }
    public void playLoop() { if (allowed && tune) { music().setLooping(true); play(); } }
    public void stop() { if (tune && tunes.containsKey(file)) music().stop(); }
    public void pause() { if (tune && tunes.containsKey(file)) music().pause(); }
    public boolean isPlaying() { return tune && tunes.containsKey(file) && music().isPlaying(); }
    public void setVolume(int percent) {
        volume = Math.max(0, Math.min(100, percent)) / 100f;
        if (tune && tunes.containsKey(file)) music().setVolume(volume);
    }
    public int getVolume() { return Math.round(volume * 100); }

    static void forgetAll() {
        for (Sound s : sounds.values()) s.dispose();
        for (Music m : tunes.values()) m.dispose();
        sounds.clear();
        tunes.clear();
    }
    static void quiet() { for (Music m : tunes.values()) if (m.isPlaying()) m.pause(); }
}
