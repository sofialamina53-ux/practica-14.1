package Sofi4;

import java.io.*;
import java.util.Scanner;

class FileAppender {

    public void appendToFile() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ДОБАВЛЕНИЕ ТЕКСТА В КОНЕЦ ФАЙЛА ===");
        System.out.print("Введите имя файла для добавления текста: ");
        String fileName = scanner.nextLine();

        // Показываем текущее содержимое файла
        displayCurrentContent(fileName);

        System.out.println("\n=== ВВОД ТЕКСТА ДЛЯ ДОБАВЛЕНИЯ ===");
        System.out.println("Введите текст для добавления в конец файла (для завершения введите 'exit' на новой строке):");

        if (appendContentToFile(fileName)) {
            System.out.println("\n✅ Текст успешно добавлен в конец файла!");

            // Показываем обновленное содержимое
            System.out.println("\n=== ОБНОВЛЕННОЕ СОДЕРЖИМОЕ ФАЙЛА ===");
            displayCurrentContent(fileName);
        } else {
            System.out.println("\n❌ Не удалось добавить текст в файл.");
        }

        scanner.close();
    }

    private void displayCurrentContent(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Файл не существует. Будет создан новый файл.");
            return;
        }

        System.out.println("Текущее содержимое файла '" + fileName + "':");
        System.out.println("----------------------------------------");
        try (FileReader reader = new FileReader(fileName)) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (IOException ex) {
            System.out.println("Ошибка при чтении файла: " + ex.getMessage());
        }
        System.out.println("\n----------------------------------------");
    }

    private boolean appendContentToFile(String fileName) {
        Scanner scanner = new Scanner(System.in);

        try (FileWriter writer = new FileWriter(fileName, true)) {
            String line;
            while (true) {
                line = scanner.nextLine();
                if (line.equalsIgnoreCase("exit")) {
                    break;
                }
                writer.write(line + System.lineSeparator());
            }
            writer.flush();
            return true;

        } catch (IOException ex) {
            System.out.println("Ошибка при записи в файл: " + ex.getMessage());
            return false;
        }
    }
}