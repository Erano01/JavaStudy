package me.erano.com;

import me.erano.com.gof.movecommand.Graphic;
import me.erano.com.gof.movecommand.MoveCommand;
import me.erano.com.gof.movecommand.Point;
import me.erano.com.gof.constraintsolver.CaretakerThread;
import me.erano.com.gof.constraintsolver.ConstraintSolver;
import me.erano.com.gof.constraintsolver.Location;
import me.erano.com.gof.constraintsolver.SolverState;

public class Application {

    public static void main(String[] args) {
        gofMoveCommand();

        //gof.constraintsolver -> GoF implementation way
        ConstraintSolver originator1 = new ConstraintSolver(new Location(0,0,0));
        SolverState memento1 = originator1.getMemento();

        CaretakerThread caretaker1 = new CaretakerThread(memento1);
        caretaker1.start();

        //example1 -> java inner class way (memento is inner class inside Originator)
        me.erano.com.example1.ConstraintSolver originator2 = new me.erano.com.example1.ConstraintSolver(new Location(1,1,1));
        me.erano.com.example1.ConstraintSolver.SolverState memento2 = originator2.getMemento();

        me.erano.com.example1.CaretakerThread caretaker2 = new me.erano.com.example1.CaretakerThread(memento2);
        caretaker2.start();


    }

    // gof.movecommand -> GoF Sample Code (s. 288-289)
    private static void gofMoveCommand() {
        me.erano.com.gof.movecommand.ConstraintSolver solver = me.erano.com.gof.movecommand.ConstraintSolver.getInstance();
        Graphic start = new Graphic("start", new Point(10, 0));
        Graphic end = new Graphic("end", new Point(100, 0));
        solver.addConstraint(start, end);
        System.out.println("Initial: " + solver);  // bendX=10

        MoveCommand move = new MoveCommand(start, new Point(40, 0));
        move.execute();
        System.out.println("Moved:   " + solver);  // bendX=50
        move.unexecute();
        System.out.println("Undone:  " + solver);  // bendX=10, memento olmasaydı 50 kalırdı
    }
}
