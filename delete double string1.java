import java.io.*;
import java.util.*;

public class FileDeduplicator {
    
    public static void deduplicateFile(String inputFile, String outputFile) throws IOException {
        Set<String> uniqueLines = new LinkedHashSet<>();
        Set<String> duplicates = new HashSet<>();
        int duplicateCount = 0;
        
        // Чтение файла и сбор уникальных строк
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!uniqueLines.add(line)) {
                    duplicates.add(line);
                    duplicateCount++;
                }
            }
        }
        
        // Запись в файл с указанием количества удаленных строк
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            // Сначала записываем информацию о количестве удаленных строк
            writer.println("Количество удаленных дублирующихся строк: " + duplicateCount);
            writer.println("=============================================");
            
            // Затем записываем уникальные строки
            for (String uniqueLine : uniqueLines) {
                writer.println(uniqueLine);
            }
        }
        
        System.out.println("Дубликаты удалены. Удалено строк: " + duplicateCount);
        System.out.println("Уникальных строк: " + uniqueLines.size());
    }
    
    // Дополнительный метод: удаление дубликатов с сохранением порядка и подсчетом каждого дубликата
    public static void deduplicateWithDetails(String inputFile, String outputFile) throws IOException {
        List<String> allLines = new ArrayList<>();
        Map<String, Integer> lineCount = new HashMap<>();
        
        // Чтение всех строк
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                allLines.add(line);
                lineCount.put(line, lineCount.getOrDefault(line, 0) + 1);
            }
        }
        
        // Подсчет дубликатов
        int totalDuplicates = 0;
        Map<String, Integer> duplicateDetails = new HashMap<>();
        for (Map.Entry<String, Integer> entry : lineCount.entrySet()) {
            if (entry.getValue() > 1) {
                duplicateDetails.put(entry.getKey(), entry.getValue() - 1);
                totalDuplicates += entry.getValue() - 1;
            }
        }
        
        // Запись в файл
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            writer.println("АНАЛИЗ ДУБЛИКАТОВ");
            writer.println("=================");
            writer.println("Всего строк в исходном файле: " + allLines.size());
            writer.println("Удалено дублирующихся строк: " + totalDuplicates);
            writer.println("Осталось уникальных строк: " + lineCount.size());
            writer.println("\nДетализация по дубликатам:");
            writer.println("--------------------------");
            
            for (Map.Entry<String, Integer> entry : duplicateDetails.entrySet()) {
                writer.println("Строка: \"" + entry.getKey() + 
                             "\" - удалено копий: " + entry.getValue());
            }
            
            writer.println("\nУНИКАЛЬНЫЕ СТРОКИ:");
            writer.println("=================");
            
            // Записываем уникальные строки в порядке первого появления
            Set<String> written = new HashSet<>();
            for (String line : allLines) {
                if (written.add(line)) {
                    writer.println(line);
                }
            }
        }
        
        System.out.println("Обработка завершена. Результат записан в: " + outputFile);
    }
    
    public static void main(String[] args) {
        try {
            // Пример использования
            String inputFile = "input.txt";
            String outputFile = "output_deduplicated.txt";
            
            // Простой вариант
            deduplicateFile(inputFile, outputFile);
            
            // Расширенный вариант с детализацией
            String detailedOutputFile = "output_detailed.txt";
            deduplicateWithDetails(inputFile, detailedOutputFile);
            
        } catch (IOException e) {
            System.err.println("Ошибка при обработке файлов: " + e.getMessage());
            e.printStackTrace();
        }
    }
}