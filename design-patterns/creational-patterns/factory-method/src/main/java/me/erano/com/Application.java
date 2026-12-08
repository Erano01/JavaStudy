package me.erano.com;

import me.erano.com.gof.maze.BombedMazeGame;
import me.erano.com.gof.maze.EnchantedMazeGame;
import me.erano.com.gof.maze.MazeGame;
import java.util.AbstractCollection;

import me.erano.com.gof.manipulator.Client;
import me.erano.com.gof.manipulator.creator.Figure;
import me.erano.com.gof.manipulator.creator.LineFigure;
import me.erano.com.gof.manipulator.creator.TextFigure;
import me.erano.com.gof.manipulator.product.Manipulator;
import me.erano.com.example3.Document;

public class Application {
	
	//note java.util.AbstractCollection class is example of real life example inside of java
	// iterator() is factory method. 
	private AbstractCollection collection;
	
	public static void main(String[] args) {
		gofMaze();

		
//		gof.document -> GoF Motivation
//		Client adobeAcrobatClient = new AdobeAcrobatClient();
//		Document document = adobeAcrobatClient.newDocument();
//		adobeAcrobatClient.openDocument(document);
		
//		ex1
//		Restaurant beefResto = new BeefBurgerRestaurant();
//		Burger beefBurger = beefResto.orderBurger();
//		Restaurant veggieResto = new VeggieBurgerRestaurant();
//		Burger veggieBurger = veggieResto.orderBurger();
		
//		ex2
//		MessageCreator jsonCreator = new JSONMessageCreator();
//		Message jsonMsg = jsonCreator.getMessage();
//		System.out.println(jsonMsg.getContent());
//		
//		MessageCreator textCreator = new TextMessageCreator();
//		Message textMsg = textCreator.getMessage();
//		System.out.println(textMsg.getContent());
		
//		gof.manipulator -> GoF Consequences (paralel sınıf hiyerarşileri)
		Figure lineFigure = new LineFigure();
        Manipulator lineManipulator = lineFigure.createManipulator();

        Figure textFigure = new TextFigure();
        Manipulator textManipulator = textFigure.createManipulator();

        Client client = new Client();
        client.setManipulator(lineManipulator);
        System.out.println("Performing manipulation with LineManipulator:");
        client.performManipulation();

        client.setManipulator(textManipulator);
        System.out.println("\nPerforming manipulation with TextManipulator:");
        client.performManipulation();
		
//		ex3
        System.out.println("\n");
		Document excelDocument = Document.createExcelDocument("Excel001");
		System.out.println(excelDocument.toString());
		
//		ex4
		
		
	}

	// gof.maze -> GoF Sample Code (s. 114-115)
	private static void gofMaze() {
		System.out.println(new MazeGame().createMaze());
		System.out.println(new BombedMazeGame().createMaze());
		System.out.println(new EnchantedMazeGame().createMaze());
	}
}
