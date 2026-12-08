package me.erano.com;

import me.erano.com.gof.compiler.AssignmentNode;
import me.erano.com.gof.compiler.CodeGeneratingVisitor;
import me.erano.com.gof.compiler.Program;
import me.erano.com.gof.compiler.TypeCheckingVisitor;
import me.erano.com.gof.compiler.VariableRefNode;
import me.erano.com.gof.equipment.Bus;
import me.erano.com.gof.equipment.Card;
import me.erano.com.gof.equipment.Chassis;
import me.erano.com.gof.equipment.FloppyDisk;
import me.erano.com.gof.equipment.InventoryVisitor;
import me.erano.com.gof.equipment.PricingVisitor;
import me.erano.com.gof.regex.AlternationExpression;
import me.erano.com.gof.regex.LiteralExpression;
import me.erano.com.gof.regex.REMatchingVisitor;
import me.erano.com.gof.regex.RegularExpression;
import me.erano.com.gof.regex.RepeatExpression;
import me.erano.com.gof.regex.SequenceExpression;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Application {

    public static void main(String[] args) {
        compilerExample();
        equipmentExample();
        regexExample();
    }

    // GoF Motivation (s. 331-333)
    private static void compilerExample() {
        Program program = new Program();
        program.add(new AssignmentNode(new VariableRefNode("x"), new VariableRefNode("y"))); // x = y
        program.add(new AssignmentNode(new VariableRefNode("x"), new VariableRefNode("s"))); // x = s

        Map<String, String> variableTypes = new HashMap<>();
        variableTypes.put("x", "int");
        variableTypes.put("y", "int");
        variableTypes.put("s", "String");

        TypeCheckingVisitor typeChecker = new TypeCheckingVisitor(variableTypes);
        program.accept(typeChecker);
        System.out.println("Type errors: " + typeChecker.getErrors()); // [x: int bekleniyor, String verildi]

        // Yalnızca aynı yapıda ikinci bir operasyonu göstermek için; gerçek derleyici tip hatasında dururdu
        CodeGeneratingVisitor codeGenerator = new CodeGeneratingVisitor();
        program.accept(codeGenerator);
        System.out.println("Code: " + codeGenerator.getCode()); // [LOAD y, STORE x, LOAD s, STORE x]
    }

    // GoF Sample Code, C++ (s. 339-342)
    private static void equipmentExample() {
        Bus bus = new Bus("MCA Bus", 5, new BigDecimal("50"), new BigDecimal("40"));
        bus.add(new Card("16Mbs Token Ring", 10, new BigDecimal("100"), new BigDecimal("90")));

        Chassis chassis = new Chassis("PC Chassis", 0, new BigDecimal("80"), new BigDecimal("60"));
        chassis.add(bus);
        chassis.add(new FloppyDisk("3.5in Floppy", 3, new BigDecimal("20"), new BigDecimal("15")));

        PricingVisitor pricing = new PricingVisitor();
        chassis.accept(pricing);
        System.out.println("Total price: " + pricing.getTotalPrice()); // 100 + 40 + 20 + 60 = 220

        InventoryVisitor inventory = new InventoryVisitor();
        chassis.accept(inventory);
        System.out.println("Inventory " + chassis.getName() + ": " + inventory.getInventory()); // {Bus=1, Card=1, Chassis=1, FloppyDisk=1}
    }

    // GoF Sample Code, Smalltalk (s. 342-344)
    private static void regexExample() {
        // (('dog ' | 'cat ') repeat & 'weather')
        RegularExpression expression = new SequenceExpression(
                new RepeatExpression(
                        new AlternationExpression(new LiteralExpression("dog "), new LiteralExpression("cat "))),
                new LiteralExpression("weather"));

        System.out.println(new REMatchingVisitor("dog dog cat weather").matches(expression)); // true
        System.out.println(new REMatchingVisitor("dog bird weather").matches(expression));    // false
    }
}
