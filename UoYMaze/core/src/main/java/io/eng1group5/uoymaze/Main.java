package io.eng1group5.uoymaze;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Main extends ApplicationAdapter {

    private OrthographicCamera camera;
    private TiledMap map;
    private OrthogonalTiledMapRenderer mapRenderer;
    private ShapeRenderer shapeRenderer;
    private final float tileSize = 32f;
    private final float playerSize = tileSize * 0.8f;
    private float playerX = tileSize;
    private float playerY = tileSize;
    private float moveSpeed = 120f;
    private boolean gameWon = false;
    private SpriteBatch batch;
    private BitmapFont font;

    @Override
    public void create() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 640, 480);
        map = new TmxMapLoader().load("maps/maze.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map, 1f);
        shapeRenderer = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.setColor(Color.YELLOW);
        font.getData().setScale(2f);
        int spawnTileX = 48;
        int spawnTileY = 1;
        playerX = spawnTileX * tileSize + tileSize / 2f;
        playerY = spawnTileY * tileSize + tileSize / 2f;
        camera.position.set(playerX, playerY, 0);
        camera.update();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        if (!gameWon) {
            handleInput(delta);
        }
        camera.position.set(playerX, playerY, 0);
        camera.update();
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        mapRenderer.setView(camera);
        mapRenderer.render();
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLUE);
        shapeRenderer.rect(
            playerX - playerSize / 2f,
            playerY - playerSize / 2f,
            playerSize,
            playerSize
        );
        shapeRenderer.end();
        if (gameWon) {
            batch.setProjectionMatrix(camera.combined);
            batch.begin();
            font.draw(batch, "You Win!", playerX - 50, playerY + 60);
            batch.end();
        }
    }

    private void handleInput(float delta) {
        float dx = 0f;
        float dy = 0f;
        float movementSpeed = 3f;
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) dy += movementSpeed;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) dy -= movementSpeed;
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) dx -= movementSpeed;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) dx += movementSpeed;
        if (dx != 0 || dy != 0) {
            float length = (float) Math.sqrt(dx * dx + dy * dy);
            dx /= length;
            dy /= length;
        }
        float newX = playerX + dx * moveSpeed * delta;
        float newY = playerY + dy * moveSpeed * delta;
        int result = checkTileCollision(newX, newY);
        if (result == 0) {
            playerX = newX;
            playerY = newY;
        } else if (result == 9) {
            gameWon = true;
        }
    }

    private int checkTileCollision(float x, float y) {
        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get(0);
        float halfSize = playerSize / 2f;
        int startX = (int) ((x - halfSize) / tileSize);
        int endX   = (int) ((x + halfSize) / tileSize);
        int startY = (int) ((y - halfSize) / tileSize);
        int endY   = (int) ((y + halfSize) / tileSize);
        for (int tileX = startX; tileX <= endX; tileX++) {
            for (int tileY = startY; tileY <= endY; tileY++) {
                TiledMapTileLayer.Cell cell = layer.getCell(tileX, tileY);
                if (cell == null) continue;
                TiledMapTile tile = cell.getTile();
                if (tile == null) continue;
                int tileId = tile.getId();
                if (tileId == 3 || tileId == 4) {
                    return 1;
                }
                if (tileId == 9) {
                    return 9;
                }
            }
        }
        return 0;
    }

    @Override
    public void dispose() {
        map.dispose();
        mapRenderer.dispose();
        shapeRenderer.dispose();
        batch.dispose();
        font.dispose();
    }
}
