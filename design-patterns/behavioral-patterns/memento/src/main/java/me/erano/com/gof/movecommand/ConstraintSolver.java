package me.erano.com.gof.movecommand;

import java.util.ArrayList;
import java.util.List;

// Originator (ve Singleton) -> grafikleri birbirine bağlayan çizgileri hesaplar.
// Kitap çözüm algoritmasını vermiyor. Buradaki basit hali: her çizginin bir kırılma noktası (bendX) vardır,
// başlangıç grafiği sağa gidince nokta da sağa kayar ama geri gelince kendiliğinden dönmez.
// Bu yüzden undo için grafiği geri taşımak yetmez, solver'ın iç durumu da gerekir.
public class ConstraintSolver {

    private static final ConstraintSolver INSTANCE = new ConstraintSolver();

    private List<Connection> connections = new ArrayList<>();

    private ConstraintSolver() {
    }

    public static ConstraintSolver getInstance() {
        return INSTANCE;
    }

    public void addConstraint(Graphic start, Graphic end) {
        connections.add(new Connection(start, end, start.getPosition().getX()));
    }

    public void removeConstraint(Graphic start, Graphic end) {
        connections.removeIf(c -> c.start == start && c.end == end);
    }

    public void solve() {
        List<Connection> solved = new ArrayList<>();
        for (Connection c : connections) {
            solved.add(new Connection(c.start, c.end, Math.max(c.bendX, c.start.getPosition().getX())));
        }
        connections = solved;
    }

    public ConstraintSolverMemento createMemento() {
        return new ConstraintSolverMemento(connections);
    }

    public void setMemento(ConstraintSolverMemento memento) {
        connections = new ArrayList<>(memento.connections);
    }

    @Override
    public String toString() {
        return connections.toString();
    }

    // Memento -> C++'taki friend'in karşılığı: private üyelere yalnızca ConstraintSolver erişebilir
    public static final class ConstraintSolverMemento {

        private final List<Connection> connections;

        private ConstraintSolverMemento(List<Connection> connections) {
            this.connections = new ArrayList<>(connections);
        }
    }

    private static final class Connection {

        private final Graphic start;
        private final Graphic end;
        private final int bendX;

        private Connection(Graphic start, Graphic end, int bendX) {
            this.start = start;
            this.end = end;
            this.bendX = bendX;
        }

        @Override
        public String toString() {
            return start + " -> bendX=" + bendX + " -> " + end;
        }
    }
}
