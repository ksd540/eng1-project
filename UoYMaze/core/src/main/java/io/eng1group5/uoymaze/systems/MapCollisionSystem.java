package io.eng1group5.uoymaze.systems;

import java.util.HashMap;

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

    public CollisionType check(float x, float y) {

        return check(x, y, PLAYER_SIZE / 2f);
    }

    public enum TileIds {
        FLOOR_1(1),
        FLOOR_2(2),
        WHITE_WALL(3),
        GREEN_WALL(4),
        DUCK(5),
        SEED(6),
        HIDDEN(7),
        INHALER(8),
        END_DOOR(9);

        private final int tileId;

        TileIds(int tileId) {
            this.tileId = tileId;
        }

        public int tileId() {
            return this.tileId;
        }

    }

    public enum CollisionType {
        NO_COLLISION,
        WALL,
        END_DOOR;
    }

    public CollisionType check(float x, float y, float halfSize) {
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
                int id = tile.getId();
                if (id == TileIds.GREEN_WALL.tileId() || id == TileIds.WHITE_WALL.tileId()) {
                    return CollisionType.WALL;
                }
                if (id == TileIds.END_DOOR.tileId()) {
                    return CollisionType.END_DOOR;
                }
            }
        }
        return CollisionType.NO_COLLISION;
    }
}
