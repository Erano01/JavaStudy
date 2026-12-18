package me.erano.com.dp.afactory;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;

import me.erano.com.dp.afactory.classic.jdbc.UserRepository;
import me.erano.com.dp.afactory.classic.jms.ActiveMQConnectionFactory;
import me.erano.com.dp.afactory.classic.jms.MQConnectionFactory;
import me.erano.com.dp.afactory.classic.jms.OrderMessaging;
import me.erano.com.dp.afactory.classic.gof.maze.BombedMazeFactory;
import me.erano.com.dp.afactory.classic.gof.maze.EnchantedMazeFactory;
import me.erano.com.dp.afactory.classic.gof.maze.MazeFactory;
import me.erano.com.dp.afactory.classic.gof.maze.MazeGame;
import me.erano.com.dp.afactory.classic.gof.widget.Client;
import me.erano.com.dp.afactory.classic.gof.widget.factories.MotifWidgetFactory;
import me.erano.com.dp.afactory.classic.gof.widget.factories.PMWidgetFactory;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.AppCompatDelegate;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.LayoutInflater;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.XmlElement;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.View;
import me.erano.com.dp.afactory.enums.guavacache.LocalCache;
import me.erano.com.dp.afactory.enums.guavacache.factories.Strength;
import me.erano.com.dp.afactory.collaborations.prototype.gof.maze.MazePrototypeFactory;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.AssetPack;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.GameLevel;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.factories.DesktopAssetManager;

public class Application {

	public static void main(String[] args) {
		gofWidget();
		gofMaze();
		jdbc();
		jms();
		parameterizedAndroidAppCompat();
		enumsGuavaCache();
		prototypeGofMaze();
		prototypeJMonkeyEngine();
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

	// classic.parameterized.androidappfactory -> Android AppCompat / Material, make(kind): kind = XML etiketinin adı
	private static void parameterizedAndroidAppCompat() {
		System.out.println("===== classic.parameterized.androidappfactory =====");
		List<XmlElement> layout = Arrays.asList(
				new XmlElement("TextView", "Giriş yap"),
				new XmlElement("CheckBox", "Beni hatırla"),
				new XmlElement("Button", "Gönder"));

		// Gerçekte bu değer theme'den okunur (viewInflaterClass).
		// Sadece theme değişir, layout ve LayoutInflater kodu değişmez.
		String factories = "me.erano.com.dp.afactory.classic.parameterized.androidappfactory.factories.";
		for (String inflaterClass : Arrays.asList("AppCompatViewInflater", "MaterialComponentsViewInflater")) {
			LayoutInflater inflater = new LayoutInflater(AppCompatDelegate.createViewInflater(factories + inflaterClass));
			inflater.inflate(layout).forEach(View::draw);
		}
	}

	// enums.guavacache -> Guava Cache (LocalCache.Strength)
	private static void enumsGuavaCache() {
		System.out.println("===== enums.guavacache =====");
		String value = new String("Ali");
		String equalCopy = new String("Ali"); // equals() ile aynı, == ile farklı

		// Sadece enum sabiti değişir, LocalCache kodu değişmez.
		for (Strength strength : Strength.values()) {
			LocalCache<Integer, String> cache = new LocalCache<>(strength);
			cache.put(1, value);
			System.out.println(strength + ": " + strength.referenceValue(value).getClass().getSimpleName()
					+ ", same instance=" + cache.containsValue(value)
					+ ", equal copy=" + cache.containsValue(equalCopy));
		}
	}

	// collaborations.prototype.gof.maze -> GoF Prototype, Sample Code (MazePrototypeFactory)
	// Sınıf adları classic.gof.maze ile aynı olduğu için tam adlarıyla yazıldı.
	private static void prototypeGofMaze() {
		System.out.println("===== collaborations.prototype.gof.maze =====");
		me.erano.com.dp.afactory.collaborations.prototype.gof.maze.MazeGame game = new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.MazeGame();

		MazePrototypeFactory simple = new MazePrototypeFactory(
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Maze(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Wall(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Room(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Door());
		MazePrototypeFactory bombed = new MazePrototypeFactory(
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Maze(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.BombedWall(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.RoomWithABomb(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Door());
		MazePrototypeFactory enchanted = new MazePrototypeFactory(
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Maze(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Wall(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.EnchantedRoom(new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.Spell()),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.DoorNeedingSpell());

		System.out.println(game.createMaze(simple));
		System.out.println(game.createMaze(bombed));
		System.out.println(game.createMaze(enchanted));
	}

	// collaborations.prototype.jmonkeyengine -> jMonkeyEngine AssetManager
	private static void prototypeJMonkeyEngine() {
		System.out.println("===== collaborations.prototype.jmonkeyengine =====");
		Map<String, String> forest = new HashMap<>();
		forest.put("Materials/Ground.j3m", "grass");
		forest.put("Models/Tree.j3o", "pine");
		forest.put("Models/Rock.j3o", "mossy rock");

		Map<String, String> desert = new HashMap<>();
		desert.put("Materials/Ground.j3m", "sand");
		desert.put("Models/Tree.j3o", "cactus");
		desert.put("Models/Rock.j3o", "sandstone");

		// Dosya adları aynı, sadece asset paketi değişir. GameLevel kodu değişmez.
		new GameLevel(new DesktopAssetManager(new AssetPack("assets/forest", forest))).build();
		new GameLevel(new DesktopAssetManager(new AssetPack("assets/desert", desert))).build();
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
