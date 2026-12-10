package me.erano.com.dp.afactory;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;

import me.erano.com.dp.afactory.jdbc.UserRepository;
import me.erano.com.dp.afactory.jms.ActiveMQConnectionFactory;
import me.erano.com.dp.afactory.jms.MQConnectionFactory;
import me.erano.com.dp.afactory.jms.OrderMessaging;
import me.erano.com.dp.afactory.gof.maze.BombedMazeFactory;
import me.erano.com.dp.afactory.gof.maze.EnchantedMazeFactory;
import me.erano.com.dp.afactory.gof.maze.MazeFactory;
import me.erano.com.dp.afactory.gof.maze.MazeGame;
import me.erano.com.dp.afactory.gof.widget.Client;
import me.erano.com.dp.afactory.gof.widget.factories.MotifWidgetFactory;
import me.erano.com.dp.afactory.gof.widget.factories.PMWidgetFactory;

public class Application {

	public static void main(String[] args) {
		gofWidget();
		gofMaze();
		jdbc();
		jms();
		jdkDocumentBuilderFactory();
	}

	// gof.widget -> GoF Motivation
	private static void gofWidget() {
		System.out.println("===== gof.widget =====");
		new Client(new MotifWidgetFactory()).renderUI();
		new Client(new PMWidgetFactory()).renderUI();
	}

	// gof.maze -> GoF Sample Code (s. 92-95)
	private static void gofMaze() {
		System.out.println("===== gof.maze =====");
		MazeGame game = new MazeGame();
		System.out.println(game.createMaze(new MazeFactory()));
		System.out.println(game.createMaze(new BombedMazeFactory()));
		System.out.println(game.createMaze(new EnchantedMazeFactory()));
	}

	// jdbc -> JDBC (java.sql.Connection), Client: Spring JdbcTemplate benzeri UserRepository
	private static void jdbc() {
		System.out.println("===== jdbc =====");

		// Gerçek uygulamada URL config'den okunur (Spring Boot: spring.datasource.url).
		// Sadece URL değişir, UserRepository kodu değişmez.
		new UserRepository("jdbc:postgresql://localhost:5432/app").save("Ali", "ali@example.com", 30, true);
		new UserRepository("jdbc:mysql://localhost:3306/app").save("O'Brien", "obrien@example.com", 42, false);
	}

	// jms -> JMS (jakarta.jms.Session), Client: Spring JmsTemplate benzeri OrderMessaging
	private static void jms() {
		System.out.println("===== jms =====");

		// Spring Boot'ta ConnectionFactory bean'i classpath'teki sağlayıcıya göre otomatik oluşturulur.
		// Sadece ConnectionFactory değişir, OrderMessaging kodu değişmez.
		OrderMessaging activeMq = new OrderMessaging(new ActiveMQConnectionFactory("tcp://localhost:61616"));
		activeMq.send("{\"orderId\": 1}");
		System.out.println("Received: " + activeMq.receive());

		OrderMessaging ibmMq = new OrderMessaging(new MQConnectionFactory("QM1"));
		ibmMq.send("{\"orderId\": 2}");
		System.out.println("Received: " + ibmMq.receive());
	}

	// javax.xml.parsers.DocumentBuilderFactory -> JDK'dan bir örnek.
	// newInstance() classpath'teki implementasyona göre bir ConcreteFactory döner,
	// ondan alınan DocumentBuilder ve Document da aynı implementasyonun ailesindendir.
	private static void jdkDocumentBuilderFactory() {
		System.out.println("===== JDK: DocumentBuilderFactory =====");
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		System.out.println("Using factory class: " + factory.getClass());
		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			System.out.println("Got builder class: " + builder.getClass());
			Document doc = builder.newDocument();
			System.out.println("Got Document class: " + doc.getClass());
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		}
	}
}
