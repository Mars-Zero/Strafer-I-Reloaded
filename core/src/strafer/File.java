package strafer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

/**
 * Stands in for java.io.File, which the original used for save\save.txt. The save now lives in libGDX preferences:
 * a small file in the user's folder on a computer, browser storage on the web. Only what the game calls is here.
 */
class File {
    private final String name;

    File(String name) { this.name = name.replace('\\', '/'); }

    private static Preferences store() { return Gdx.app.getPreferences("strafer-1"); }

    boolean mkdir() { return false; }                              // "the folder was already there"
    boolean createNewFile() {
        if (store().contains(name)) return false;
        write("");
        return true;
    }
    boolean delete() {
        boolean was = store().contains(name);
        store().remove(name);
        store().flush();
        return was;
    }
    String read() { return store().getString(name, ""); }
    void write(String text) { store().putString(name, text); store().flush(); }
}
