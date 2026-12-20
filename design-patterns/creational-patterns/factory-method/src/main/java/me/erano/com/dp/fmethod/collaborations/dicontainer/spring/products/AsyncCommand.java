package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.products;

// ConcreteProduct -> Spring'de @Component @Scope("prototype")
public class AsyncCommand implements Command {

    private static int created;

    private final int number = ++created;
    private String state;

    @Override
    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String execute() {
        return "AsyncCommand#" + number + " " + state;
    }
}
