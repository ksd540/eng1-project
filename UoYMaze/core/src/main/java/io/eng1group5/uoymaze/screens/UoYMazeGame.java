package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Responsible for handling multiple screens.
 * The create() method is the entry point to the game.
 */
public class UoYMazeGame extends Game {

    protected SpriteBatch batch;
    protected ShapeRenderer shapeRenderer;
    protected BitmapFont font;
    protected BitmapFont boldFont;
    protected BitmapFont italicFont;
    protected BitmapFont outlinedFont;

    /**
     * Entry point of maze game. Called when the game is first started.
     */
    @Override
    public void create() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        font = new BitmapFont(Gdx.files.internal("UoYMaze/assets/fonts/CascadiaCode32.fnt"));
        boldFont = new BitmapFont(Gdx.files.internal("UoYMaze/assets/fonts/CascadiaCode42Bold.fnt"));
        italicFont = new BitmapFont(Gdx.files.internal("UoYMaze/assets/fonts/CascadiaCode25Italic.fnt"));
        outlinedFont = new BitmapFont(Gdx.files.internal("UoYMaze/assets/fonts/CascadiaCode25WhiteOutlined.fnt"));

        setScreen(new StartScreen(this));
        super.render();
    }

    /**
     * Called continuously to allow the screen to be redrawn for animation
     */
    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        font.dispose();
        boldFont.dispose();
        italicFont.dispose();
    }
}
