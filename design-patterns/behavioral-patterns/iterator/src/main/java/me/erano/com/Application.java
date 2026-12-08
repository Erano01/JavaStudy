package me.erano.com;

import me.erano.com.gof.list.AbstractList;
import me.erano.com.gof.list.Employee;
import me.erano.com.gof.list.FilteringListTraverser;
import me.erano.com.gof.list.PrintNEmployees;
import me.erano.com.gof.list.ReverseListIterator;
import me.erano.com.gof.list.SkipList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Application {

    public static void main(String[] args) {
        gofList();

        // java.util.List -> Aggregate interface
        // java.util.ArrayList -> Concrete Aggregate Class
        // java.util.Iterator -> Iterator interface (declares hasNext(), next(), remove())
        // java.util.ListIterator -> Abstract iterator class that extends Iterator interface.
        // Each Concrete Iterator have decleration in its own aggregate object (inner class)
        List<String> list = new ArrayList<String>();
        list.add("Something1");
        list.add("Something2");
        list.add("Something3");
        // iterator() factory method returns appropriate concrete iterator for that aggregate object.
        // in this scenario, ArrayLists iterator() factory method calls listIterator()
        // method that exists in AbstractList and that method returns one of ListIterator<E>
        // iterator implementation that exists in AbstractList (inner class)
        Iterator<String> iterator = list.iterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // gof.list -> GoF Motivation ve Sample Code (s. 257-269), List ve Iterator java.util ile çakıştığı için tam adla yazıldı
    private static void gofList() {
        me.erano.com.gof.list.List<Employee> employees = new me.erano.com.gof.list.List<>();
        AbstractList<Employee> skipList = new SkipList<>();
        for (String name : new String[] {"Zeynep", "Ali", "Mehmet"}) {
            employees.add(new Employee(name));
            skipList.add(new Employee(name));
        }

        // external iterator: aynı metot her liste ve her yönle çalışır
        printEmployees(employees.createIterator());            // Zeynep, Ali, Mehmet
        printEmployees(new ReverseListIterator<>(employees));  // Mehmet, Ali, Zeynep
        printEmployees(skipList.createIterator());             // Ali, Mehmet, Zeynep (sıralı)

        // internal iterator
        new PrintNEmployees(employees, 2).traverse();          // Zeynep, Ali
        new FilteringListTraverser<Employee>(employees) {
            @Override
            protected boolean testItem(Employee employee) {
                return employee.getName().length() > 3;
            }

            @Override
            protected boolean processItem(Employee employee) {
                employee.print();
                return true;
            }
        }.traverse();                                          // Zeynep, Mehmet
    }

    private static void printEmployees(me.erano.com.gof.list.Iterator<Employee> i) {
        for (i.first(); !i.isDone(); i.next()) {
            i.currentItem().print();
        }
    }
}
