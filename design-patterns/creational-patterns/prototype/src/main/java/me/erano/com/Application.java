package me.erano.com;

import me.erano.com.gof.maze.BombedWall;
import me.erano.com.gof.maze.Door;
import me.erano.com.gof.maze.Maze;
import me.erano.com.gof.maze.MazeGame;
import me.erano.com.gof.maze.MazePrototypeFactory;
import me.erano.com.gof.maze.Room;
import me.erano.com.gof.maze.RoomWithABomb;
import me.erano.com.gof.maze.Wall;
import me.erano.com.gof.music.GraphicTool;
import me.erano.com.gof.music.product.Graphic;
import me.erano.com.gof.music.product.HalfNote;
import me.erano.com.gof.music.product.MusicalNote;
import me.erano.com.gof.music.product.Staff;
import me.erano.com.gof.music.product.WholeNote;
import me.erano.com.example1.Point3D;
import me.erano.com.example1.Swordsman;

public class Application {

	
	public static void main(String[] args) throws CloneNotSupportedException {
		gofMaze();

        
//		gof.music -> GoF Motivation, createGraphic() is cloning
        MusicalNote wholeNotePrototype = new WholeNote();
        MusicalNote halfNotePrototype = new HalfNote();
        Graphic staffPrototype = new Staff();
        GraphicTool wholeNoteTool = new GraphicTool(wholeNotePrototype);
        GraphicTool halfNoteTool = new GraphicTool(halfNotePrototype);
        GraphicTool staffTool = new GraphicTool(staffPrototype);
        Graphic wholeNote1 = wholeNoteTool.createGraphic();
        Graphic wholeNote2 = wholeNoteTool.createGraphic();
        Graphic halfNote1 = halfNoteTool.createGraphic();
        Graphic staff1 = staffTool.createGraphic();
        System.out.println(wholeNote1);
        System.out.println(wholeNote2);
        System.out.println(halfNote1);
        System.out.println(staff1);
        
        
//		ex1
		Swordsman s1 = new Swordsman();
        s1.move(new Point3D(-10,0,0), 20);
        s1.attack();
        System.out.println(s1);
        Swordsman s2 = (Swordsman)s1.clone();
        System.out.println("Cloned swordsman"+s2);
        
//      ex2
        
//      ex?
//      Object.clone() method is an example of a prototype.
        
        
	}

	// gof.maze -> GoF Sample Code (s. 122-125)
	private static void gofMaze() {
		MazeGame game = new MazeGame();
		System.out.println(game.createMaze(
		        new MazePrototypeFactory(new Maze(), new Wall(), new Room(), new Door())));
		System.out.println(game.createMaze(
		        new MazePrototypeFactory(new Maze(), new BombedWall(true), new RoomWithABomb(), new Door())));
	}
}
