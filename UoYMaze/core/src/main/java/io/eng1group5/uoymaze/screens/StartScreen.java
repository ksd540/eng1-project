package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;

/**
 * The start screen
 * Shown once at start of game.
 * Once space key is pressed, replace this screen with the game screen.
 */
public class StartScreen implements Screen {

    private final Texture backgroundImage;
    // UoYMazeGame GAME is responsible for handling multiple screens
    private final UoYMazeGame GAME;

    public StartScreen(UoYMazeGame game) {
        this.GAME = game;
        backgroundImage = new Texture("assets/maps/startScreenBackground.png");
    }

    @Override
    public void show(){
        // Automatically called when this screen becomes the current screen

        // Listen for the user to press the space key
        // When it is pressed, set the screen to the game screen
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.SPACE) {
                    GAME.setScreen(new GameScreen(GAME));
                    GAME.render();
                }
                return true;
            }
        });
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        GAME.batch.begin();

        // Set background image
        GAME.batch.draw(backgroundImage, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        // Write text on top of background image
        GAME.boldFont.draw(GAME.batch, "UoY Maze Escape!", Gdx.graphics.getWidth() * .30f,
            Gdx.graphics.getHeight() * .85f);

        GAME.font.draw(GAME.batch, "Escape the maze by finding Central Hall.", Gdx.graphics.getWidth() * .10f,
            Gdx.graphics.getHeight() * .65f);

        GAME.italicFont.draw(GAME.batch, "Remember that ducks enjoy seeds, and that the damp can make you disorientated.",
            Gdx.graphics.getWidth() * .05f, Gdx.graphics.getHeight() * .5f, Gdx.graphics.getWidth()*0.9f,
            1, true);

        GAME.font.draw(GAME.batch, "You have 5 minutes! Press space to play.", Gdx.graphics.getWidth() * .10f,
            Gdx.graphics.getHeight() * .15f);

        GAME.batch.end();
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide(){
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose() {}
}
