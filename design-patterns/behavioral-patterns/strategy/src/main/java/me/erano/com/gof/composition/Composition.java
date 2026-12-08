package me.erano.com.gof.composition;

//Context class
public class Composition {
    private Compositor compositor;

    public Composition(Compositor compositor) {
        this.compositor = compositor;
    }

    public void repair(String[] text) {
        compositor.compose(text);
    }

    public void setCompositor(Compositor compositor) {
        this.compositor = compositor;
    }
}
