package io.eng1group5.uoymaze.EntityComponentSystem.systems;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTile;

public class MapCollisionSystem {

    private final TiledMap MAP;
    private final float TILE_SIZE;
    private final float PLAYER_SIZE;

    public MapCollisionSystem(TiledMap map, float tileSize, float playerSize) {

        this.MAP = map;
        this.TILE_SIZE = tileSize;
        this.PLAYER_SIZE = playerSize;
    }

    public int check(float x, float y) {

        return check(x, y, PLAYER_SIZE / 2f);
    }

    public int check(float x, float y, float halfSize) {
        // Gets the first layer from the tilemap. Currently the map only has one layer.
        TiledMapTileLayer layer = (TiledMapTileLayer) MAP.getLayers().get(0);
        // These variables track the tiles the player is currently in or attempting to move to.
        int startX = (int) Math.floor((x - halfSize) / TILE_SIZE);
        int endX   = (int) Math.floor((x + halfSize) / TILE_SIZE);
        int startY = (int) Math.floor((y - halfSize) / TILE_SIZE);
        int endY   = (int) Math.floor((y + halfSize) / TILE_SIZE);

        // Loops through all the tiles the player is making contact with.
        for (int tileX = startX; tileX <= endX; tileX++) {

            for (int tileY = startY; tileY <= endY; tileY++) {
                // Checks the cell and the individual tiles in that cell.
                TiledMapTileLayer.Cell cell = layer.getCell(tileX, tileY);
                TiledMapTile tile = cell.getTile();
                // Retrieves the IDs of the tiles. Current tile IDs are:
                // 1 & 2 = floor
                // 3 & 4 = walls
                // 5 = duck
                // 6 = seeds
                // 7 = hidden tile
                // 8 = inhaler
                // 9 = end door
                int id = tile.getId();
                if (id == 3 || id == 4) {
                    return 1;
                }
                if (id == 9) {
                    return 9;
                }
            }
        }
        return 0;
    }
}
