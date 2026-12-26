package strafer;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;
import com.badlogic.gdx.utils.ScreenUtils;

import greenfoot.Greenfoot;
import greenfoot.GreenfootSound;

/** Runs the Greenfoot game inside libGDX: draws it at its own 1200 x 600 and fits that into the window. */
public class StraferGame extends ApplicationAdapter {
    public static final int WIDTH = 1200, HEIGHT = 600;
    private static final float STEP = Ceas.PAS / 1000;

    private final boolean romanian, touch, waitForClick;
    private final Runnable exit;
    private SpriteBatch batch;
    private FrameBuffer screen;
    private OrthographicCamera game, window;
    private TouchPads pads;
    private float owed = 0, x, y, scale;

    /**
     * @param romanian     the original texts instead of the English ones
     * @param touch        show buttons on the screen
     * @param waitForClick no sound before the first key or click (browsers block it)
     * @param exit         what the game's own Exit button does
     */
    public StraferGame(boolean romanian, boolean touch, boolean waitForClick, Runnable exit) { this.romanian = romanian; this.touch = touch; this.waitForClick = waitForClick; this.exit = exit; }

    @Override public void create() {
        batch = new SpriteBatch();
        screen = new FrameBuffer(Pixmap.Format.RGB888, WIDTH, HEIGHT, false);
        game = new OrthographicCamera();
        game.setToOrtho(true, WIDTH, HEIGHT);
        window = new OrthographicCamera();
        if (touch) pads = new TouchPads();
        GreenfootSound.allowed = !waitForClick;
        Greenfoot.translate(romanian ? null : English::translate);
        Greenfoot.onStop(exit);
        Gdx.input.setInputProcessor(new Keys());
        resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Greenfoot.setWorld(new StartScreen());
    }

    @Override public void resize(int w, int h) {
        if (w == 0 || h == 0) return;
        window.setToOrtho(false, w, h);
        scale = Math.min(w / (float) WIDTH, h / (float) HEIGHT);
        x = Math.round((w - WIDTH * scale) / 2);
        y = Math.round((h - HEIGHT * scale) / 2);
        Texture.TextureFilter f = scale == Math.round(scale) ? Texture.TextureFilter.Nearest : Texture.TextureFilter.Linear;
        screen.getColorBufferTexture().setFilter(f, f);
        if (pads != null) pads.resize(w, h);
    }

    @Override public void render() {
        owed = Math.min(owed + Gdx.graphics.getDeltaTime(), 0.1f);
        if (pads != null) pads.update();
        for (; owed >= STEP; owed -= STEP) { Ceas.pas(); Greenfoot.step(); }

        screen.begin();
        ScreenUtils.clear(1, 1, 1, 1);
        batch.setProjectionMatrix(game.combined);
        batch.begin();
        Greenfoot.draw(batch);
        batch.end();
        screen.end();

        Gdx.gl.glViewport(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
        ScreenUtils.clear(0, 0, 0, 1);
        batch.setColor(1, 1, 1, 1);
        batch.setProjectionMatrix(window.combined);
        batch.begin();
        batch.draw(screen.getColorBufferTexture(), x, y, WIDTH * scale, HEIGHT * scale, 0, 0, WIDTH, HEIGHT, false, true);
        batch.end();
        if (pads != null) pads.draw(window.combined);
    }

    @Override public void pause() { Greenfoot.pause(); }
    @Override public void dispose() { Greenfoot.dispose(); batch.dispose(); screen.dispose(); if (pads != null) pads.dispose(); }

    private class Keys extends InputAdapter {
        private void at(int sx, int sy, boolean click) {
            int gx = (int) ((sx - x) / scale), gy = (int) ((sy - (Gdx.graphics.getHeight() - HEIGHT * scale - y)) / scale);
            Greenfoot.mouse(gx, gy, click);
        }
        @Override public boolean keyDown(int code) { GreenfootSound.allowed = true; return Greenfoot.keyDown(code); }
        @Override public boolean keyUp(int code) { return Greenfoot.keyUp(code); }
        @Override public boolean mouseMoved(int sx, int sy) { at(sx, sy, false); return true; }
        @Override public boolean touchDown(int sx, int sy, int pointer, int button) {
            GreenfootSound.allowed = true;
            if (pads == null || !pads.down(sx, sy, pointer)) at(sx, sy, false);
            return true;
        }
        @Override public boolean touchDragged(int sx, int sy, int pointer) {
            if (pads == null || !pads.dragged(sx, sy, pointer)) at(sx, sy, false);
            return true;
        }
        @Override public boolean touchUp(int sx, int sy, int pointer, int button) {
            if (pads == null || !pads.up(pointer)) at(sx, sy, true);   // Greenfoot counts a click when the button comes up
            return true;
        }
        @Override public boolean touchCancelled(int sx, int sy, int pointer, int button) { if (pads != null) pads.up(pointer); return true; }
    }
}
