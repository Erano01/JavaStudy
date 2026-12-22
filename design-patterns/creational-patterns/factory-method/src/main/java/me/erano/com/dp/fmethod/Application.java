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
import me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.VelocityChannelRegistrar;
import me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products.ChannelIdentifier;
import me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products.LegacyChannelIdentifier;
import me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products.MinecraftChannelIdentifier;
import me.erano.com.dp.fmethod.enums.guavacache.Segment;
import me.erano.com.dp.fmethod.collaborations.templatemethod.lwjgl.buffer.CLongBuffer;
import me.erano.com.dp.fmethod.collaborations.templatemethod.lwjgl.buffer.PointerBuffer;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.ModelBatch;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.Renderable;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.creators.DefaultShaderProvider;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.creators.DepthShaderProvider;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.creators.ShaderProvider;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container.GenericApplicationContext;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container.Scope;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.creators.CommandManager;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.creators.CommandManager$$SpringCGLIB$$0;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.products.AsyncCommand;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.products.Command;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.creators.AbstractHashedMap;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.creators.HashedMap;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.creators.LinkedMap;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.OrderedMapIterator;
import me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.TreePrinter;
import me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators.ArrayNode;
import me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators.JsonNode;
import me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators.ObjectNode;
import me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators.TextNode;
import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.ReaderUtil;
import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.creators.StringBufferFactory;
import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.pool.GenericObjectPool;
import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.World;
import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators.DefaultPool;
import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators.Pool;
import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators.ReflectionPool;
import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.products.Bullet;
import me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.creators.ComplexObjectInitializer;
import me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.creators.LazyInitializer;
import me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.products.ComplexObject;
import me.erano.com.dp.fmethod.collaborations.supplier.jdk.threadlocal.PacketSerializer;
import me.erano.com.dp.fmethod.collaborations.supplier.jdk.threadlocal.products.Kryo;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.Actions;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.Actor;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products.Action;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products.MoveToAction;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.TermCollector;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.creators.Analyzer;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.creators.ProductAnalyzer;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.creators.WhitespaceAnalyzer;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.RootBeanDefinition;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators.DefaultListableBeanFactory;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies.CglibSubclassingInstantiationStrategy;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies.InstantiationStrategy;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies.SimpleInstantiationStrategy;
import me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.ReportWriter;
import me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers.ForgetfulMapper;
import me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers.ObjectMapper;
import me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers.SerializationFeature;
import me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers.XmlMapper;
import me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.creators.ParticleEffectPool;
import me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.products.ParticleEffect;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.Game;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories.Audio;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories.MockAudio;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories.OpenALLwjgl3Audio;
import me.erano.com.dp.fmethod.competitions.builder.spring.uri.UriComponents;
import me.erano.com.dp.fmethod.competitions.builder.spring.uri.UriComponentsBuilder;
import me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.EnemySpawner;
import me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products.Geometry;
import me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products.Material;
import me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products.Mesh;
import me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products.Node;
import me.erano.com.dp.fmethod.competitions.prototype.spring.mail.SimpleMailMessage;
import me.erano.com.dp.fmethod.competitions.prototype.spring.mail.SimpleOrderManager;
import me.erano.com.dp.fmethod.competitions.staticfactorymethod.lwjgl.stack.Configuration;
import me.erano.com.dp.fmethod.competitions.staticfactorymethod.lwjgl.stack.FrameRenderer;
import me.erano.com.dp.fmethod.competitions.staticfactorymethod.lwjgl.stack.MemoryStack;
import me.erano.com.dp.fmethod.competitions.staticfactorymethod.spring.http.HttpStatusCode;
import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.AssetManager;
import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.AssetTextureProvider;
import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.Model;
import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.TextureProvider;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.DataSource;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.JdbcTemplate;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.ResultSet;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.factorymethod.ActorMappingQuery;
import me.erano.com.dp.fmethod.competitions.supplier.spring.async.AsyncExecutionSupport;
import me.erano.com.dp.fmethod.competitions.supplier.spring.async.products.AlertingExceptionHandler;

public class Application {

    public static void main(String[] args) {
        gofDocument();
        gofManipulator();
        gofParameterized();
        gofLazyInitialization();
        gofMaze();
        javaseCollections();
        velocityChannelIdentifier();
        guavaCache();
        lwjglBuffer();
        libgdxShader();
        springLookup();
        springInjection();
        commonsCollectionsMap();
        jacksonNode();
        libgdxPool();
        commonsPool();
        jdkThreadLocal();
        commonsLangLazyInitializer();
        libgdxActions();
        springInstantiationStrategy();
        luceneAnalyzer();
        libgdxParticleEffectPool();
        jacksonMapperCopy();
        lwjglMemoryStack();
        springHttpStatus();
        springSingletonSupplier();
        springRowMapper();
        libgdxTextureProvider();
        libgdxAudio();
        jmeSpatialClone();
        springTemplateMessage();
        springUriBuilder();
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

    // classic.staticfactory.paper.velocity -> GoF Factory Method değil: tek product, girdiye göre üç yaratma yolu
    private static void velocityChannelIdentifier() {
        ChannelIdentifier brand = MinecraftChannelIdentifier.forDefaultNamespace("brand");
        ChannelIdentifier parsed = MinecraftChannelIdentifier.from("minecraft:brand");
        ChannelIdentifier chat = MinecraftChannelIdentifier.create("myplugin", "chat");
        System.out.println(brand + " equals: " + brand.equals(parsed) + " same object: " + (brand == parsed));
        // Parametre tipi aynı (String), anlamı farklı: forDefaultNamespace() metni ayırmaz
        System.out.println("  from: " + MinecraftChannelIdentifier.from("myplugin:chat").getId());
        System.out.println("  forDefaultNamespace: " + MinecraftChannelIdentifier.forDefaultNamespace("myplugin:chat").getId());
        try {
            MinecraftChannelIdentifier.create("MyPlugin", "chat");
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }

        VelocityChannelRegistrar registrar = new VelocityChannelRegistrar();
        registrar.register(chat, new LegacyChannelIdentifier("BungeeCord"));
        System.out.println("  bungeecord:main -> " + registrar.getFromId("bungeecord:main"));
        registrar.getModernChannelIds().stream().map(ChannelIdentifier::getId).sorted()
                .forEach(id -> System.out.println("  modern: " + id));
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

    // collaborations.templatemethod.lwjgl -> slice() adımları sabit, create() alt sınıfta
    private static void lwjglBuffer() {
        PointerBuffer pointers = PointerBuffer.allocate(4);
        PointerBuffer pointerSlice = pointers.slice(1, 2);
        CLongBuffer longs = CLongBuffer.allocate(4);
        CLongBuffer longSlice = longs.slice(1, 2);
        System.out.println(pointerSlice);
        System.out.println(longSlice);

        // slice kopya değildir: ona yazılan değer asıl buffer'da görünür
        pointerSlice.put(0, 42);
        System.out.println("pointers[1] = " + pointers.get(1));

        // duplicate'in konumu bağımsızdır
        longs.put(7).put(8);
        CLongBuffer copy = longs.duplicate();
        copy.put(9);
        System.out.println(longs + " " + copy + " longs[2] = " + longs.get(2));
    }

    // collaborations.templatemethod.libgdx -> getShader() adımları sabit, createShader() alt sınıfta
    private static void libgdxShader() {
        for (ShaderProvider provider : List.of(new DefaultShaderProvider(), new DepthShaderProvider())) {
            System.out.println(provider.getClass().getSimpleName());
            ModelBatch batch = new ModelBatch(provider);
            batch.render(new Renderable("wall", false, "diffuseTexture"));
            batch.render(new Renderable("floor", false, "diffuseTexture")); // wall'un shader'ı tekrar kullanılır
            batch.render(new Renderable("lamp", false, "diffuseColor"));
            batch.render(new Renderable("player", true, "diffuseTexture"));
            batch.dispose();
        }
    }

    // collaborations.dicontainer.spring -> factory method'u container'ın ürettiği alt sınıf override eder
    private static void springLookup() {
        GenericApplicationContext context = new GenericApplicationContext();
        context.registerBean(Command.class, Scope.PROTOTYPE, AsyncCommand::new);
        // Gerçekte sadece CommandManager kaydedilir, alt sınıfı Spring üretir
        context.registerBean(CommandManager.class, Scope.SINGLETON, () -> new CommandManager$$SpringCGLIB$$0(context));

        CommandManager manager = context.getBean(CommandManager.class);
        System.out.println(manager.getClass().getSimpleName());
        System.out.println(manager.process("import"));
        System.out.println(manager.process("export"));
    }

    // competitions.dicontainer.spring -> alt sınıf yok, product veya provider'ı enjekte edilir
    private static void springInjection() {
        me.erano.com.dp.fmethod.competitions.dicontainer.spring.container.GenericApplicationContext context =
                new me.erano.com.dp.fmethod.competitions.dicontainer.spring.container.GenericApplicationContext();
        context.registerBean(me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.AuditLog.class,
                me.erano.com.dp.fmethod.competitions.dicontainer.spring.container.Scope.SINGLETON,
                me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.AuditLog::new);
        context.registerBean(me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.Command.class,
                me.erano.com.dp.fmethod.competitions.dicontainer.spring.container.Scope.PROTOTYPE,
                me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.AsyncCommand::new);
        context.registerBean(me.erano.com.dp.fmethod.competitions.dicontainer.spring.CommandManager.class,
                me.erano.com.dp.fmethod.competitions.dicontainer.spring.container.Scope.SINGLETON,
                () -> new me.erano.com.dp.fmethod.competitions.dicontainer.spring.CommandManager(
                        context.getBean(me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.AuditLog.class),
                        context.getBeanProvider(me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.Command.class)));

        me.erano.com.dp.fmethod.competitions.dicontainer.spring.CommandManager manager =
                context.getBean(me.erano.com.dp.fmethod.competitions.dicontainer.spring.CommandManager.class);
        manager.process("import");
        manager.process("export");
    }

    // collaborations.iterator.commonscollections.map -> entry ve iterator factory method'ları birlikte override edilir
    private static void commonsCollectionsMap() {
        for (AbstractHashedMap<String, Integer> born : List.of(new HashedMap<String, Integer>(), new LinkedMap<String, Integer>())) {
            born.put("Grace", 1906);
            born.put("Ada", 1815);
            born.put("Linus", 1969);
            born.put("Alan", 1912);
            System.out.println(born.getClass().getSimpleName());
            System.out.println("  mapIterator: " + born.mapIterator().getClass().getSimpleName());
            System.out.println("  entrySet iterator: " + born.entrySet().iterator().getClass().getSimpleName());
            System.out.println("  toString: " + born); // mapIterator() ile
            System.out.println("  keySet: " + born.keySet()); // AbstractMap -> entrySet() -> createEntrySetIterator()
            System.out.println("  equals java.util.HashMap: " + born.equals(new java.util.HashMap<>(born)));
        }

        // Daraltılmış product: geriye de gidilebilir
        LinkedMap<String, Integer> born = new LinkedMap<>();
        born.put("Grace", 1906);
        born.put("Ada", 1815);
        born.put("Linus", 1969);
        OrderedMapIterator<String, Integer> iterator = born.mapIterator();
        while (iterator.hasNext()) {
            iterator.next();
        }
        System.out.print("LinkedMap backwards:");
        while (iterator.hasPrevious()) {
            System.out.print(" " + iterator.previous());
        }
        System.out.println();

        // Boş map'te yeni iterator yaratılmaz
        System.out.println("empty entrySet iterator: " + new HashedMap<String, Integer>().entrySet().iterator().getClass().getSimpleName());
    }

    // collaborations.iterator.jackson.databind -> varsayılan product boş iterator, container'lar override eder
    private static void jacksonNode() {
        ObjectNode root = new ObjectNode()
                .put("name", "Ada")
                .put("born", 1815)
                .set("languages", new ArrayNode().add("English").add("French"))
                .set("children", new ArrayNode());
        TreePrinter.print(root);

        System.out.print("fieldNames:");
        root.fieldNames().forEachRemaining(name -> System.out.print(" " + name));
        System.out.println();

        for (JsonNode node : List.of(root, new ArrayNode().add(1), new TextNode("Ada"))) {
            System.out.println(node.getClass().getSimpleName() + " elements: " + node.elements().getClass().getSimpleName());
        }
    }

    // collaborations.objectpool.libgdx.pool -> havuzun kendisi Creator, boşken newObject() çağırır
    @SuppressWarnings("deprecation")
    private static void libgdxPool() {
        World world = new World(); // anonim ConcreteCreator
        world.fire(0, 0);
        world.fire(50, 0);
        System.out.println("fired: " + world.getActiveBullets() + " free: " + world.getBulletPool().getFree());
        world.update(1f); // ikincisi x > 100 olur ve havuza döner
        System.out.println("after update: " + world.getActiveBullets() + " free: " + world.getBulletPool().getFree());
        world.fire(0, 10); // yeni nesne yaratılmaz, geri dönen kullanılır
        System.out.println("fired again: " + world.getActiveBullets() + " free: " + world.getBulletPool().getFree());

        // Diğer ConcreteCreator'lar: kendi alt sınıfını yazmadan
        for (Pool<Bullet> pool : List.of(new DefaultPool<>(Bullet::new), new ReflectionPool<>(Bullet.class))) {
            pool.fill(2);
            System.out.println(pool.getClass().getSimpleName() + " filled, free: " + pool.getFree() + " obtain: " + pool.obtain());
        }
    }

    // collaborations.objectpool.commonspool -> havuz factory nesnesine devreder, factory method onun içinde
    private static void commonsPool() {
        GenericObjectPool<StringBuffer> pool = new GenericObjectPool<>(new StringBufferFactory());
        ReaderUtil readerUtil = new ReaderUtil(pool);
        try {
            System.out.println(readerUtil.readToString(new java.io.StringReader("first")));
            System.out.println(readerUtil.readToString(new java.io.StringReader("second"))); // aynı buffer, boşaltılmış
            System.out.println("idle: " + pool.getNumIdle() + " active: " + pool.getNumActive());

            StringBuffer a = pool.borrowObject();
            StringBuffer b = pool.borrowObject(); // havuzda tek buffer vardı, ikincisi yaratılır
            System.out.println("borrowed two, same object: " + (a == b) + " active: " + pool.getNumActive());
            pool.returnObject(a);
            pool.returnObject(b);
            System.out.println("idle: " + pool.getNumIdle() + " active: " + pool.getNumActive());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // collaborations.supplier.jdk.threadlocal -> gizli ConcreteCreator supplier'ı çağırır
    private static void jdkThreadLocal() {
        // ThreadLocal tipini import etmemek için: java.lang.ThreadLocal ile aynı adı taşır
        for (var threadLocal : List.of(PacketSerializer.kryos, PacketSerializer.suppliedKryos)) {
            System.out.println(threadLocal.getClass().getName().replaceAll(".*\\.", ""));
            Kryo first = threadLocal.get();
            System.out.println("  main: " + first + ", again: " + threadLocal.get() + " registered String: " + first.isRegistered(String.class));
            Thread worker = new Thread(() -> System.out.println("  worker: " + threadLocal.get()));
            worker.start();
            try {
                worker.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // collaborations.supplier.commonslang.concurrent -> supplier'ı Creator'ın kendisi tutar
    private static void commonsLangLazyInitializer() {
        // 3.13 yolu: alt sınıf
        LazyInitializer<ComplexObject> subclassed = new ComplexObjectInitializer();
        // 3.14 yolu: builder ve supplier
        LazyInitializer<ComplexObject> supplied = LazyInitializer.<ComplexObject>builder()
                .setInitializer(ComplexObject::new)
                .get();
        for (LazyInitializer<ComplexObject> initializer : List.of(subclassed, supplied)) {
            System.out.println(initializer.getClass().getSimpleName() + " initialized: " + initializer.isInitialized());
            ComplexObject object = initializer.get(); // burada yaratılır
            System.out.println("  same object: " + (object == initializer.get()) + " initialized: " + initializer.isInitialized());
        }
    }

    // collaborations.supplier.libgdx.scene2d -> her action türü ::new ile kaydedilir, havuzu DefaultPool olur
    private static void libgdxActions() {
        Actor player = new Actor("player");
        MoveToAction move = Actions.moveTo(100, 50, 1);
        player.addAction(move);
        player.addAction(Actions.fadeOut(0.5f));
        player.act(0.5f);
        System.out.println(player + " free MoveToAction: " + Actions.ACTION_POOLS.getPool(MoveToAction.class).getFree());
        player.act(0.5f); // ikisi de biter ve havuzlarına döner
        System.out.println(player + " free MoveToAction: " + Actions.ACTION_POOLS.getPool(MoveToAction.class).getFree());

        MoveToAction again = Actions.moveTo(0, 0, 1);
        System.out.println("reused MoveToAction: " + (again == move) + ", pool: " + again.getPool().getClass().getSimpleName());

        try {
            Actions.action(Action.class); // kaydedilmemiş tür
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    // collaborations.strategy.spring.beans -> createBean() yaratma işini InstantiationStrategy'ye devreder
    private static void springInstantiationStrategy() {
        // Scope, Command ve CommandManager tam adıyla: dicontainer örneğindekilerle aynı adı taşırlar
        for (InstantiationStrategy strategy : List.of(new SimpleInstantiationStrategy(), new CglibSubclassingInstantiationStrategy())) {
            System.out.println(strategy.getClass().getSimpleName());
            DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
            factory.setInstantiationStrategy(strategy);
            factory.registerBeanDefinition("command", new RootBeanDefinition(
                    me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.products.Command.class,
                    me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.Scope.PROTOTYPE));
            factory.registerBeanDefinition("commandManager", new RootBeanDefinition(
                    me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.products.CommandManager.class,
                    me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.Scope.SINGLETON));

            System.out.println("  command: " + factory.getBean("command").getClass().getSimpleName()
                    + " same object: " + (factory.getBean("command") == factory.getBean("command")));
            try {
                me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.products.CommandManager manager =
                        (me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.products.CommandManager) factory.getBean("commandManager");
                System.out.println("  commandManager: " + manager.getClass().getSimpleName()
                        + " same object: " + (manager == factory.getBean("commandManager")));
                System.out.println("  " + manager.process("import"));
            } catch (UnsupportedOperationException e) {
                System.out.println("  commandManager: " + e.getMessage());
            }
        }
    }

    // collaborations.strategy.lucene.analysis -> strategy, factory method'un ne zaman çağrılacağını belirler
    private static void luceneAnalyzer() {
        System.out.println("WhitespaceAnalyzer");
        TermCollector whitespace = new TermCollector(new WhitespaceAnalyzer());
        System.out.println("  title: " + whitespace.collect("title", "Red Shoe"));
        System.out.println("  title: " + whitespace.collect("title", "Blue Hat")); // component tekrar kullanılır

        // Aynı ConcreteCreator, farklı strategy
        System.out.println("ProductAnalyzer GLOBAL");
        TermCollector global = new TermCollector(new ProductAnalyzer(Analyzer.GLOBAL_REUSE_STRATEGY));
        System.out.println("  title: " + global.collect("title", "Red Shoe"));
        System.out.println("  sku: " + global.collect("sku", "RS-42")); // yanlış: title'ın component'i kullanılır

        System.out.println("ProductAnalyzer PER_FIELD");
        TermCollector perField = new TermCollector(new ProductAnalyzer(Analyzer.PER_FIELD_REUSE_STRATEGY));
        System.out.println("  title: " + perField.collect("title", "Red Shoe"));
        System.out.println("  sku: " + perField.collect("sku", "RS-42"));
        System.out.println("  title: " + perField.collect("title", "Blue Hat")); // yeni component yaratılmaz
    }

    // collaborations.prototype.libgdx.particle -> factory method eldeki prototype'ı kopyalar
    private static void libgdxParticleEffectPool() {
        ParticleEffect explosion = new ParticleEffect();
        explosion.load("explosion.p"); // dosya sadece burada okunur
        ParticleEffectPool pool = new ParticleEffectPool(explosion);

        ParticleEffectPool.PooledEffect first = pool.obtain();
        ParticleEffectPool.PooledEffect second = pool.obtain();
        first.scaleEffect(2);
        first.update(0.5f);
        System.out.println("first:  " + first);
        System.out.println("second: " + second); // etkilenmez
        first.free();
        ParticleEffectPool.PooledEffect again = pool.obtain();
        System.out.println("reused: " + (again == first) + " " + again); // ölçüsü prototype'tan geri alındı
    }

    // collaborations.prototype.jackson.databind -> copy() metodunun kendisi factory method
    private static void jacksonMapperCopy() {
        java.util.Map<String, Object> report = new java.util.LinkedHashMap<>();
        report.put("title", "Sales");
        report.put("count", 3);
        for (ObjectMapper shared : List.of(new ObjectMapper(), new XmlMapper(), new ForgetfulMapper())) {
            shared.enable(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS);
            System.out.println(shared.getClass().getSimpleName());
            try {
                System.out.println(new ReportWriter(shared).write(report)); // sıralama ayarı kopyaya geçer
                System.out.println("shared: " + shared.writeValueAsString(report)); // INDENT_OUTPUT ona geçmez
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // competitions.staticfactorymethod.lwjgl.stack -> sınıfı metot kendisi seçer
    private static void lwjglMemoryStack() {
        for (boolean debug : new boolean[] { false, true }) {
            Configuration.DEBUG_STACK.set(debug);
            MemoryStack stack = MemoryStack.create(64);
            System.out.println(stack.getClass().getSimpleName());
            FrameRenderer renderer = new FrameRenderer(stack);
            renderer.render();
            renderer.begin();
            renderer.end(); // sadece debug sürümü uyarır
        }
        Configuration.DEBUG_STACK.set(null);
    }

    // competitions.staticfactorymethod.spring.http -> hazır sabit veya yeni nesne
    private static void springHttpStatus() {
        for (int code : new int[] { 200, 404, 499 }) {
            HttpStatusCode status = HttpStatusCode.valueOf(code);
            System.out.println(status + " " + status.getClass().getSimpleName() + " error: " + status.isError()
                    + " same object: " + (status == HttpStatusCode.valueOf(code)));
        }
    }

    // competitions.supplier.spring.async -> alt sınıf yerine supplier
    private static void springSingletonSupplier() {
        Runnable failing = () -> {
            throw new IllegalStateException("mail server down");
        };
        for (AsyncExecutionSupport support : List.of(new AsyncExecutionSupport(null), new AsyncExecutionSupport(AlertingExceptionHandler::new))) {
            System.out.println("AsyncExecutionSupport");
            support.execute("ok", () -> System.out.println("  no handler yet"));
            support.execute("sendMail", failing);
            support.execute("sendMail", failing); // handler tekrar yaratılmaz
        }
    }

    // competitions.strategy.spring.jdbc -> RowMapper ve Factory Method'lu karşılığı MappingSqlQuery
    private static void springRowMapper() {
        DataSource dataSource = sql -> new ResultSet(List.of(
                java.util.Map.of("id", 1, "first_name", "Ada", "last_name", "Lovelace"),
                java.util.Map.of("id", 2, "first_name", "Alan", "last_name", "Turing")));
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        // Aynı nesne, iki farklı product
        List<me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.products.Actor> actors = jdbcTemplate.query(
                "select id, first_name, last_name from t_actor",
                (rs, rowNum) -> new me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.products.Actor(
                        rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name")));
        List<String> names = jdbcTemplate.query("select last_name from t_actor", (rs, rowNum) -> rs.getString("last_name"));
        System.out.println("RowMapper: " + actors);
        System.out.println("RowMapper: " + names);
        // Factory Method: her product için alt sınıf
        System.out.println("MappingSqlQuery same result: " + new ActorMappingQuery(dataSource).execute().equals(actors));
    }

    // competitions.strategy.libgdx.model -> texture'ın nereden geleceğini strategy belirler
    private static void libgdxTextureProvider() {
        List<String> files = List.of("wood.png");
        System.out.println("FileTextureProvider");
        Model chair = new Model(files);
        Model table = new Model(files);
        System.out.println("  shared: " + (chair.getTextures().get(0) == table.getTextures().get(0)));

        System.out.println("AssetTextureProvider");
        AssetManager assetManager = new AssetManager();
        assetManager.load("wood.png");
        TextureProvider provider = new AssetTextureProvider(assetManager);
        chair = new Model(files, provider);
        table = new Model(files, provider);
        System.out.println("  shared: " + (chair.getTextures().get(0) == table.getTextures().get(0)));
    }

    // competitions.abstractfactory.libgdx.audio -> Sound ve Music aynı aileden gelmek zorunda
    private static void libgdxAudio() {
        for (Audio audio : List.of(new OpenALLwjgl3Audio(2), new MockAudio())) {
            System.out.println(audio.getClass().getSimpleName());
            new Game(audio).run(); // OpenAL: 2 kaynak var, müzik birini tutar
        }
    }

    // competitions.prototype.jmonkeyengine.scene -> hazır sahne kopyalanır
    private static void jmeSpatialClone() {
        Mesh mesh = new Mesh(5000);
        Node ogre = new Node("ogre");
        ogre.attachChild(new Geometry("body", mesh, new Material("green")));
        EnemySpawner spawner = new EnemySpawner(ogre);

        Node first = (Node) spawner.spawn(10);
        Node second = (Node) spawner.spawn(20);
        Geometry firstBody = (Geometry) first.getChild(0);
        Geometry secondBody = (Geometry) second.getChild(0);
        firstBody.getMaterial().setColor("red");
        System.out.println(first + " " + second + " template: " + ogre);
        System.out.println("mesh shared: " + (firstBody.getMesh() == secondBody.getMesh())
                + ", child's parent is the clone: " + (firstBody.getParent() == first));
    }

    // competitions.prototype.spring.mail -> şablon mesaj her sipariş için kopyalanır
    private static void springTemplateMessage() {
        SimpleMailMessage template = new SimpleMailMessage(); // Spring'de @Bean
        template.setFrom("shop@example.com");
        template.setCc("archive@example.com");
        template.setSubject("Your order");

        SimpleOrderManager orderManager = new SimpleOrderManager(message -> {
            System.out.println("sent: " + message);
            message.getCc()[0] = "changed@example.com"; // kopyanın dizisi, şablona dokunmaz
        }, template);
        orderManager.placeOrder("ada@example.com", 1);
        orderManager.placeOrder("alan@example.com", 2);
        System.out.println("template: " + template);
    }

    // competitions.builder.spring.uri -> isteğe bağlı parçalar adım adım kurulur
    private static void springUriBuilder() {
        UriComponents search = UriComponentsBuilder.newInstance()
                .scheme("https").host("example.com").pathSegment("books", "search")
                .queryParam("author", "Lovelace").queryParam("page", 2)
                .build();
        UriComponents mail = UriComponentsBuilder.newInstance()
                .scheme("mailto").schemeSpecificPart("ada@example.com")
                .build();
        for (UriComponents uri : List.of(search, mail)) {
            System.out.println(uri.getClass().getSimpleName() + " " + uri);
        }
    }
}
