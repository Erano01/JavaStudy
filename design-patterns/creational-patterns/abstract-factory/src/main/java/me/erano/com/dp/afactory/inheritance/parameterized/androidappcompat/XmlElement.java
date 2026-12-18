package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat;

// Layout XML'indeki bir etiket. Örn: <Button android:text="Kaydet" />
public final class XmlElement {

    private final String name;
    private final String text;

    public XmlElement(String name, String text) {
        this.name = name;
        this.text = text;
    }

    public String getName() {
        return name;
    }

    public String getText() {
        return text;
    }
}
