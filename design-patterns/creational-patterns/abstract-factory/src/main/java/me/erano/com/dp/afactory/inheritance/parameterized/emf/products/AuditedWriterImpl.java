package me.erano.com.dp.afactory.inheritance.parameterized.emf.products;

// ConcreteProduct -> her değişikliği loglayan özel gerçekleştirme
public class AuditedWriterImpl extends WriterImpl {

    @Override
    public void eSet(String feature, Object value) {
        super.eSet(feature, value);
        System.out.println("[audit] Writer." + feature + " = " + value);
    }

    @Override
    public String toString() {
        return "Audited" + super.toString();
    }
}
