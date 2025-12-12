// Базовый класс
abstract class Animal {
    private String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    // Полиморфный метод
    public abstract void makeSound();
    
    // Еще один полиморфный метод
    public void move() {
        System.out.println(name + " двигается");
    }
}

// Конкретные реализации
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит: Гав-гав!");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " бежит на четырех лапах");
    }
}

class Bird extends Animal {
    public Bird(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит: Чик-чирик!");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " летит");
    }
}

class Fish extends Animal {
    public Fish(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " (рыбы не издают звуков)");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " плывет");
    }
}

// Главный класс для демонстрации
public class PolymorphismExample {
    public static void main(String[] args) {
        // Полиморфная коллекция - храним разные типы под одним общим типом Animal
        Animal[] animals = {
            new Dog("Бобик"),
            new Bird("Кеша"),
            new Fish("Немо"),
            new Dog("Шарик")
        };
        
        System.out.println("=== Демонстрация полиморфизма ===\n");
        
        // Обрабатываем всех животных единообразно
        for (Animal animal : animals) {
            animal.makeSound();  // Вызовется правильная реализация для каждого типа
            animal.move();       // Тоже полиморфный вызов
            System.out.println();
        }
        
        // Пример замены реализации
        System.out.println("=== Замена реализации во время выполнения ===");
        Animal pet = new Dog("Рекс");
        pet.makeSound(); // Собака
        
        pet = new Bird("Гоша");
        pet.makeSound(); // Птица - тот же код, другое поведение
    }
}