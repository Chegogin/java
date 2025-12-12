class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " ест.");
    }

    public void sleep() {
        System.out.println(name + " спит.");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    public void bark() {
        System.out.println("Гав! Гав!");
    }

    @Override
    public void eat() {
        super.eat();
        System.out.println("Собака ест кость.");
    }
}

// Без public - можно сохранить в любом файле
class InheritanceExample {
    public static void main(String[] args) {
        Dog dog = new Dog("Бобик");
        
        dog.eat();
        dog.sleep();
        dog.bark();
    }
}