package Sofi1;

import java.io.*;
import java.util.Scanner;

public class FileWriteApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ЗАПИСЬ ИНФОРМАЦИИ В ФАЙЛ ===");
        System.out.print("Введите имя файла для записи: ");
        String fileName = scanner.nextLine();

        System.out.println("Введите текст для записи в файл (для завершения введите 'exit' на новой строке):");

        try (FileWriter writer = new FileWriter(fileName, false)) {
            String line;
            while (true) {
                line = scanner.nextLine();
                if (line.equalsIgnoreCase("exit")) {
                    break;
                }
                writer.write(line + System.lineSeparator());
            }
            writer.flush();
            System.out.println("Данные успешно записаны в файл: " + fileName);

        } catch (IOException ex) {
            System.out.println("Ошибка при записи в файл: " + ex.getMessage());
        }

        scanner.close();
    }
}
