/**
 * Day 09 - Comparable vs Comparator
 */
import java.util.*;

public class ComparatorDemo {

    // Inner class implementing Comparable (natural ordering by salary)
    static class Employee implements Comparable<Employee> {
        String name;
        int    salary;

        Employee(String name, int salary) {
            this.name   = name;
            this.salary = salary;
        }

        @Override
        public int compareTo(Employee other) {
            return Integer.compare(this.salary, other.salary); // ascending salary
        }

        @Override
        public String toString() {
            return name + "(" + salary + ")";
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("Alice", 85000),
            new Employee("Bob",   70000),
            new Employee("Carol", 92000),
            new Employee("Dave",  78000)
        ));

        // Natural ordering via Comparable
        Collections.sort(employees);
        System.out.println("By salary (Comparable): " + employees);

        // Custom ordering via Comparator (lambda)
        employees.sort(Comparator.comparing(e -> e.name));
        System.out.println("By name (Comparator)  : " + employees);

        // Reverse order
        employees.sort(Comparator.comparingInt((Employee e) -> e.salary).reversed());
        System.out.println("Salary desc (reversed): " + employees);
    }
}
