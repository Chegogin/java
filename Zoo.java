// Главный класс программы
public class ZooGame {
    public static void main(String[] args) {
        // Создаем животных
        Lion lion = new Lion("Симба", 5);
        Elephant elephant = new Elephant("Дамбо", 10);
        Monkey monkey = new Monkey("Чита", 3);
        Eagle eagle = new Eagle("Орлан", 4);
        Penguin penguin = new Penguin("Пингви", 2);
        Snake snake = new Snake("Каа", 7);
        
        // Демонстрация поведения животных
        Animal[] zooAnimals = {lion, elephant, monkey, eagle, penguin, snake};
        
        System.out.println("=== Добро пожаловать в зоопарк! ===\n");
        
        for (Animal animal : zooAnimals) {
            System.out.println(animal.getName() + " (" + animal.getClass().getSimpleName() + "):");
            animal.makeSound();
            animal.eat();
            
            if (animal instanceof Movable) {
                ((Movable) animal).move();
            }
            
            if (animal instanceof Eagle) {
                ((Eagle) animal).hunt();
            }
            
            System.out.println("Возраст: " + animal.getAge() + " лет");
            System.out.println();
        }
    }
}

// ===== ИНТЕРФЕЙСЫ =====

interface Feedable {
    void feed(String food);
    boolean isHungry();
}

interface Soundable {
    void makeSound();
    String getSoundType();
}

interface Movable {
    void move();
    double getSpeed();
}

// ===== БАЗОВЫЙ АБСТРАКТНЫЙ КЛАСС =====

abstract class Animal {
    private String name;
    private int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public abstract void makeSound();
    public abstract void eat();
    
    public void sleep() {
        System.out.println(name + " спит");
    }
}

// ===== МЛЕКОПИТАЮЩИЕ =====

abstract class Mammal extends Animal {
    private boolean hasFur;
    
    public Mammal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }
    
    public boolean hasFur() {
        return hasFur;
    }
    
    public void giveBirth() {
        System.out.println(getName() + " рожает детенышей");
    }
}

// Конкретные млекопитающие
class Lion extends Mammal implements Movable, Feedable {
    private boolean hungry;
    
    public Lion(String name, int age) {
        super(name, age, true);
        this.hungry = true;
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " рычит: Ррррр!");
    }
    
    @Override
    public void eat() {
        System.out.println(getName() + " ест мясо");
        hungry = false;
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " бежит по саванне");
    }
    
    @Override
    public double getSpeed() {
        return 80.0;
    }
    
    @Override
    public void feed(String food) {
        if (food.equals("мясо")) {
            System.out.println(getName() + " с удовольствием ест " + food);
            hungry = false;
        } else {
            System.out.println(getName() + " не ест " + food);
        }
    }
    
    @Override
    public boolean isHungry() {
        return hungry;
    }
    
    public void hunt() {
        System.out.println(getName() + " охотится на антилопу");
        hungry = false;
    }
}

class Elephant extends Mammal implements Movable, Feedable {
    private double trunkLength;
    
    public Elephant(String name, int age) {
        super(name, age, false);
        this.trunkLength = 2.0;
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " трубит: Туууу!");
    }
    
    @Override
    public void eat() {
        System.out.println(getName() + " ест листья и фрукты");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " медленно идет");
    }
    
    @Override
    public double getSpeed() {
        return 40.0;
    }
    
    @Override
    public void feed(String food) {
        System.out.println(getName() + " ест " + food + " своим хоботом");
    }
    
    @Override
    public boolean isHungry() {
        return true;
    }
    
    public void sprayWater() {
        System.out.println(getName() + " поливается водой из хобота");
    }
}

class Monkey extends Mammal implements Movable {
    public Monkey(String name, int age) {
        super(name, age, true);
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " кричит: У-у-у-а-а-а!");
    }
    
    @Override
    public void eat() {
        System.out.println(getName() + " ест бананы");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " лазает по деревьям");
    }
    
    @Override
    public double getSpeed() {
        return 20.0;
    }
    
    public void climbTree() {
        System.out.println(getName() + " быстро залезает на дерево");
    }
}

// ===== ПТИЦЫ =====

abstract class Bird extends Animal {
    private double wingspan;
    private boolean canFly;
    
    public Bird(String name, int age, double wingspan, boolean canFly) {
        super(name, age);
        this.wingspan = wingspan;
        this.canFly = canFly;
    }
    
    public double getWingspan() {
        return wingspan;
    }
    
    public boolean canFly() {
        return canFly;
    }
    
    public abstract void fly();
}

// Конкретные птицы
class Eagle extends Bird implements Movable, Feedable {
    public Eagle(String name, int age) {
        super(name, age, 2.5, true);
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " кричит: Криии!");
    }
    
    @Override
    public void eat() {
        System.out.println(getName() + " ест рыбу и мелких животных");
    }
    
    @Override
    public void fly() {
        System.out.println(getName() + " парит высоко в небе");
    }
    
    @Override
    public void move() {
        fly();
    }
    
    @Override
    public double getSpeed() {
        return 160.0;
    }
    
    @Override
    public void feed(String food) {
        System.out.println(getName() + " клюет " + food);
    }
    
    @Override
    public boolean isHungry() {
        return true;
    }
    
    public void hunt() {
        System.out.println(getName() + " высматривает добычу с высоты");
    }
}

class Penguin extends Bird implements Movable {
    public Penguin(String name, int age) {
        super(name, age, 0.8, false);
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " издает звук: Гук-гук!");
    }
    
    @Override
    public void eat() {
        System.out.println(getName() + " ест рыбу");
    }
    
    @Override
    public void fly() {
        System.out.println(getName() + " не умеет летать, но хорошо плавает");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " неуклюже ходит или быстро плавает");
    }
    
    @Override
    public double getSpeed() {
        return 8.0;
    }
    
    public void swim() {
        System.out.println(getName() + " быстро плавает под водой");
    }
}

// ===== РЕПТИЛИИ =====

abstract class Reptile extends Animal {
    private boolean isColdBlooded;
    
    public Reptile(String name, int age, boolean isColdBlooded) {
        super(name, age);
        this.isColdBlooded = isColdBlooded;
    }
    
    public boolean isColdBlooded() {
        return isColdBlooded;
    }
    
    public void baskInSun() {
        System.out.println(getName() + " греется на солнце");
    }
}

// Конкретная рептилия
class Snake extends Reptile implements Movable, Feedable {
    private double length;
    
    public Snake(String name, int age) {
        super(name, age, true);
        this.length = 3.0;
    }
    
    @Override
    public void makeSound() {
        System.out.println(getName() + " шипит: Шшшшш!");
    }
    
    @Override
    public void eat() {
        System.out.println(getName() + " заглатывает добычу целиком");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " ползет");
    }
    
    @Override
    public double getSpeed() {
        return 5.0;
    }
    
    @Override
    public void feed(String food) {
        System.out.println(getName() + " медленно ест " + food);
    }
    
    @Override
    public boolean isHungry() {
        return true;
    }
    
    public void shedSkin() {
        System.out.println(getName() + " сбрасывает кожу");
    }
}