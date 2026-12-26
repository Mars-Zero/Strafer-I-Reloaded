package strafer.web;

import com.github.xpenatan.gdx.teavm.backends.web.WebApplication;
import com.github.xpenatan.gdx.teavm.backends.web.WebApplicationConfiguration;

import org.teavm.jso.JSBody;

import strafer.StraferGame;

public class WebLauncher {
    public static void main(String[] args) {
        WebApplicationConfiguration config = new WebApplicationConfiguration("canvas");
        config.width = 0;                                          // as big as the page
        config.height = 0;
        config.storagePrefix = "strafer-1-";
        config.localStoragePrefix = "strafer-1";
        new WebApplication(new StraferGame(romanian(), touch(), true, WebLauncher::leave), config);
    }

    /** The address with ?lang=ro shows the original texts. */
    @JSBody(script = "return /[?&]lang=ro\\b/.test(location.search);")
    private static native boolean romanian();

    @JSBody(script = "return matchMedia('(pointer: coarse)').matches || /[?&]touch\\b/.test(location.search);")
    private static native boolean touch();

    /** The Exit button in the menu: the page decides what it means. */
    @JSBody(script = "if (window.straferExit) window.straferExit(); else history.back();")
    private static native void leave();
}
