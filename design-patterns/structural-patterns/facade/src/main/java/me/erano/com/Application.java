package me.erano.com;

import me.erano.com.gof.compiler.Compiler;
import me.erano.com.example1.EmailFacade;
import me.erano.com.example1.Order;
import me.erano.com.example2.BuyCryptoFacade;

public class Application {

	public static void main(String[] args) {
		
//		gof.compiler -> GoF Motivation
		Compiler compiler = new Compiler();
		String sourceCode = "public class Main { public static void main(String[] args) { System.out.println(\"Hello World!\"); } }";
		compiler.compile(sourceCode);

//		ex1
		Order order = new Order("101", 99.99);
		EmailFacade facade = new EmailFacade();

		boolean result = facade.sendOrderEmail(order);

		System.out.println("Order Email "+ (result?"sent!":"NOT sent..."));


//		ex2
		BuyCryptoFacade buyCrypto = new BuyCryptoFacade();
		buyCrypto.buyCryptocurrency(1000, "BTC");

//		java api facade example is java.net.URL, look at the URL.openStream method
		
	}
}
