import java.util.Random;
import java.util.Scanner;

public class Main {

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
                }
            }
            print(colors);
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
                        }
                    }
                    print(rotatedColors);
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
                        }
                    }
                    print(rotatedColors);
                    System.out.println("--------------------------------------");
                    break;
                case 270:
                    System.out.println("--------------------------------------");
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            //rotatedColors[SIZE - 1 - j][i] = colors[i][j];
                            rotatedColors[j][SIZE - 1 - i] = colors[i][j];
                        }
                    }
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                        }
                    }
                    print(rotatedColors);
                    System.out.println("--------------------------------------");
                    break;
            }
        }
    }
    public static void print (int [] [] matrix){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }

}
