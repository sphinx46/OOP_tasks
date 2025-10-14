package ru.vs.cs.OOP.mordvinovil.task1.filecomparator;

import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.comparator.FileComparator;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.ComparisonResult;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.FileContent;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.reader.FileReader;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.writer.ResultWriter;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        if (args.length == 2) {
            compareFiles(args[0], args[1]);
        } else {
            runInteractiveMode();
        }
    }

    private static void compareFiles(String filePath1, String filePath2) {
        try {
            System.out.println("🔍 Сравнение файлов:");
            System.out.println("📄 Файл 1: " + filePath1);
            System.out.println("📄 Файл 2: " + filePath2);
            System.out.println("⏳ Обработка...\n");

            FileReader fileReader = new FileReader();
            FileContent file1 = fileReader.readFile(new File(filePath1));
            FileContent file2 = fileReader.readFile(new File(filePath2));

            FileComparator comparator = new FileComparator();
            ComparisonResult result = comparator.fileCompare(file1, file2);

            ResultWriter resultWriter = new ResultWriter();
            resultWriter.writeToConsole(result);

            saveResultsToFile(result);

        } catch (Exception e) {
            System.err.println("Неожиданная ошибка: " + e.getMessage());
        }
    }

    private static void runInteractiveMode() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Текстовый компаратор файлов");
        System.out.println("==============================");

        try {
            System.out.print("Введите путь к первому файлу: ");
            String filePath1 = scanner.nextLine().trim();

            System.out.print("Введите путь ко второму файлу: ");
            String filePath2 = scanner.nextLine().trim();

            compareFiles(filePath1, filePath2);

        } finally {
            scanner.close();
        }
    }

    private static void saveResultsToFile(ComparisonResult result) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("\n Сохранить результаты в файл? (y/n): ");
        String choice = scanner.nextLine().trim().toLowerCase();

        if (choice.equals("y") || choice.equals("yes")) {
            System.out.print("Введите имя файла для сохранения (например: result.txt): ");
            String outputFile = scanner.nextLine().trim();

            try {
                ResultWriter resultWriter = new ResultWriter();
                resultWriter.writeToFile(result, outputFile);
                System.out.println(" Результаты сохранены в файл: " + outputFile);
            } catch (IOException e) {
                System.err.println(" Ошибка при сохранении файла: " + e.getMessage());
            }
        }
    }
}
