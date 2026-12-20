package me.erano.com.dp.fmethod;

import java.util.List;

import me.erano.com.dp.fmethod.classic.gof.document.creators.MyApplication;
import me.erano.com.dp.fmethod.classic.gof.manipulator.Client;
import me.erano.com.dp.fmethod.classic.gof.manipulator.creators.LineFigure;
import me.erano.com.dp.fmethod.classic.gof.manipulator.creators.TextFigure;
import me.erano.com.dp.fmethod.classic.gof.maze.creators.BombedMazeGame;
import me.erano.com.dp.fmethod.classic.gof.maze.creators.EnchantedMazeGame;
import me.erano.com.dp.fmethod.classic.gof.maze.creators.MazeGame;
import me.erano.com.dp.fmethod.classic.javase.collections.ArrayList;
import me.erano.com.dp.fmethod.classic.javase.collections.Collection;
import me.erano.com.dp.fmethod.classic.javase.collections.LinkedList;
import me.erano.com.dp.fmethod.classic.parameterized.gof.creators.Creator;
import me.erano.com.dp.fmethod.classic.parameterized.gof.creators.MyCreator;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.Product;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.ProductId;
import me.erano.com.dp.fmethod.enums.guavacache.Segment;

public class Application {

    public static void main(String[] args) {
        gofDocument();
        gofManipulator();
        gofParameterized();
        gofLazyInitialization();
        gofMaze();
        javaseCollections();
        guavaCache();
    }

    // classic.gof.document -> GoF Motivation (s. 107-108)
    private static void gofDocument() {
        MyApplication application = new MyApplication();
        application.newDocument();
        application.openDocument("notes.txt");
    }

    // classic.gof.manipulator -> GoF Consequences, paralel sınıf hiyerarşileri (s. 109-110)
    private static void gofManipulator() {
        Client client = new Client();
        client.manipulate(new LineFigure());
        client.manipulate(new TextFigure());
    }

    // classic.parameterized.gof -> GoF Implementation 2 (s. 110-112)
    private static void gofParameterized() {
        for (Creator creator : new Creator[] { new Creator(), new MyCreator() }) {
            for (ProductId id : ProductId.values()) {
                Product product = creator.create(id);
                System.out.println(creator.getClass().getSimpleName() + " " + id + " -> "
                        + (product == null ? null : product.getClass().getSimpleName()));
            }
        }
    }

    // classic.gof.lazyinitialization -> GoF Implementation 3 (s. 112-113)
    private static void gofLazyInitialization() {
        me.erano.com.dp.fmethod.classic.gof.lazyinitialization.creators.Creator creator =
                new me.erano.com.dp.fmethod.classic.gof.lazyinitialization.creators.MyCreator();
        System.out.println("same product: " + (creator.getProduct() == creator.getProduct()));
    }

    // classic.gof.maze -> GoF Sample Code (s. 114-115)
    private static void gofMaze() {
        System.out.println(new MazeGame().createMaze());
        System.out.println(new BombedMazeGame().createMaze());
        System.out.println(new EnchantedMazeGame().createMaze());
    }

    // classic.javase.collections -> Creator'ın interface olduğu örnek
    private static void javaseCollections() {
        for (Collection<String> names : List.of(new ArrayList<String>(), new LinkedList<String>())) {
            names.add("Ada");
            names.add("Alan");
            names.add("Grace");
            System.out.println(names.getClass().getSimpleName());
            System.out.println("  iterator: " + names.iterator().getClass().getSimpleName());
            names.forEach(name -> System.out.println("  " + name));
            System.out.println("  starts with A: " + names.stream().filter(name -> name.startsWith("A")).count());
            // -1: boyut bilinmiyor
            System.out.println("  spliterator size: " + names.spliterator().getExactSizeIfKnown());
        }
    }

    // enums.guavacache -> her enum sabiti bir ConcreteCreator
    private static void guavaCache() {
        for (boolean weakKeys : new boolean[] { false, true }) {
            for (boolean recordsAccess : new boolean[] { false, true }) {
                Segment<String> segment = new Segment<>(weakKeys, recordsAccess);
                segment.put("a");
                segment.put("b");
                segment.put("c");
                segment.contains("b");
                segment.remove("a"); // b ve c kopyalanır, erişim zamanları korunur
                System.out.println(segment);
            }
        }
    }
}
