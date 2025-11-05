package io.eng1group5.uoymaze.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;

public class PauseScreen implements Screen {

    private final UoYMazeGame GAME;
    private final Texture backgroundImage;
    private final GameScreen pausedGameScreen;

    public PauseScreen(UoYMazeGame game, GameScreen pausedGameScreen) {
        this.GAME = game;
        this.pausedGameScreen = pausedGameScreen;
        backgroundImage = new Texture("UoYMaze/assets/maps/startScreenBackground.png");
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.SPACE) {
                    GAME.setScreen(pausedGameScreen);
                    GAME.render();
                }
                return true;
            }
        });
    }

    @Override
    public void render(float delta) {
        GAME.batch.begin();
        GAME.batch.draw(backgroundImage, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        GAME.font.draw(GAME.batch, "Game Paused", Gdx.graphics.getWidth() * 0.4f, Gdx.graphics.getHeight() * 0.8f);
        GAME.font.draw(GAME.batch, "press space to resume", Gdx.graphics.getWidth() * 0.3f,
                Gdx.graphics.getHeight() * 0.7f);
        GAME.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
        this.dispose();
    }

    @Override
    public void dispose() {
    }

}
