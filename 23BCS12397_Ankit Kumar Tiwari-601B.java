import java.util.*;
import java.util.stream.*;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name; this.age = age; this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " | Age: " + age + " | Salary: " + salary;
    }
}

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name; this.marks = marks;
    }
}

class Product {
    String name, category;
    double price;

    Product(String name, double price, String category) {
        this.name = name; this.price = price; this.category = category;
    }
}

public class LambdaAndStreamExamples {

    public static void main(String[] args) {
        partA();
        partB();
        partC();
    }

    // ---------- PART A ----------
    static void partA() {
        System.out.println("\n=== Part A: Sorting Employees Using Lambda ===");
        List<Employee> employees = Arrays.asList(
            new Employee("Ankit", 25, 55000),
            new Employee("Mehak", 22, 60000),
            new Employee("Abhi", 28, 52000),
            new Employee("Riya", 24, 70000)
        );

        System.out.println("\nSort by Name:");
        employees.stream().sorted((a,b)->a.name.compareTo(b.name))
            .forEach(System.out::println);

        System.out.println("\nSort by Age:");
        employees.stream().sorted(Comparator.comparingInt(e->e.age))
            .forEach(System.out::println);

        System.out.println("\nSort by Salary (Descending):");
        employees.stream().sorted((a,b)->Double.compare(b.salary,a.salary))
            .forEach(System.out::println);
    }

    // ---------- PART B ----------
    static void partB() {
        System.out.println("\n=== Part B: Filtering and Sorting Students Using Streams ===");
        List<Student> students = Arrays.asList(
            new Student("Ankit", 78),
            new Student("Mehak", 90),
            new Student("Abhi", 65),
            new Student("Riya", 82)
        );

        System.out.println("Students scoring above 75%, sorted by marks:");
        students.stream()
            .filter(s -> s.marks > 75)
            .sorted(Comparator.comparingDouble(s -> s.marks))
            .map(s -> s.name + " (" + s.marks + "%)")
            .forEach(System.out::println);
    }

    // ---------- PART C ----------
    static void partC() {
        System.out.println("\n=== Part C: Stream Operations on Product Dataset ===");
        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000, "Electronics"),
            new Product("Headphones", 2000, "Electronics"),
            new Product("Shoes", 3500, "Fashion"),
            new Product("Watch", 5000, "Fashion"),
            new Product("Fridge", 40000, "Appliances"),
            new Product("Microwave", 12000, "Appliances")
        );

        System.out.println("\nGroup by Category:");
        Map<String, List<Product>> byCategory = products.stream()
            .collect(Collectors.groupingBy(p -> p.category));
        byCategory.forEach((k, v) -> System.out.println(k + " → " + v.size() + " products"));

        System.out.println("\nMost Expensive Product in Each Category:");
        products.stream()
            .collect(Collectors.groupingBy(p -> p.category,
                    Collectors.maxBy(Comparator.comparingDouble(p -> p.price))))
            .forEach((k, v) -> System.out.println(k + " → " + v.get().name + " (" + v.get().price + ")"));

        double avgPrice = products.stream()
            .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: " + avgPrice);
    }
}
