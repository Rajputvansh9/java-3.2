import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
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
        this.name = name;
        this.marks = marks;
    }
}

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}

public class LambdaStreamDemo {

    public static void main(String[] args) {

        // ----------------- PART A -----------------
        System.out.println("=== Part A: Sorting Employee Objects Using Lambda ===\n");

        List<Employee> employees = Arrays.asList(
                new Employee("Ravi", 30, 50000),
                new Employee("Amit", 25, 60000),
                new Employee("Priya", 28, 55000),
                new Employee("Sneha", 35, 70000)
        );

        System.out.println("-- Sort by Name (Alphabetical) --");
        employees.stream()
                .sorted(Comparator.comparing(e -> e.name))
                .forEach(System.out::println);

        System.out.println("\n-- Sort by Age (Ascending) --");
        employees.stream()
                .sorted(Comparator.comparingInt(e -> e.age))
                .forEach(System.out::println);

        System.out.println("\n-- Sort by Salary (Descending) --");
        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .forEach(System.out::println);

        // ----------------- PART B -----------------
        System.out.println("\n\n=== Part B: Filtering and Sorting Students Using Streams ===\n");

        List<Student> students = Arrays.asList(
                new Student("Rohan", 82.5),
                new Student("Anita", 67.0),
                new Student("Vikram", 90.2),
                new Student("Simran", 78.3)
        );

        System.out.println("Students scoring above 75% (sorted by marks descending):");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble((Student s) -> s.marks).reversed())
                .map(s -> s.name + " (" + s.marks + "%)")
                .forEach(System.out::println);

        // ----------------- PART C -----------------
        System.out.println("\n\n=== Part C: Stream Operations on Product Dataset ===\n");

        List<Product> products = Arrays.asList(
                new Product("Laptop", 80000, "Electronics"),
                new Product("Phone", 60000, "Electronics"),
                new Product("Shirt", 1500, "Clothing"),
                new Product("Jeans", 2500, "Clothing"),
                new Product("TV", 70000, "Electronics"),
                new Product("Shoes", 3000, "Footwear")
        );

        // Group by Category
        System.out.println("-- Products Grouped by Category --");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) ->
                System.out.println(cat + ": " +
                        list.stream().map(p -> p.name).collect(Collectors.joining(", ")))
        );

        // Most Expensive Product in each Category
        System.out.println("\n-- Most Expensive Product per Category --");
        Map<String, Optional<Product>> maxPrice = products.stream()
                .collect(Collectors.groupingBy(p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))));
        maxPrice.forEach((cat, prod) ->
                System.out.println(cat + " -> " + prod.get().name + " (₹" + prod.get().price + ")")
        );

        // Average Price of All Products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: ₹" + avgPrice);
    }
}
