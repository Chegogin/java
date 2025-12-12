import java.io.*;
import java.util.*;

public class FileProcessor {
    
    // Основной метод обработки файла
    public static void processFile(String inputPath, String outputPath, boolean removeDuplicates) throws IOException {
        if (removeDuplicates) {
            processWithDuplicatesRemoval(inputPath, outputPath);
        } else {
            restoreFromCompressed(inputPath, outputPath);
        }
    }
    
    private static void processWithDuplicatesRemoval(String inputPath, String outputPath) throws IOException {
        List<String> lines = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        int duplicateCount = 0;
        
        // Чтение файла
        try (BufferedReader br = new BufferedReader(new FileReader(inputPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!seen.add(line)) {
                    duplicateCount++;
                } else {
                    lines.add(line);
                }
            }
        }
        
        // Запись результата
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputPath))) {
            // Заголовок с информацией
            pw.println("Обработанный файл");
            pw.println("Исходный файл: " + inputPath);
            pw.println("Дата обработки: " + new Date());
            pw.println("Удалено дублирующихся строк: " + duplicateCount);
            pw.println("Сохранилось уникальных строк: " + lines.size());
            pw.println("=".repeat(50));
            
            // Данные
            for (String line : lines) {
                pw.println(line);
            }
            
            // Статистика в конце
            pw.println("\n" + "=".repeat(50));
            pw.println("СТАТИСТИКА:");
            pw.println("Всего строк в исходном файле: " + (lines.size() + duplicateCount));
            pw.println("Процент сжатия: " + 
                      String.format("%.2f", (100.0 * duplicateCount / (lines.size() + duplicateCount))) + "%");
        }
        
        System.out.println("Файл обработан:");
        System.out.println("  Удалено дубликатов: " + duplicateCount);
        System.out.println("  Сохранено строк: " + lines.size());
    }
    
    private static void restoreFromCompressed(String inputPath, String outputPath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(inputPath));
             PrintWriter pw = new PrintWriter(new FileWriter(outputPath))) {
            
            String line;
            boolean inDataSection = false;
            
            while ((line = br.readLine()) != null)) {
                if (line.startsWith("=".repeat(50))) {
                    if (!inDataSection) {
                        inDataSection = true;
                    } else {
                        break; // Достигли конца данных
                    }
                } else if (inDataSection && !line.isEmpty()) {
                    pw.println(line);
                }
            }
        }
        
        System.out.println("Файл восстановлен: " + outputPath);
    }
    
    // Генерация тестового файла
    public static void generateTestFile(String filename, int linesCount) throws IOException {
        String[] sampleLines = {
            "Первая строка",
            "Вторая строка с текстом",
            "Третья строка, которая повторяется",
            "Уникальная строка",
            "Еще одна строка",
            "Последняя строка в наборе"
        };
        
        Random random = new Random();
        
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (int i = 0; i < linesCount; i++) {
                String line = sampleLines[random.nextInt(sampleLines.length)];
                // Добавляем случайные дубликаты
                if (random.nextDouble() > 0.7) {
                    pw.println(line);
                    if (random.nextDouble() > 0.5) {
                        pw.println(line); // Дубликат следующей строкой
                    }
                } else {
                    pw.println(line + " #" + i); // Уникальная строка
                }
            }
        }
        
        System.out.println("Тестовый файл создан: " + filename + " (" + linesCount + " строк)");
    }
    
    public static void main(String[] args) {
        try {
            // Создаем тестовый файл
            String testFile = "test_input.txt";
            generateTestFile(testFile, 20);
            
            // Обрабатываем файл (удаляем дубликаты)
            String outputFile = "test_output.txt";
            processFile(testFile, outputFile, true);
            
            // Восстанавливаем файл
            String restoredFile = "test_restored.txt";
            processFile(outputFile, restoredFile, false);
            
            // Выводим информацию о файлах
            System.out.println("\nСозданные файлы:");
            System.out.println("1. " + testFile + " - исходный тестовый файл");
            System.out.println("2. " + outputFile + " - файл без дубликатов");
            System.out.println("3. " + restoredFile + " - восстановленный файл");
            
        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}