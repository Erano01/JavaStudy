package me.erano.com.gof.list;

public class Employee implements Comparable<Employee> {

    private final String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void print() {
        System.out.println("Employee: " + name);
    }

    @Override
    public int compareTo(Employee other) {
        return name.compareTo(other.name);
    }
}
