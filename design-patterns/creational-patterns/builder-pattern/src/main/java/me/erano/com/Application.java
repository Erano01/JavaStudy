package me.erano.com;

import java.time.LocalDate;
import java.util.List;

import me.erano.com.builder.classic.endpoint.RequestExporter;
import me.erano.com.builder.classic.endpoint.SavedRequest;
import me.erano.com.builder.classic.endpoint.builders.CurlCommandBuilder;
import me.erano.com.builder.classic.endpoint.builders.HttpMessageBuilder;
import me.erano.com.builder.classic.endpoint.builders.UriBuilder;
import me.erano.com.builder.classic.gof.maze.CountingMazeBuilder;
import me.erano.com.builder.classic.gof.maze.MazeGame;
import me.erano.com.builder.classic.gof.maze.StandardMazeBuilder;
import me.erano.com.builder.classic.gof.rtf.ASCIIConverter;
import me.erano.com.builder.classic.gof.rtf.RTFReader;
import me.erano.com.builder.classic.gof.rtf.TeXConverter;
import me.erano.com.builder.classic.gof.rtf.TextWidgetConverter;
import me.erano.com.builder.competitions.staticfactorymethod.userdto.Address;
import me.erano.com.builder.competitions.staticfactorymethod.userdto.User;
import me.erano.com.builder.competitions.staticfactorymethod.userdto.UserDTO;
import me.erano.com.builder.staticnested.bukkit.firework.Color;
import me.erano.com.builder.staticnested.bukkit.firework.FireworkEffect;
import me.erano.com.builder.staticnested.endpoint.Endpoint;
import me.erano.com.builder.staticnested.okhttp.request.BridgeInterceptor;
import me.erano.com.builder.staticnested.okhttp.request.Request;
import me.erano.com.builder.staticnested.okhttp.request.RequestBody;
import me.erano.com.builder.step.cassandra.createtable.ClusteringOrder;
import me.erano.com.builder.step.cassandra.createtable.DataType;
import me.erano.com.builder.step.cassandra.createtable.SchemaBuilder;
import me.erano.com.builder.step.cassandra.createtable.steps.CreateTable;
import me.erano.com.builder.step.sponge.shapedcrafting.Ingredient;
import me.erano.com.builder.step.sponge.shapedcrafting.ItemStack;
import me.erano.com.builder.step.sponge.shapedcrafting.ItemType;
import me.erano.com.builder.step.sponge.shapedcrafting.RecipeRegistration;
import me.erano.com.builder.step.sponge.shapedcrafting.ShapedCraftingRecipe;

public class Application {

	public static void main(String[] args) {
		gofMaze();
		gofRtf();
		endpoint();
		bukkitFirework();
		okhttpRequest();
		staticNestedEndpoint();
		spongeShapedCrafting();
		cassandraCreateTable();
		userDto();
	}

	// classic.gof.maze -> GoF Sample Code (s. 101-105)
	private static void gofMaze() {
		MazeGame game = new MazeGame();
		System.out.println(game.createMaze(new StandardMazeBuilder()));

		CountingMazeBuilder counter = new CountingMazeBuilder();
		game.createMaze(counter);
		System.out.println("The maze has " + counter.getRooms() + " rooms and " + counter.getDoors() + " doors");

		CountingMazeBuilder complexCounter = new CountingMazeBuilder();
		game.createComplexMaze(complexCounter);
		System.out.println("The complex maze has " + complexCounter.getRooms() + " rooms");
	}

	// classic.gof.rtf -> GoF Motivation (s. 97-98)
	private static void gofRtf() {
		String rtf = "Hello \\fArial World\\par This is \\fTimes RTF\\par";

		ASCIIConverter asciiConverter = new ASCIIConverter();
		new RTFReader(asciiConverter).parseRTF(rtf);
		System.out.println("ASCII Text:\n" + asciiConverter.getASCIIText());

		TeXConverter texConverter = new TeXConverter();
		new RTFReader(texConverter).parseRTF(rtf);
		System.out.println("TeX Text:\n" + texConverter.getTeXText());

		TextWidgetConverter widgetConverter = new TextWidgetConverter();
		new RTFReader(widgetConverter).parseRTF(rtf);
		System.out.println("Text Widget:\n" + widgetConverter.getTextWidget());
	}

	// classic.endpoint -> aynı adımlardan üç farklı sunum
	private static void endpoint() {
		SavedRequest request = new SavedRequest("POST", "https://api.example.com", "/users",
				List.of(new SavedRequest.Param("team", "R&D"), new SavedRequest.Param("notify", "true")),
				List.of(new SavedRequest.Param("Content-Type", "application/json")),
				"{\"name\":\"Conan O'Brien\"}");
		RequestExporter exporter = new RequestExporter();

		UriBuilder uriBuilder = new UriBuilder();
		exporter.export(request, uriBuilder);
		System.out.println("URI:\n" + uriBuilder.getUri());

		CurlCommandBuilder curlBuilder = new CurlCommandBuilder();
		exporter.export(request, curlBuilder);
		System.out.println("curl:\n" + curlBuilder.getCommand());

		HttpMessageBuilder messageBuilder = new HttpMessageBuilder();
		exporter.export(request, messageBuilder);
		System.out.println("HTTP:\n" + messageBuilder.getMessage());

		// Parametre yoksa sonda "?" kalmaz
		UriBuilder plain = new UriBuilder();
		plain.baseUrl("https://api.example.com").path("/users");
		System.out.println(plain.getUri());
		try {
			new UriBuilder().getUri();
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	// staticnested.bukkit.firework -> isteğe bağlı değerler, birikerek eklenen renkler
	private static void bukkitFirework() {
		FireworkEffect.Builder builder = FireworkEffect.builder()
				.with(FireworkEffect.Type.STAR)
				.withColor(Color.RED, Color.ORANGE)
				.withFade(Color.WHITE)
				.withTrail();
		FireworkEffect effect = builder.build();
		System.out.println(effect);

		// Builder tekrar kullanılabilir, önce yaratılan efekt etkilenmez
		FireworkEffect second = builder.withColor(Color.YELLOW).build();
		System.out.println("first: " + effect.getColors() + " second: " + second.getColors());
		System.out.println("restored equals: " + effect.equals(FireworkEffect.deserialize(effect.serialize())));

		try {
			FireworkEffect.builder().withFlicker().build();
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	// staticnested.okhttp.request -> immutable nesneden newBuilder() ile yenisini kurmak
	private static void okhttpRequest() {
		Request userRequest = new Request.Builder()
				.url("https://api.example.com/users")
				.header("Accept", "application/json")
				.post(RequestBody.create("application/json", "{\"name\":\"Ada\"}"))
				.build();
		Request networkRequest = new BridgeInterceptor().toNetworkRequest(userRequest);
		System.out.println(userRequest);
		System.out.println("user headers:\n" + userRequest.headers());
		System.out.println("network headers:\n" + networkRequest.headers());

		try {
			new Request.Builder().method("GET", userRequest.body());
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		try {
			new Request.Builder().get().build();
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	// staticnested.endpoint -> zorunlu değer builder'ı başlatırken istenir
	private static void staticNestedEndpoint() {
		System.out.println(Endpoint.builder("https://freefoodparty.com")
				.path("/leaderboards")
				.queryParam("name", "JR AIZAMK")
				.build());
		System.out.println(Endpoint.builder("https://freefoodparty.com").build());
	}

	// step.sponge.shapedcrafting -> iki farklı yol, aynı tarif
	private static void spongeShapedCrafting() {
		Ingredient diamond = Ingredient.of(ItemType.DIAMOND);
		Ingredient stick = Ingredient.of(ItemType.STICK);
		ItemStack pickaxe = ItemStack.of(ItemType.DIAMOND_PICKAXE, 1);

		RecipeRegistration byAisle = ShapedCraftingRecipe.builder()
				.aisle("DDD", " S ", " S ")
				.where('D', diamond)
				.where('S', stick)
				.result(pickaxe)
				.group("pickaxes")
				.key("example:pickaxe_by_aisle")
				.build();
		RecipeRegistration byRows = ShapedCraftingRecipe.builder()
				.rows()
				.row(diamond, diamond, diamond)
				.row(1, stick, Ingredient.empty())
				.row(1, stick, Ingredient.empty())
				.result(pickaxe)
				.key("example:pickaxe_by_rows")
				.build();

		// Derlenmez, where() atlandı: ShapedCraftingRecipe.builder().aisle("DDD").result(pickaxe)

		ItemType d = ItemType.DIAMOND;
		ItemType s = ItemType.STICK;
		ItemType air = ItemType.AIR;
		ItemType[][] correct = { { d, d, d }, { air, s, air }, { air, s, air } };
		ItemType[][] shifted = { { d, d, d }, { s, air, air }, { s, air, air } };
		for (RecipeRegistration registration : List.of(byAisle, byRows)) {
			ShapedCraftingRecipe recipe = registration.recipe();
			System.out.println(registration.key() + " -> " + recipe.result() + " correct: " + recipe.isValid(correct)
					+ " shifted: " + recipe.isValid(shifted));
		}

		// Tasarımın açığı: derlenir, hata çalışma anında çıkar
		try {
			ShapedCraftingRecipe.builder().key("example:empty").build();
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	// step.cassandra.createtable -> partition key verilmeden build() yok
	private static void cassandraCreateTable() {
		// Derlenmez: SchemaBuilder.createTable("messages").build()
		// Derlenmez: SchemaBuilder.createTable("messages").withColumn("body", DataType.TEXT)
		CreateTable messages = SchemaBuilder.createTable("chat", "messages")
				.ifNotExists()
				.withPartitionKey("room_id", DataType.UUID)
				.withClusteringColumn("sent_at", DataType.TIMEUUID)
				.withStaticColumn("room_name", DataType.TEXT)
				.withColumn("body", DataType.TEXT);

		// Derlenmez, seçeneklerden sonra kolon eklenemez:
		// messages.withComment("...").withColumn("author", DataType.TEXT)
		System.out.println(messages
				.withClusteringOrder("sent_at", ClusteringOrder.DESC)
				.withDefaultTimeToLiveSeconds(86400)
				.build().query());

		// Her adım yeni nesne döner: yukarıdaki seçenekler messages'ı değiştirmedi
		System.out.println(messages.build().query());
		System.out.println(SchemaBuilder.createTable("users").withPartitionKey("id", DataType.UUID).build().query());
	}

	// competitions.staticfactorymethod.userdto -> builder gerekmeyen yer
	private static void userDto() {
		Address address = new Address();
		address.setHouseNumber("100");
		address.setStreet("State street");
		address.setCity("Example");
		address.setState("New Jersey");
		address.setZipcode("47998");
		User user = new User();
		user.setFirstName("Ada");
		user.setLastName("Lovelace");
		user.setBirthday(LocalDate.of(2001, 6, 15));
		user.setAddress(address);

		// Doğum gününden bir gün önce ve doğum gününde
		System.out.println(UserDTO.from(user, LocalDate.of(2026, 6, 14)).age());
		System.out.println(UserDTO.from(user, LocalDate.of(2026, 6, 15)));
	}
}
