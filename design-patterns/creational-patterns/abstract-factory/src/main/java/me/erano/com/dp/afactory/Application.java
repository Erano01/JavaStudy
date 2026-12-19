package me.erano.com.dp.afactory;

import java.net.URI;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;

import me.erano.com.dp.afactory.classic.javase.jdbc.UserRepository;
import me.erano.com.dp.afactory.classic.jakarta.jms.ActiveMQConnectionFactory;
import me.erano.com.dp.afactory.classic.jakarta.jms.MQConnectionFactory;
import me.erano.com.dp.afactory.classic.jakarta.jms.OrderMessaging;
import me.erano.com.dp.afactory.classic.gof.maze.factories.BombedMazeFactory;
import me.erano.com.dp.afactory.classic.gof.maze.factories.EnchantedMazeFactory;
import me.erano.com.dp.afactory.classic.gof.maze.factories.MazeFactory;
import me.erano.com.dp.afactory.classic.gof.maze.MazeGame;
import me.erano.com.dp.afactory.classic.gof.widget.Client;
import me.erano.com.dp.afactory.classic.gof.widget.factories.MotifWidgetFactory;
import me.erano.com.dp.afactory.classic.gof.widget.factories.PMWidgetFactory;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.AppCompatDelegate;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.LayoutInflater;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.XmlElement;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products.View;
import me.erano.com.dp.afactory.enums.guavacache.LocalCache;
import me.erano.com.dp.afactory.enums.guavacache.factories.Strength;
import me.erano.com.dp.afactory.collaborations.bridge.awt.CounterWindow;
import me.erano.com.dp.afactory.collaborations.bridge.awt.factories.ComponentFactory;
import me.erano.com.dp.afactory.collaborations.bridge.awt.factories.WToolkit;
import me.erano.com.dp.afactory.collaborations.bridge.awt.factories.XToolkit;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.ShadowScene;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.factories.JmeContext;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.factories.LwjglContext;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.factories.OGLESContext;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.builders.StandardMazeBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.CheckoutService;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.factories.DefaultMeter;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.factories.SdkMeter;
import me.erano.com.dp.afactory.collaborations.prototype.gof.maze.factories.MazePrototypeFactory;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.AssetPack;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.GameLevel;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.factories.DesktopAssetManager;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.HikariDataSource;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.DriverManagerDataSource;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.LazyConnectionDataSourceProxy;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.UserService;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.CachingConnectionFactory;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.EclipseLinkEntityManagerFactory;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.EntityManagerFactory;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.HibernateEntityManagerFactory;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.SharedEntityManagerCreator;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.TransactionTemplate;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.Subscription;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.factories.Chronology;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.factories.IsoChronology;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.factories.ThaiBuddhistChronology;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.BombedWallCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.DoorNeedingSpellCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.EnchantedRoomCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.RoomWithABombCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.StandardDoorCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.StandardRoomCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.StandardWallCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.factories.MazeStrategyFactory;
import me.erano.com.dp.afactory.collaborations.strategy.swing.SettingsDialog;
import me.erano.com.dp.afactory.collaborations.strategy.swing.factories.LookAndFeel;
import me.erano.com.dp.afactory.collaborations.strategy.swing.factories.MetalLookAndFeel;
import me.erano.com.dp.afactory.collaborations.strategy.swing.factories.MotifLookAndFeel;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.factories.MazeSupplierFactory;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.ConnectionManager;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.factories.TransportType;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.MinecraftDecoder;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.factories.StateRegistry;
import me.erano.com.dp.afactory.competitions.builder.javase.httpclient.HttpRequest;
import me.erano.com.dp.afactory.competitions.builder.libgdx.model.ModelBuilder;
import me.erano.com.dp.afactory.competitions.builder.paper.velocity.MaintenancePlugin;
import me.erano.com.dp.afactory.competitions.builder.paper.velocity.ServerPing;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.InvoiceService;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.config.ApplicationContextInitializer;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.config.AwsConfig;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.config.LocalConfig;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.container.GenericApplicationContext;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.FileStorage;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.MessageQueue;
import me.erano.com.dp.afactory.competitions.factorymethod.javase.collections.ArrayList;
import me.erano.com.dp.afactory.competitions.factorymethod.javase.collections.LinkedList;
import me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool.Bullet;
import me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool.BulletPool;
import me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool.ParticleEffect;
import me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool.ParticleEffectPool;
import me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin.CraftServer;
import me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin.EconomyPlugin;
import me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin.FlatWorldPlugin;
import me.erano.com.dp.afactory.competitions.prototype.apache.poi.CellStyle;
import me.erano.com.dp.afactory.competitions.prototype.apache.poi.XSSFSheet;
import me.erano.com.dp.afactory.competitions.prototype.apache.poi.XSSFWorkbook;
import me.erano.com.dp.afactory.competitions.prototype.paper.itemstack.DuplicateCommand;
import me.erano.com.dp.afactory.competitions.prototype.paper.itemstack.ItemStack;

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
		supplierFieldGofMaze();
		supplierFieldVelocity();
		supplierRegistryVelocity();
		strategyGofMaze();
		strategySwing();
		singletonGofMaze();
		singletonChronology();
		builderGofMaze();
		builderOpenTelemetry();
		decoratorP6SpyJdbc();
		bridgeAwt();
		bridgeJMonkeyEngine();
		proxyHikariCpJdbc();
		proxySpringJdbc();
		proxySpringJms();
		proxySpringJpa();
		factoryMethodCollections();
		factoryMethodLibGdxPool();
		factoryMethodPaperPlugin();
		prototypeApachePoi();
		prototypePaperItemStack();
		builderHttpClient();
		builderLibGdxModel();
		builderVelocityServerPing();
		diContainerSpring();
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

	// classic.parameterized.android.appcompat -> Android AppCompat / Material, make(kind): kind = XML etiketinin adı
	private static void parameterizedAndroidAppCompat() {
		System.out.println("===== classic.parameterized.android.appcompat =====");
		List<XmlElement> layout = Arrays.asList(
				new XmlElement("TextView", "Giriş yap"),
				new XmlElement("CheckBox", "Beni hatırla"),
				new XmlElement("Button", "Gönder"));

		// Gerçekte bu değer theme'den okunur (viewInflaterClass).
		// Sadece theme değişir, layout ve LayoutInflater kodu değişmez.
		String factories = "me.erano.com.dp.afactory.classic.parameterized.android.appcompat.factories.";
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
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Maze(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Wall(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Room(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Door());
		MazePrototypeFactory bombed = new MazePrototypeFactory(
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Maze(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.BombedWall(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.RoomWithABomb(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Door());
		MazePrototypeFactory enchanted = new MazePrototypeFactory(
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Maze(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Wall(),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.EnchantedRoom(new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Spell()),
				new me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.DoorNeedingSpell());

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

	// collaborations.supplier.field.gof.maze -> GoF Maze'in Supplier hali, prototype.gof.maze ile karşılaştır
	// Sınıf adları classic.gof.maze ile aynı olduğu için tam adlarıyla yazıldı.
	private static void supplierFieldGofMaze() {
		System.out.println("===== collaborations.supplier.field.gof.maze =====");
		me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.MazeGame game = new me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.MazeGame();

		MazeSupplierFactory simple = new MazeSupplierFactory(
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Maze::new,
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Wall::new,
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Room::new,
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Door::new);
		MazeSupplierFactory bombed = new MazeSupplierFactory(
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Maze::new,
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.BombedWall::new,
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.RoomWithABomb::new,
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Door::new);
		// EnchantedRoom ayrıca Spell ister, constructor referansı yetmediği için lambda yazılır.
		MazeSupplierFactory enchanted = new MazeSupplierFactory(
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Maze::new,
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Wall::new,
				number -> new me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.EnchantedRoom(number, new me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Spell()),
				me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.DoorNeedingSpell::new);

		System.out.println(game.createMaze(simple));
		System.out.println(game.createMaze(bombed));
		System.out.println(game.createMaze(enchanted));
	}

	// collaborations.supplier.field.paper.velocity -> PaperMC Velocity (TransportType)
	private static void supplierFieldVelocity() {
		System.out.println("===== collaborations.supplier.field.paper.velocity =====");
		System.out.println("best transport: " + TransportType.bestType());

		// Sadece TransportType değişir, ConnectionManager kodu değişmez.
		for (TransportType transportType : Arrays.asList(TransportType.NIO, TransportType.EPOLL)) {
			ConnectionManager connectionManager = new ConnectionManager(transportType);
			connectionManager.bind(25565);
			connectionManager.connect("lobby:25566");
			connectionManager.connect("survival:25567");
		}
	}

	// collaborations.supplier.registry.paper.velocity -> PaperMC Velocity (StateRegistry), make(kind): kind = paket id'si
	private static void supplierRegistryVelocity() {
		System.out.println("===== collaborations.supplier.registry.paper.velocity =====");
		MinecraftDecoder decoder = new MinecraftDecoder();

		// Üç aşamada da id 0x00, ama her seferinde farklı paket çıkar.
		System.out.println("HANDSHAKE 0x00 -> " + decoder.decode(0x00, "LOGIN"));
		decoder.setState(StateRegistry.LOGIN);
		System.out.println("LOGIN     0x00 -> " + decoder.decode(0x00, "Ali"));
		System.out.println("LOGIN     0x01 -> " + decoder.decode(0x01, "c2VjcmV0"));

		// Sunucu listesini yenileyen başka bir oyuncu STATUS aşamasına geçer.
		decoder = new MinecraftDecoder();
		System.out.println("HANDSHAKE 0x00 -> " + decoder.decode(0x00, "STATUS"));
		decoder.setState(StateRegistry.STATUS);
		System.out.println("STATUS    0x00 -> " + decoder.decode(0x00, ""));
		System.out.println("STATUS    0x01 -> " + decoder.decode(0x01, "42"));
		System.out.println("STATUS    0x7F -> " + decoder.decode(0x7F, "?"));
	}

	// collaborations.strategy.gof.maze -> GoF Maze'in Strategy hali, supplier.field.gof.maze ile karşılaştır
	private static void strategyGofMaze() {
		System.out.println("===== collaborations.strategy.gof.maze =====");
		me.erano.com.dp.afactory.collaborations.strategy.gof.maze.MazeGame game = new me.erano.com.dp.afactory.collaborations.strategy.gof.maze.MazeGame();

		MazeStrategyFactory simple = new MazeStrategyFactory(
				new StandardWallCreator(), new StandardRoomCreator(), new StandardDoorCreator());
		MazeStrategyFactory bombed = new MazeStrategyFactory(
				new BombedWallCreator(), new RoomWithABombCreator(), new StandardDoorCreator());
		MazeStrategyFactory enchanted = new MazeStrategyFactory(
				new StandardWallCreator(), new EnchantedRoomCreator(), new DoorNeedingSpellCreator());

		System.out.println(game.createMaze(simple));
		System.out.println(game.createMaze(bombed));
		System.out.println(game.createMaze(enchanted));
	}

	// collaborations.strategy.swing -> JDK Swing (UIDefaults.LazyValue / ActiveValue)
	private static void strategySwing() {
		System.out.println("===== collaborations.strategy.swing =====");

		// Gerçekte UIManager.setLookAndFeel(...) ile seçilir.
		// Sadece LookAndFeel değişir, SettingsDialog kodu değişmez.
		for (LookAndFeel lookAndFeel : Arrays.asList(new MetalLookAndFeel(), new MotifLookAndFeel())) {
			new SettingsDialog(lookAndFeel.getDefaults()).show();
		}
	}

	// collaborations.singleton.gof.maze -> GoF Singleton, uygulama genelinde tek factory
	// Aileyi değiştirmek için program MAZESTYLE=bombed veya MAZESTYLE=enchanted ile başlatılır.
	private static void singletonGofMaze() {
		System.out.println("===== collaborations.singleton.gof.maze =====");
		me.erano.com.dp.afactory.collaborations.singleton.gof.maze.factories.MazeFactory factory = me.erano.com.dp.afactory.collaborations.singleton.gof.maze.factories.MazeFactory.instance();
		System.out.println(new me.erano.com.dp.afactory.collaborations.singleton.gof.maze.MazeGame().createMaze(factory));
		System.out.println("same factory=" + (factory == me.erano.com.dp.afactory.collaborations.singleton.gof.maze.factories.MazeFactory.instance())
				+ ", same wall=" + (factory.makeWall() == factory.makeWall()));
	}

	// collaborations.singleton.chronology -> java.time.chrono.Chronology, aile başına bir singleton
	private static void singletonChronology() {
		System.out.println("===== collaborations.singleton.chronology =====");
		LocalDate start = LocalDate.of(2026, 12, 19);

		// Sadece Chronology değişir, Subscription kodu değişmez.
		for (Chronology chronology : Arrays.asList(IsoChronology.INSTANCE, ThaiBuddhistChronology.INSTANCE)) {
			new Subscription(chronology).printRenewal(start);
		}

		// Farklı ailelerin product'ları karıştırılırsa hata alınır.
		try {
			IsoChronology.INSTANCE.date(start).plus(ThaiBuddhistChronology.INSTANCE.period(0, 1, 0));
		} catch (DateTimeException e) {
			System.out.println(e.getMessage());
		}
	}

	// collaborations.builder.gof.maze -> GoF MazeBuilder, parçalarını MazeFactory'den alır
	private static void builderGofMaze() {
		System.out.println("===== collaborations.builder.gof.maze =====");
		me.erano.com.dp.afactory.collaborations.builder.gof.maze.MazeGame game = new me.erano.com.dp.afactory.collaborations.builder.gof.maze.MazeGame();

		// Builder aynı kalır, sadece factory değişir.
		System.out.println(game.createMaze(new StandardMazeBuilder(new me.erano.com.dp.afactory.collaborations.builder.gof.maze.factories.MazeFactory())));
		System.out.println(game.createMaze(new StandardMazeBuilder(new me.erano.com.dp.afactory.collaborations.builder.gof.maze.factories.BombedMazeFactory())));
		System.out.println(game.createMaze(new StandardMazeBuilder(new me.erano.com.dp.afactory.collaborations.builder.gof.maze.factories.EnchantedMazeFactory())));
	}

	// collaborations.builder.opentelemetry -> OpenTelemetry Meter, factory ailesine uygun builder döner
	private static void builderOpenTelemetry() {
		System.out.println("===== collaborations.builder.opentelemetry =====");

		// SDK kurulu değil: aynı kod çalışır, hiçbir şey ölçülmez.
		new CheckoutService(DefaultMeter.INSTANCE).checkout(100);

		SdkMeter sdkMeter = new SdkMeter();
		CheckoutService checkoutService = new CheckoutService(sdkMeter);
		checkoutService.checkout(250);
		checkoutService.checkout(99.5);
		sdkMeter.printMetrics();
	}

	// collaborations.decorator.p6spy.jdbc -> P6Spy (ConnectionWrapper), classic.javase.jdbc'nin üstüne SQL loglama ekler
	// Sınıf adı classic.javase.jdbc ile aynı olduğu için tam adıyla yazıldı.
	private static void decoratorP6SpyJdbc() {
		System.out.println("===== collaborations.decorator.p6spy.jdbc =====");

		// classic.javase.jdbc'den tek fark URL'deki "p6spy:". UserRepository ve sürücüler değişmez.
		new me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.UserRepository("jdbc:p6spy:postgresql://localhost:5432/app").save("Ali", "ali@example.com", 30, true);
		new me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.UserRepository("jdbc:p6spy:mysql://localhost:3306/app").save("O'Brien", "obrien@example.com", 42, false);
	}

	// collaborations.bridge.awt -> java.awt (Component / ComponentPeer), peer'ları ComponentFactory yaratır
	private static void bridgeAwt() {
		System.out.println("===== collaborations.bridge.awt =====");

		// Gerçekte platforma göre otomatik seçilir (Toolkit.getDefaultToolkit()).
		// Sadece toolkit değişir, CounterWindow ve component'ler değişmez.
		for (ComponentFactory toolkit : Arrays.asList(new XToolkit(), new WToolkit())) {
			CounterWindow window = new CounterWindow();
			window.show(toolkit);
			window.clickButton();
		}
	}

	// collaborations.bridge.jmonkeyengine -> jMonkeyEngine (GLRenderer / GL, GLFbo), parçaları JmeContext seçer
	private static void bridgeJMonkeyEngine() {
		System.out.println("===== collaborations.bridge.jmonkeyengine =====");

		// Sadece context değişir, ShadowScene ve GLRenderer değişmez.
		for (JmeContext context : Arrays.asList(new LwjglContext(), new OGLESContext())) {
			new ShadowScene(context.getRenderer()).render();
		}
	}

	// collaborations.proxy.hikaricp.jdbc -> HikariCP (ProxyConnection), close() bağlantıyı havuza iade eder
	// Bazı sınıf adları classic.javase.jdbc ile aynı olduğu için tam adlarıyla yazıldı.
	private static void proxyHikariCpJdbc() {
		System.out.println("===== collaborations.proxy.hikaricp.jdbc =====");
		try (HikariDataSource dataSource = new HikariDataSource("jdbc:postgresql://localhost:5432/app", 1)) {
			// İki kayıt, tek fiziksel bağlantı: "connected" bir kez yazılır.
			me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.UserRepository repository = new me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.UserRepository(dataSource);
			repository.save("Ali", "ali@example.com", 30, true);
			repository.save("Ayşe", "ayse@example.com", 28, true);

			// İade edilen bağlantının statement'ı artık kullanılamaz.
			me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.Connection connection = dataSource.getConnection();
			me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.products.statement.PreparedStatement statement = connection.prepareStatement("DELETE FROM users");
			connection.close();
			try {
				statement.executeUpdate();
			} catch (IllegalStateException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	// collaborations.proxy.spring.jdbc -> Spring LazyConnectionDataSourceProxy, bağlantı ilk kullanımda açılır
	private static void proxySpringJdbc() {
		System.out.println("===== collaborations.proxy.spring.jdbc =====");
		DriverManagerDataSource dataSource = new DriverManagerDataSource("jdbc:postgresql://localhost:5432/app");

		System.out.println("-- without proxy");
		new UserService(dataSource).changeEmail("Ali", "invalid");

		// Geçersiz istekte bağlantı hiç açılmaz.
		System.out.println("-- with proxy");
		UserService userService = new UserService(new LazyConnectionDataSourceProxy(dataSource));
		userService.changeEmail("Ali", "invalid");
		userService.changeEmail("Ali", "ali@example.com");
	}

	// collaborations.proxy.spring.jms -> Spring CachingConnectionFactory, OrderMessaging classic.jakarta.jms ile aynı
	private static void proxySpringJms() {
		System.out.println("===== collaborations.proxy.spring.jms =====");
		CachingConnectionFactory connectionFactory = new CachingConnectionFactory(
				new me.erano.com.dp.afactory.collaborations.proxy.spring.jms.ActiveMQConnectionFactory("tcp://localhost:61616"));

		// Üç işlem de aynı Session'ı, iki gönderim aynı producer'ı kullanır (mesaj ID'si 1, 2 diye artar).
		me.erano.com.dp.afactory.collaborations.proxy.spring.jms.OrderMessaging messaging = new me.erano.com.dp.afactory.collaborations.proxy.spring.jms.OrderMessaging(connectionFactory);
		messaging.send("{\"orderId\": 1}");
		messaging.send("{\"orderId\": 2}");
		System.out.println("Received: " + messaging.receive());
		connectionFactory.destroy();
	}

	// collaborations.proxy.spring.jpa -> Spring SharedEntityManagerCreator (@PersistenceContext)
	private static void proxySpringJpa() {
		System.out.println("===== collaborations.proxy.spring.jpa =====");
		for (EntityManagerFactory entityManagerFactory : Arrays.asList(
				new HibernateEntityManagerFactory(), new EclipseLinkEntityManagerFactory())) {
			// Repository tek, ama her transaction'da başka bir EntityManager kullanır.
			me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.UserRepository repository = new me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.UserRepository(
					SharedEntityManagerCreator.createSharedEntityManager(entityManagerFactory));
			TransactionTemplate transactionTemplate = new TransactionTemplate(entityManagerFactory);

			transactionTemplate.execute(() -> {
				repository.save("Ali");
				repository.count();
			});
			transactionTemplate.execute(() -> repository.save("Ayşe"));

			// Transaction dışında okuma yapılabilir, yazma yapılamaz.
			repository.count();
			try {
				repository.save("Can");
			} catch (IllegalStateException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	// competitions.factorymethod.javase.collections -> java.util, Collection.iterator()
	private static void factoryMethodCollections() {
		System.out.println("===== competitions.factorymethod.javase.collections =====");
		ArrayList<String> arrayList = new ArrayList<>();
		LinkedList<String> linkedList = new LinkedList<>();
		for (String name : Arrays.asList("Ali", "Ayşe", "Can")) {
			arrayList.add(name);
			linkedList.add(name);
		}
		System.out.println(arrayList.iterator().getClass().getSimpleName() + " " + arrayList + " " + arrayList.contains("Can"));
		System.out.println(linkedList.iterator().getClass().getSimpleName() + " " + linkedList + " " + linkedList.contains("Can"));
	}

	// competitions.factorymethod.libgdx.pool -> libGDX, Pool.newObject()
	private static void factoryMethodLibGdxPool() {
		System.out.println("===== competitions.factorymethod.libgdx.pool =====");
		BulletPool bullets = new BulletPool();
		Bullet first = bullets.obtain();
		first.fire(10);
		System.out.println(first);
		bullets.free(first);

		// İkinci istekte yeni nesne yaratılmaz, aynı mermi sıfırlanmış olarak döner.
		Bullet second = bullets.obtain();
		System.out.println(second + ", same bullet=" + (first == second));

		// Dosya bir kez okunur, iki efekt onun kopyasıdır.
		ParticleEffectPool explosions = new ParticleEffectPool(new ParticleEffect("explosion.p"));
		explosions.obtain();
		explosions.obtain();
	}

	// competitions.factorymethod.paper.plugin -> Paper (Bukkit API), getDefaultWorldGenerator()
	private static void factoryMethodPaperPlugin() {
		System.out.println("===== competitions.factorymethod.paper.plugin =====");
		CraftServer server = new CraftServer();
		server.createWorld("world", new EconomyPlugin());
		server.createWorld("creative", new FlatWorldPlugin());
	}

	// competitions.prototype.apache.poi -> Apache POI, XSSFWorkbook.cloneSheet()
	private static void prototypeApachePoi() {
		System.out.println("===== competitions.prototype.apache.poi =====");
		XSSFWorkbook workbook = new XSSFWorkbook();
		CellStyle currency = new CellStyle("%.0f TL");

		// Bu değerleri kullanıcı girdi, hiçbir factory bilemez.
		XSSFSheet january = workbook.createSheet("Ocak");
		january.createCell("A1", 12000, currency);
		january.createCell("A2", 3500, currency);

		XSSFSheet february = workbook.cloneSheet(0, "Şubat");
		february.getCell("A2").setCellValue(4100);

		System.out.println(january);
		System.out.println(february);
	}

	// competitions.prototype.paper.itemstack -> Paper (Bukkit API), ItemStack.clone()
	private static void prototypePaperItemStack() {
		System.out.println("===== competitions.prototype.paper.itemstack =====");
		ItemStack sword = new ItemStack("DIAMOND_SWORD");
		sword.getItemMeta().setDisplayName("Ejder Kılıcı");
		sword.getItemMeta().setDamage(120);
		sword.getItemMeta().addEnchant("sharpness", 5);

		List<ItemStack> inventory = new java.util.ArrayList<>();
		inventory.add(sword);
		ItemStack copy = new DuplicateCommand().execute(inventory, 0);

		// Kopyaya eklenen büyü asıl kılıcı etkilemez.
		copy.getItemMeta().addEnchant("looting", 3);
		inventory.forEach(System.out::println);
	}

	// competitions.builder.javase.httpclient -> JDK java.net.http.HttpRequest
	private static void builderHttpClient() {
		System.out.println("===== competitions.builder.javase.httpclient =====");
		System.out.println(HttpRequest.newBuilder()
				.uri(URI.create("https://api.example.com/users"))
				.build());
		System.out.println(HttpRequest.newBuilder()
				.uri(URI.create("https://api.example.com/users"))
				.header("Content-Type", "application/json")
				.timeout(Duration.ofSeconds(5))
				.POST("{\"name\": \"Ali\"}")
				.build());
		try {
			HttpRequest.newBuilder().GET().build();
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	// competitions.builder.libgdx.model -> libGDX, ModelBuilder
	private static void builderLibGdxModel() {
		System.out.println("===== competitions.builder.libgdx.model =====");
		ModelBuilder modelBuilder = new ModelBuilder();
		modelBuilder.begin();
		modelBuilder.node();
		modelBuilder.part("hull", "box", "green");
		modelBuilder.part("tracks", "box", "black");
		modelBuilder.node(); // taret ayrı döner, bu yüzden ayrı node
		modelBuilder.part("barrel", "cylinder", "gray");
		System.out.println(modelBuilder.end());

		try {
			modelBuilder.part("hull", "box", "green");
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	// competitions.builder.paper.velocity -> PaperMC Velocity, ServerPing.Builder
	private static void builderVelocityServerPing() {
		System.out.println("===== competitions.builder.paper.velocity =====");
		ServerPing ping = ServerPing.builder()
				.version("Velocity 1.7.2-26.2")
				.onlinePlayers(42)
				.maximumPlayers(500)
				.description("Hoş geldin")
				.build();
		System.out.println(ping);
		System.out.println(new MaintenancePlugin().onProxyPing(ping));
	}

	// competitions.dicontainer.spring -> Spring GenericApplicationContext.registerBean(Class, Supplier)
	private static void diContainerSpring() {
		System.out.println("===== competitions.dicontainer.spring =====");

		// Gerçekte aile config'den seçilir (spring.profiles.active).
		// Sadece config değişir, InvoiceService kodu değişmez.
		for (ApplicationContextInitializer config : Arrays.asList(new LocalConfig(), new AwsConfig())) {
			GenericApplicationContext context = new GenericApplicationContext();
			config.initialize(context);
			context.registerBean(InvoiceService.class, () -> new InvoiceService(
					context.getBean(FileStorage.class), context.getBean(MessageQueue.class)));
			context.refresh();

			context.getBean(InvoiceService.class).createInvoice(1);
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
