package me.erano.com.dp.fmethod.competitions.dicontainer.spring.products;

// State tutmaz, tek nesne herkese yeter -> singleton bean
public class AuditLog {

    public void write(String message) {
        System.out.println("audit: " + message);
    }
}
