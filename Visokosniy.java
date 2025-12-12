import java.util.Scanner;

public class LeapYearChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Введите год: ");
            String input = scanner.nextLine();
            
            // Проверка на пустой ввод
            if (input.trim().isEmpty()) {
                throw new IllegalArgumentException("Год не может быть пустым");
            }
            
            // Парсинг года
            int year = Integer.parseInt(input.trim());
            
            // Проверка на корректность года (обычно год > 0)
            if (year <= 0) {
                throw new IllegalArgumentException("Год должен быть положительным числом");
            }
            
            // Проверка на високосный год
            boolean isLeap = isLeapYear(year);
            
            // Вывод результата
            System.out.println(year + " год " + (isLeap ? "является високосным" : "не является високосным"));
            
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: Введено некорректное значение. Пожалуйста, введите целое число.");
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Произошла непредвиденная ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
    
    /**
     * Метод для проверки, является ли год високосным
     * @param year год для проверки
     * @return true - если год високосный, false - если нет
     */
    public static boolean isLeapYear(int year) {
        // Год является високосным, если он:
        // 1. Кратен 400
        // ИЛИ
        // 2. Кратен 4, но не кратен 100
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
}