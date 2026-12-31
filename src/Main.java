import java.util.ArrayList;
import java.util.List;


class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    public void bark() {
        System.out.println(name + " says: Woof!");
    }
}


class Engine {
    public void start() {
        System.out.println("Engine started.");
    }
}

class Car {
    private String model;
    private Engine engine;

    public Car(String model) {
        this.model = model;
        this.engine = new Engine();
    }

    public void drive() {
        engine.start();
        System.out.println(model + " is driving.");
    }
}


class Professor {
    private String name;

    public Professor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Department {
    private String name;
    private List<Professor> professors;
    public Department(String name) {
        this.name = name;
        this.professors = new ArrayList<>();
    }

    public void addProfessor(Professor professor) {
        professors.add(professor);
    }

    public void showStaff() {
        System.out.println("Department of " + name + ":");
        for (Professor p : professors) {
            System.out.println(" - " + p.getName());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. Inheritance ---");
        Dog dog = new Dog("Buddy");
        dog.eat();   // Унаследовано от Animal
        dog.bark();  // Свой метод класса Dog

        System.out.println("\n--- 2. Composition ---");
        Car car = new Car("Toyota Corolla");
        car.drive();

        System.out.println("\n--- 3. Aggregation ---");
        Professor prof1 = new Professor("Dr. Smith");
        Professor prof2 = new Professor("Dr. Jones");

        Department csDept = new Department("Computer Science");
        csDept.addProfessor(prof1);
        csDept.addProfessor(prof2);
        csDept.showStaff();

        csDept = null;
        System.out.println("Still exists outside department: " + prof1.getName());
    }
}