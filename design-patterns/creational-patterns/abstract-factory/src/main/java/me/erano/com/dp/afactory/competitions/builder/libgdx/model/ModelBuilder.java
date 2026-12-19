package me.erano.com.dp.afactory.competitions.builder.libgdx.model;

// Builder -> com.badlogic.gdx.graphics.g3d.utils.ModelBuilder
//
// Neden Abstract Factory değil: yaratılan hep Model'dir, değişen onun kaç parçadan ve nasıl kurulduğudur.
//
// HttpRequest.Builder'dan farkı: orada sıra önemsizdir ve metotlar zincirlenir. Burada sıra önemlidir:
// part() o an açık olan node'a eklenir. Aynı builder begin() ile yeni bir model için tekrar kullanılır.
public class ModelBuilder {

    private Model model;
    private Node node;

    public void begin() {
        if (model != null) {
            throw new IllegalStateException("Call end() first");
        }
        node = null;
        model = new Model();
    }

    // Sonraki part() çağrıları bu node'a eklenir.
    public Node node() {
        checkBegun();
        node = new Node();
        model.nodes.add(node);
        node.id = "node" + model.nodes.size();
        return node;
    }

    // Sadeleştirme: gerçekte mesh ve material birer nesnedir.
    public void part(String id, String mesh, String material) {
        checkBegun();
        if (node == null) {
            node();
        }
        node.parts.add(id + "=" + mesh + "/" + material);
    }

    public Model end() {
        checkBegun();
        Model result = model;
        model = null;
        node = null;
        return result;
    }

    private void checkBegun() {
        if (model == null) {
            throw new IllegalStateException("Call begin() first");
        }
    }
}
