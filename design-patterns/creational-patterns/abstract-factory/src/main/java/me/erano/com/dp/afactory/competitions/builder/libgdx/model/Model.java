package me.erano.com.dp.afactory.competitions.builder.libgdx.model;

import java.util.ArrayList;
import java.util.List;

// Product -> com.badlogic.gdx.graphics.g3d.Model
public class Model {

    final List<Node> nodes = new ArrayList<>();

    @Override
    public String toString() {
        return "Model" + nodes;
    }
}
