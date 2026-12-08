package me.erano.com.gof.movecommand;

// Caretaker -> memento'yu saklar ama içine bakamaz
public class MoveCommand {

    private final Graphic target;
    private final Point delta;
    private ConstraintSolver.ConstraintSolverMemento state;

    public MoveCommand(Graphic target, Point delta) {
        this.target = target;
        this.delta = delta;
    }

    public void execute() {
        ConstraintSolver solver = ConstraintSolver.getInstance();
        state = solver.createMemento();
        target.move(delta);
        solver.solve();
    }

    public void unexecute() {
        if (state == null) {
            throw new IllegalStateException("Önce execute() çağrılmalı");
        }
        ConstraintSolver solver = ConstraintSolver.getInstance();
        target.move(delta.negate());
        solver.setMemento(state);
        solver.solve();
    }
}
