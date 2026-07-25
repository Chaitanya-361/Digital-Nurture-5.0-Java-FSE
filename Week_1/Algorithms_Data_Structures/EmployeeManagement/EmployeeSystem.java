package EmployeeManagement;

public class EmployeeSystem {
    private Employee[] employees;
    private int size;

    public EmployeeSystem(int capacity) {
        employees = new Employee[capacity];
        size = 0;
    }
    public void addEmployee(Employee e) {
        if (size < employees.length) employees[size++] = e;
    }
    public Employee searchEmployee(String id) {
        for (int i=0; i<size; i++) {
            if (employees[i].getEmployeeId().equals(id)) return employees[i];
        }
        return null;
    }
    public void traverse() {
        for (int i=0; i<size; i++) System.out.println(employees[i]);
    }
    public void deleteEmployee(String id) {
        for (int i=0; i<size; i++) {
            if (employees[i].getEmployeeId().equals(id)) {
                employees[i] = employees[size-1]; // swap with last
                employees[size-1] = null;
                size--;
                break;
            }
        }
    }
    
    public static void main(String[] args) {
        EmployeeSystem system = new EmployeeSystem(10);
        system.addEmployee(new Employee("E01", "Alice", "Manager", 70000));
        system.addEmployee(new Employee("E02", "Bob", "Developer", 60000));
        
        system.traverse();
        System.out.println("Search E02: " + system.searchEmployee("E02"));
        
        system.deleteEmployee("E01");
        System.out.println("After deletion:");
        system.traverse();
    }
}
