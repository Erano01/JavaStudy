package me.erano.com.gof.glyph;

import java.util.HashMap;
import java.util.Map;

public class GlyphFactory {
    private final Map<java.lang.Character, me.erano.com.gof.glyph.Character> characterMap = new HashMap<>();

    // Creates and returns shared flyweight objects (characters)
    public Character getCharacter(char charCode) {
        return characterMap.computeIfAbsent(charCode, Character::new);
    }

    // Unshared flyweight objects
    public Row createRow() {
        return new Row();
    }
    public Column createColumn() {
    	return new Column();
    }
}
