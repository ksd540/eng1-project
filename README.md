# eng1-project

This project uses libGDX, and the libGDX Entity Component System (ECS) library ashley.

The game can be run from the main method in UoYMaze/lwjgl3/src/main/java/io/eng1group5/uoymaze/lwjgl3/Lwjgl3Launcher.java

The code's entry point to the game is the create() method in UoYMaze/core/src/main/java/io/eng1group5/uoymaze/screens/UoYMazeGame.java

IntelliJ might have trouble recognising the project structure. This might cause file not found errors, or it might cause IntelliJ to not recognise the main method and refuse to run the program at all.
If this happens, try the following:
  1. Close the project
  2. In IntelliJ, go to File then click Open
  3. In your file system, navigate to the build.gradle file in the folder UoYMaze
  4. Click this, then on the pop-up window click Open as project
