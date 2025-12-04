package Sofi3;


import java.io.*;
import java.util.Scanner;

class FileReplacer {

    public void replaceFileContent() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ЗАМЕНА СОДЕРЖИМОГО ФАЙЛА ===");
        System.out.print("Введите имя файла для замены содержимого: ");
        String fileName = scanner.nextLine();

        // Сначала покажем текущее содержимое файла (если он существует)
        displayCurrentContent(fileName);

        System.out.println("\n=== ВВОД НОВОГО СОДЕРЖИМОГО ===");
        System.out.println("Введите новый текст для файла (для завершения введите 'exit' на новой строке):");

        if (replaceContentInFile(fileName)) {
            System.out.println("\n✅ Содержимое файла успешно заменено!");

            // Показываем обновленное содержимое
            System.out.println("\n=== ОБНОВЛЕННОЕ СОДЕРЖИМОЕ ФАЙЛА ===");
            displayCurrentContent(fileName);
        } else {
            System.out.println("\n❌ Не удалось заменить содержимое файла.");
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

    private boolean replaceContentInFile(String fileName) {
        Scanner scanner = new Scanner(System.in);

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
            return true;

        } catch (IOException ex) {
            System.out.println("Ошибка при записи в файл: " + ex.getMessage());
            return false;
        }
    }
}