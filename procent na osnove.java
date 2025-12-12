import java.util.Scanner;

public class CompoundInterestCalculator {
    
    /**
     * Расчет будущей суммы по сложному проценту
     * @param principal начальная сумма (число)
     * @param rate процентная ставка (% за период)
     * @param periods количество периодов
     * @return будущая сумма
     */
    public static double calculateCompoundInterest(double principal, double rate, int periods) {
        if (periods < 0) {
            throw new IllegalArgumentException("Количество периодов не может быть отрицательным");
        }
        return principal * Math.pow(1 + rate / 100, periods);
    }
    
    /**
     * Обратный расчет: нахождение процентной ставки
     * @param initialSum начальная сумма
     * @param finalSum конечная сумма
     * @param periods количество периодов
     * @return необходимая процентная ставка (% за период)
     */
    public static double calculateRequiredRate(double initialSum, double finalSum, int periods) {
        if (periods <= 0) {
            throw new IllegalArgumentException("Количество периодов должно быть положительным");
        }
        if (initialSum <= 0) {
            throw new IllegalArgumentException("Начальная сумма должна быть положительной");
        }
        if (finalSum <= 0) {
            throw new IllegalArgumentException("Конечная сумма должна быть положительной");
        }
        
        // Формула: rate = ((finalSum / initialSum)^(1/periods) - 1) * 100
        double growthFactor = finalSum / initialSum;
        double rateMultiplier = Math.pow(growthFactor, 1.0 / periods);
        return (rateMultiplier - 1) * 100;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Калькулятор сложного процента");
        System.out.println("==============================");
        System.out.println("Выберите операцию:");
        System.out.println("1 - Расчет будущей суммы");
        System.out.println("2 - Расчет необходимой процентной ставки");
        
        int choice = 0;
        while (choice != 1 && choice != 2) {
            System.out.print("Ваш выбор (1 или 2): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice != 1 && choice != 2) {
                    System.out.println("Пожалуйста, введите 1 или 2");
                }
            } else {
                System.out.println("Пожалуйста, введите целое число 1 или 2");
                scanner.next(); // очистка некорректного ввода
            }
        }
        
        try {
            if (choice == 1) {
                // Прямой расчет сложного процента
                System.out.print("Введите начальную сумму: ");
                double principal = scanner.nextDouble();
                
                System.out.print("Введите процентную ставку за период (%): ");
                double rate = scanner.nextDouble();
                
                System.out.print("Введите количество периодов: ");
                int periods = scanner.nextInt();
                
                double futureValue = calculateCompoundInterest(principal, rate, periods);
                System.out.printf("\nРезультат расчета:%n");
                System.out.printf("Начальная сумма: %.2f%n", principal);
                System.out.printf("Процентная ставка: %.2f%% за период%n", rate);
                System.out.printf("Количество периодов: %d%n", periods);
                System.out.printf("Будущая сумма: %.2f%n", futureValue);
                System.out.printf("Общий рост: %.2f%%%n", ((futureValue - principal) / principal) * 100);
                
            } else {
                // Обратный расчет процентной ставки
                System.out.print("Введите начальную сумму: ");
                double initialSum = scanner.nextDouble();
                
                System.out.print("Введите конечную сумму: ");
                double finalSum = scanner.nextDouble();
                
                System.out.print("Введите количество периодов: ");
                int periods = scanner.nextInt();
                
                double requiredRate = calculateRequiredRate(initialSum, finalSum, periods);
                System.out.printf("\nРезультат расчета:%n");
                System.out.printf("Начальная сумма: %.2f%n", initialSum);
                System.out.printf("Конечная сумма: %.2f%n", finalSum);
                System.out.printf("Количество периодов: %d%n", periods);
                System.out.printf("Необходимая ставка: %.4f%% за период%n", requiredRate);
                
                // Проверка расчета
                double checkValue = calculateCompoundInterest(initialSum, requiredRate, periods);
                System.out.printf("Проверка: начальная сумма %.2f за %d периодов при ставке %.4f%% = %.2f%n", 
                        initialSum, periods, requiredRate, checkValue);
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Произошла ошибка при вводе данных. Пожалуйста, проверьте корректность введенных значений.");
        } finally {
            scanner.close();
        }
    }
}