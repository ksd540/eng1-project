# eng1-project

## Project Structure

This project uses [libGDX](https://libgdx.com/wiki/), and the libGDX Entity Component System (ECS) library [ashley](https://github.com/libgdx/ashley/wiki/Framework-overview).

The game can be run from the main method in `UoYMaze/lwjgl3/src/main/java/io/eng1group5/uoymaze/lwjgl3/Lwjgl3Launcher.java`

The code's entry point to the game is the create() method in `UoYMaze/core/src/main/java/io/eng1group5/uoymaze/screens/UoYMazeGame.java`

We used this [software](https://www.mapeditor.org/) to create and edit the tiles and map.

## IntelliJ

IntelliJ might have trouble recognising the project structure, which might result in it being unable to run the main method.
If this happens, try the following:
  1. Close the project
  2. In IntelliJ, go to File then click Open
  3. In your file system, navigate to the build.gradle file in the folder UoYMaze
  4. Click this, then on the pop-up window click Open as project
