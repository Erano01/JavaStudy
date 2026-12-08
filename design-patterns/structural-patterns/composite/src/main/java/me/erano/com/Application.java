package me.erano.com;

import me.erano.com.gof.equipment.Bus;
import me.erano.com.gof.equipment.Cabinet;
import me.erano.com.gof.equipment.Card;
import me.erano.com.gof.equipment.Chassis;
import me.erano.com.gof.equipment.FloppyDisk;
import me.erano.com.gof.graphic.Graphic;
import me.erano.com.gof.graphic.Line;
import me.erano.com.gof.graphic.Picture;
import me.erano.com.gof.graphic.Rectangle;
import me.erano.com.gof.graphic.Text;
import java.math.BigDecimal;

import me.erano.com.example1.BinaryFile;
import me.erano.com.example1.Directory;
import me.erano.com.example1.File;
import me.erano.com.example2.SimpleTask;
import me.erano.com.example2.Task;
import me.erano.com.example2.TaskList;

public class Application {

	public static void main(String[] args) {
		gofEquipment();

		
//		gof.graphic -> GoF Motivation
		Graphic line = new Line();
		Graphic rectangle = new Rectangle();
		Graphic text = new Text();
		Graphic picture = new Picture();
		picture.add(line);
		picture.add(rectangle);
		picture.add(text);
		picture.draw();
		picture.getChild(1).draw();
	
//		ex1
		File file1 = new BinaryFile("File1", 1000);
		Directory dir1 = new Directory("dir1");
		dir1.addFile(file1);
		File file2 = new BinaryFile("file2", 2000);
		File file3 = new BinaryFile("file3", 150);
		Directory dir2 = new Directory("dir2");
		dir2.addFile(file2);
		dir2.addFile(file3);
		dir2.addFile(dir1);
		File root1 = dir2;
		root1.ls();
		System.out.println("***********************************");
		File root2 = new BinaryFile("Another file", 200);
		root2.ls();
		
//		ex2
        Task simpleTask1 = new SimpleTask("Complete Coding");
        Task simpleTask2 = new SimpleTask("Write Documentation");
        
        TaskList projectTasks = new TaskList("Project Tasks");
        projectTasks.addTask(simpleTask1);
        projectTasks.addTask(simpleTask2);
 
        TaskList phase1Tasks = new TaskList("Phase 1 Tasks");
        phase1Tasks.addTask(new SimpleTask("Design"));
        phase1Tasks.addTask(new SimpleTask("Implementation"));
 
        projectTasks.addTask(phase1Tasks);
        projectTasks.display();
		
	}

	// gof.equipment -> GoF Sample Code (s. 170-172)
	private static void gofEquipment() {
		Cabinet cabinet = new Cabinet("PC Cabinet");
		Chassis chassis = new Chassis("PC Chassis");
		cabinet.add(chassis);

		Bus bus = new Bus("MCA Bus");
		bus.add(new Card("16Mbs Token Ring", 10, new BigDecimal("100"), new BigDecimal("90")));

		chassis.add(bus);
		chassis.add(new FloppyDisk("3.5in Floppy", 3, new BigDecimal("20"), new BigDecimal("15")));

		System.out.println("The net price is " + chassis.netPrice()); // 120
	}
}
