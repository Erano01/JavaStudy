package me.erano.com.dp.afactory;

import java.util.Arrays;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;

import me.erano.com.dp.afactory.inheritance.jdbc.UserRepository;
import me.erano.com.dp.afactory.inheritance.jms.ActiveMQConnectionFactory;
import me.erano.com.dp.afactory.inheritance.jms.MQConnectionFactory;
import me.erano.com.dp.afactory.inheritance.jms.OrderMessaging;
import me.erano.com.dp.afactory.inheritance.gof.maze.BombedMazeFactory;
import me.erano.com.dp.afactory.inheritance.gof.maze.EnchantedMazeFactory;
import me.erano.com.dp.afactory.inheritance.gof.maze.MazeFactory;
import me.erano.com.dp.afactory.inheritance.gof.maze.MazeGame;
import me.erano.com.dp.afactory.inheritance.gof.widget.Client;
import me.erano.com.dp.afactory.inheritance.gof.widget.factories.MotifWidgetFactory;
import me.erano.com.dp.afactory.inheritance.gof.widget.factories.PMWidgetFactory;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.AppCompatDelegate;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.LayoutInflater;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.XmlElement;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.View;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.XmiLoader;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.factories.AuditedLibraryFactoryImpl;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.factories.EFactory;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.factories.LibraryFactoryImpl;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.FileInspector;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.factories.LinuxFileSystemProvider;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.factories.WindowsFileSystemProvider;

public class Application {

	public static void main(String[] args) {
		gofWidget();
		gofMaze();
		jdbc();
		jms();
		parameterizedAndroidAppCompat();
		parameterizedJdkNio();
		parameterizedEmf();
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

	// parameterized.androidappcompat -> Android AppCompat / Material, make(kind): kind = XML etiketinin adı
	private static void parameterizedAndroidAppCompat() {
		System.out.println("===== parameterized.androidappcompat =====");
		List<XmlElement> layout = Arrays.asList(
				new XmlElement("TextView", "Giriş yap"),
				new XmlElement("CheckBox", "Beni hatırla"),
				new XmlElement("Button", "Gönder"));

		// Gerçekte bu değer theme'den okunur (viewInflaterClass).
		// Sadece theme değişir, layout ve LayoutInflater kodu değişmez.
		String factories = "me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.factories.";
		for (String inflaterClass : Arrays.asList("AppCompatViewInflater", "MaterialComponentsViewInflater")) {
			LayoutInflater inflater = new LayoutInflater(AppCompatDelegate.createViewInflater(factories + inflaterClass));
			inflater.inflate(layout).forEach(View::draw);
		}
	}

	// parameterized.jdknio -> java.nio.file.spi.FileSystemProvider, make(kind): kind = view'ın Class'ı
	private static void parameterizedJdkNio() {
		System.out.println("===== parameterized.jdknio =====");
		// Gerçekte provider'ı JDK işletim sistemine göre seçer: FileSystems.getDefault().provider()
		new FileInspector(new LinuxFileSystemProvider()).inspect("/home/erano/notes.txt");
		new FileInspector(new WindowsFileSystemProvider()).inspect("C:/Users/erano/notes.txt");
	}

	// parameterized.emf -> Eclipse EMF (EFactory), make(kind): kind = EClass
	private static void parameterizedEmf() {
		System.out.println("===== parameterized.emf =====");
		for (EFactory factory : Arrays.asList(new LibraryFactoryImpl(), new AuditedLibraryFactoryImpl())) {
			XmiLoader loader = new XmiLoader(factory);
			System.out.println(loader.load("Writer", "name", "Dostoyevski"));
			System.out.println(loader.load("Book", "title", "Suç ve Ceza"));
		}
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
