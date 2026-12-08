package me.erano.com.gof.help;

//Handler -> Handler is also mixin class for its subclasses.
public interface HelpHandler {

    void handleHelp(HelpRequest helpRequest);

    String getHandleInfo();
}
