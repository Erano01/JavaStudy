package me.erano.com.dp.afactory.inheritance.parameterized.emf.products;

// ConcreteProduct -> her değişikliği loglayan özel gerçekleştirme
public class AuditedBookImpl extends BookImpl {

    @Override
    public void eSet(String feature, Object value) {
        super.eSet(feature, value);
        System.out.println("[audit] Book." + feature + " = " + value);
    }

    @Override
    public String toString() {
        return "Audited" + super.toString();
    }
}
