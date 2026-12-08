package me.erano.com.gof.list;

// İlk n çalışanı yazdırır
public class PrintNEmployees extends ListTraverser<Employee> {

    private final int total;
    private int count;

    public PrintNEmployees(List<Employee> list, int total) {
        super(list);
        this.total = total;
    }

    @Override
    protected boolean processItem(Employee employee) {
        count++;
        employee.print();
        return count < total;
    }
}
