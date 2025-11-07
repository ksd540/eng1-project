package io.eng1group5.uoymaze.EntityComponentSystem.systems;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTile;


/**
 * Handles all collision logic for entities in the game.
 * Checks for collision with walls or event tiles, which then trigger the event orchestrator.
 */
public class MapCollisionSystem {

    private final TiledMap MAP;
    private final float TILE_SIZE;
    private final float PLAYER_SIZE;
    public boolean playerHasSeeds;

    /**
     * Initialises the map collision system.
     *
     * @param map The tilemap used as the game map.
     * @param tileSize The width and height of a tile in pixels.
     * @param playerSize The width and height of the player in pixels.
     */
    public MapCollisionSystem(TiledMap map, float tileSize, float playerSize) {

        this.MAP = map;
        this.TILE_SIZE = tileSize;
        this.PLAYER_SIZE = playerSize;
    }

    /**
     * Checks for collisions at the entity's current location.
     *
     * @param currentX The current X coordinate.
     * @param currentY The current Y coordinate.
     * @return The type of collision that was detected at that location.
     */
    public CollisionType checkForCollision(float currentX, float currentY) {

        return checkForCollision(currentX, currentY, PLAYER_SIZE / 2f);
    }

    /**
     * Enum that defines all the possible tile IDs the player could collide with.
     */
    public enum TileIds {
        FLOOR_1(1),
        FLOOR_2(2),
        WHITE_WALL(3),
        GREEN_WALL(4),
        DUCK(5),
        SEED(6),
        HIDDEN(7),
        INHALER(8),
        END_DOOR(9),
        DUCK_HAPPY(10);

        private final int tileId;

        TileIds(int tileId) {
            this.tileId = tileId;
        }

        public int tileId() {
            return this.tileId;
        }

    }

    /**
     * Enum that defines all the possible types of collision the player could encounter.
     * Each one will either block movement, allow movement, or trigger an events.
     */
    public enum CollisionType {
        NO_COLLISION,
        WALL,
        DUCK,
        DUCK_NO_COLLISION, // This tile means the player has passed on the duck tile with seeds, 
                            // and therefore can pass. It is required to hide the event message.
        INHALER,
        HIDDEN,
        END_DOOR;
    }

    /**
     * Performs the collision check for the given coordinates and entity size.
     * Loops through all the tiles that the entity is currently in contact with.
     *
     * @param x The X coordinate of the entity.
     * @param y The Y coordinate of the entity.
     * @param halfSize Half the width of the entity, which is used to check the whole area the entity takes up.
     * @return The CollisionType corresponding to the tile IDs collided with.
     */
    public CollisionType checkForCollision(float x, float y, float halfSize) {

        boolean hitWall = false;
        boolean hitDuckWithoutSeeds = false;
        boolean hitDuckWithSeeds = false;
        boolean hitInhaler = false;
        boolean hitHidden = false;
        boolean hitEndDoor = false;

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
                    hitWall = true;
                }
                else if (id == TileIds.DUCK.tileId()) {
                    if (playerHasSeeds) {
                        hitDuckWithSeeds = true;
                        hitDuckWithoutSeeds = false;
                        playerHasSeeds = false;
                        cell.setTile(MAP.getTileSets().getTile(TileIds.DUCK_HAPPY.tileId())); // Change duck sprite to happy duck
                    }
                    else {
                        hitDuckWithoutSeeds = true;
                    }
                }
                else if (id == TileIds.SEED.tileId()) {
                    playerHasSeeds = true;
                    cell.setTile(MAP.getTileSets().getTile(TileIds.FLOOR_2.tileId()));
                }
                else if (id == TileIds.INHALER.tileId()) {
                    hitInhaler = true;
                }
                else if (id == TileIds.HIDDEN.tileId()) {
                    hitHidden = true;
                }
                else if (id == TileIds.END_DOOR.tileId()) {
                    hitEndDoor = true;
                }
            }
        }

        // After scanning all tiles, it then returns the collision type. Collisions that stop movement
        // such as the wall or the duck must take priority.
        if (hitDuckWithSeeds) return CollisionType.DUCK_NO_COLLISION;
        if (hitDuckWithoutSeeds) return CollisionType.DUCK;
        if (hitWall) return CollisionType.WALL;
        if (hitEndDoor) return CollisionType.END_DOOR;
        if (hitInhaler) return CollisionType.INHALER;
        if (hitHidden) return CollisionType.HIDDEN;

        return CollisionType.NO_COLLISION;
    }
}
