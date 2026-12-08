package me.erano.com;

import me.erano.com.gof.menu.MacroCommand;
import me.erano.com.gof.menu.SimpleCommand;
import me.erano.com.gof.menu.*;
import me.erano.com.example1.AddMemberCommand;
import me.erano.com.example1.Command;
import me.erano.com.example1.EWSService;
import me.erano.com.example1.MailTasksRunner;

import java.util.Arrays;

//This class is also represents as a Receiver
//knows how to perform the operations associated with carrying out a request. Any class may serve as a Receiver.
public class Application {

    //Command Design Pattern Intent ->
    // Encapsulate a request as an object, thereby letting you parameterize clients with different requests,
    // queue or log requests, and support undoable operations.

    // The command design pattern is an object alternative to call-back functions in procedural languages (passing an argument to a function and then executing another function).
    public static void main(String[] args) throws InterruptedException{
        gofMacroCommand();


        //gof.menu -> GoF Motivation
        Document document = new Document(Arrays.asList("line1", "line2", "line3"));

        me.erano.com.gof.menu.Command openCommand = (me.erano.com.gof.menu.Command) new OpenCommand(document);
        me.erano.com.gof.menu.Command closeCommand = (me.erano.com.gof.menu.Command) new CloseCommand(document);
        me.erano.com.gof.menu.Command copyCommand = (me.erano.com.gof.menu.Command) new CopyCommand(document, "line1");
        me.erano.com.gof.menu.Command pasteCommand = (me.erano.com.gof.menu.Command) new PasteCommand(document);

        Menu menu = new Menu();
        menu.addMenuItem(new MenuItem("Open Document", openCommand));
        menu.addMenuItem(new MenuItem("Close Document", closeCommand));
        menu.addMenuItem(new MenuItem("Copy Line", copyCommand));
        menu.addMenuItem(new MenuItem("Paste Line", pasteCommand));
        menu.showMenu();
        menu.select(1);
        menu.select(3);
        menu.select(4);
        menu.select(2);

        //ex1
        EWSService service = new EWSService();
        Command c1 = new AddMemberCommand("a@a.com", "spam", service);
        MailTasksRunner.getInstance().addCommand(c1);
        Command c2 = new AddMemberCommand("b@b", "spam", service);
        MailTasksRunner.getInstance().addCommand(c2);
        Thread.sleep(3000);
        MailTasksRunner.getInstance().shutdown();

        //java.lang.Runnable interface represents the Command Design Pattern.
    }

    // gof.menu -> GoF Sample Code'daki MacroCommand ve SimpleCommand (s. 240-241)
    private static void gofMacroCommand() {
        Document document = new Document(Arrays.asList("line1", "line2", "line3"));
        MacroCommand macro = new MacroCommand();
        macro.add(new SimpleCommand<>(document, Document::open));
        macro.add(new CopyCommand(document, "line2"));
        macro.add(new PasteCommand(document));
        macro.add(new SimpleCommand<>(document, Document::close));
        macro.execute();
    }
}
