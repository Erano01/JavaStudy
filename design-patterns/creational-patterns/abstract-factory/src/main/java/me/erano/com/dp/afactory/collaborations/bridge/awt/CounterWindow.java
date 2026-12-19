package me.erano.com.dp.afactory.collaborations.bridge.awt;

import java.util.Arrays;
import java.util.List;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Component;
import me.erano.com.dp.afactory.collaborations.bridge.awt.components.CounterButton;
import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Label;
import me.erano.com.dp.afactory.collaborations.bridge.awt.factories.ComponentFactory;

// Client -> sadece component'leri kullanır. Peer'ları hiç görmez, factory'yi de yalnızca iletir.
public class CounterWindow {

    private final Label title = new Label("Sayaç");
    private final CounterButton button = new CounterButton();
    private final List<Component> components = Arrays.asList(title, button);

    public void show(ComponentFactory factory) {
        components.forEach(component -> component.addNotify(factory));
        components.forEach(Component::paint);
    }

    public void clickButton() {
        button.click();
        button.paint();
    }
}
