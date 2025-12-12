// Двигатель - часть автомобиля, не может существовать отдельно
class Engine {
    private String type;
    
    public Engine(String type) {
        this.type = type;
    }
    
    public void start() {
        System.out.println("Двигатель " + type + " запущен");
    }
    
    public String getType() {
        return type;
    }
}

// Автомобиль содержит двигатель как композицию
class Car {
    private String model;
    private Engine engine; // Композиция - двигатель создается с автомобилем
    
    public Car(String model, String engineType) {
        this.model = model;
        this.engine = new Engine(engineType); // Создаем двигатель внутри автомобиля
    }
    
    public void start() {
        System.out.print("Автомобиль " + model + ": ");
        engine.start();
    }
    
    public void carInfo() {
        System.out.println("Модель: " + model + ", Двигатель: " + engine.getType());
    }
    
    // Двигатель не доступен извне - он полностью принадлежит автомобилю
}

// Пример использования композиции
class CompositionExample {
    public static void main(String[] args) {
        Car car = new Car("Toyota Camry", "V6");
        car.carInfo();
        car.start();
        
        // Engine engine = car.engine; // Недоступно - двигатель инкапсулирован
        // При удалении автомобиля двигатель также уничтожается
    }
}