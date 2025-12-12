import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.print("Введите выражение (или 'выход' для завершения): ");
            String input = scanner.nextLine();
            
            if (input.equalsIgnoreCase("выход")) {
                break;
            }
            
            try {
                double result = evaluateExpression(input);
                System.out.printf("Результат: %.4f%n", result);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("Математическая ошибка: " + e.getMessage());
            }
        }
        
        System.out.println("Калькулятор завершил работу.");
        scanner.close();
    }
    
    private static double evaluateExpression(String expression) {
        // Очищаем строку от лишних пробелов
        expression = expression.trim();
        
        // Ищем оператор
        String[] operators = {"+", "-", "*", "/"};
        String operator = null;
        int operatorIndex = -1;
        
        for (String op : operators) {
            int index = expression.indexOf(" " + op + " ");
            if (index != -1) {
                operator = op;
                operatorIndex = index + 1; // +1 чтобы попасть на оператор
                break;
            }
        }
        
        if (operator == null) {
            throw new IllegalArgumentException("Оператор не найден. Используйте +, -, *, / с пробелами");
        }
        
        // Извлекаем числа
        String num1Str = expression.substring(0, operatorIndex - 1).trim();
        String num2Str = expression.substring(operatorIndex + 1).trim();
        
        // Парсим числа
        double num1, num2;
        try {
            num1 = Double.parseDouble(num1Str);
            num2 = Double.parseDouble(num2Str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неверный формат чисел");
        }
        
        // Выполняем вычисление
        switch (operator) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                if (Math.abs(num2) < 1e-12) { // Проверка деления на ноль
                    throw new ArithmeticException("Деление на ноль");
                }
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Неизвестный оператор: " + operator);
        }
    }
}