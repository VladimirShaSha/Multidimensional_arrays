import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class main {

    public static final int SIZE = 8;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] colors = new int[SIZE][SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                // для случайных значений воспользуемся готовым решением из библиотеки java.util.Random
                colors[i][j] = random.nextInt(256);
            }
        }
        while (true) {
            int[][] rotatedColors = new int[SIZE][SIZE];
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    // %4d означает, что мы под каждый номер резервируем 4 знака
                    // (незанятые будут заполнены пробелами)
                    // таким образом, у нас получится ровная таблица
                    System.out.format("%4d", colors[i][j]);
                }
                // Переход на следующую строку
                System.out.println();
            }
            System.out.println("--------------------------------------");
            System.out.println("Введите значение на сколько повернуть таблицу, на 90, 180 или 270 градусов. Для завершения введите end ");
            String input = scanner.nextLine();
        if (input.equals("end")) {
            break;
        }
            int choice = Integer.parseInt(input);
            switch (choice) {
                case 90:
                    System.out.println("--------------------------------------");
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                           // rotatedColors[j][SIZE - 1 - i] = colors[i][j];
                            rotatedColors[SIZE - 1 - j][i] = colors[i][j];
                        }
                    }
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            System.out.format("%4d", rotatedColors[i][j]);
                        }
                        System.out.println();
                    }
                    System.out.println("--------------------------------------");
                    break;
                case 180:
                    System.out.println("--------------------------------------");
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            rotatedColors[SIZE - 1 - i][SIZE - 1 - j] = colors[i][j];
                        }
                    }
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            System.out.format("%4d", rotatedColors[i][j]);
                        }
                        System.out.println();
                    }
                    System.out.println("--------------------------------------");
                    break;
                case 270:
                    System.out.println("--------------------------------------");
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                        //    rotatedColors[SIZE - 1 - j][i] = colors[i][j];
                            rotatedColors[j][SIZE - 1 - i] = colors[i][j];

                        }
                    }
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            System.out.format("%4d", rotatedColors[i][j]);
                        }
                        System.out.println();
                    }
                    System.out.println("--------------------------------------");
                    break;
            }
        }
    }

}
