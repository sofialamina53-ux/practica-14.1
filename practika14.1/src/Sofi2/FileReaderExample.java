package Sofi2;

import java.io.*;
import java.util.Scanner;

class FileReaderExample {

    public void readFileAndDisplay() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ВЫВОД ИНФОРМАЦИИ ИЗ ФАЙЛА НА ЭКРАН ===");
        System.out.print("Введите имя файла для чтения: ");
        String fileName = scanner.nextLine();

        System.out.println("\n=== СОДЕРЖИМОЕ ФАЙЛА ===");

        // Способ 1: Чтение посимвольно (как в теоретической части)
        readFileCharByChar(fileName);

        System.out.println("\n=== ЧТЕНИЕ ЗАВЕРШЕНО ===");

        scanner.close();
    }

    private void readFileCharByChar(String fileName) {
        try (FileReader reader = new FileReader(fileName)) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Ошибка: Файл '" + fileName + "' не найден!");
        } catch (IOException ex) {
            System.out.println("Ошибка при чтении файла: " + ex.getMessage());
        }
    }
}