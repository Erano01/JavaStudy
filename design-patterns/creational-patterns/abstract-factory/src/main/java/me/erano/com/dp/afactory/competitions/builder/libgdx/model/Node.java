package me.erano.com.dp.afactory.competitions.builder.libgdx.model;

import java.util.ArrayList;
import java.util.List;

// com.badlogic.gdx.graphics.g3d.model.Node -> modelin birlikte hareket eden bölümü
public class Node {

    String id;
    final List<String> parts = new ArrayList<>();

    @Override
    public String toString() {
        return id + parts;
    }
}
