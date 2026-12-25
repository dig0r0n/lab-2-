package org.example;
import java.util.Scanner;
import java.util.Arrays;


public class ArrayTask {
    static void main(String[] args) {
        int[] numbers = {10, 25, 7, 42, 15};
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Массив: " + Arrays.toString(numbers));
            System.out.print("1 - Добавить, 2 - Удалить, 0 - Выйти:  ");
            int action = sc.nextInt();

            if (action == 0) {
                System.out.println("Досвидания");
                break;
            }
            if (action != 1 && action != 2) {
                System.out.println("Вы должны выбрать 1, 2, 0");
            }

            if (action == 1) {
                System.out.print("Числа: ");
                int value = sc.nextInt();

                int[] newNum = new int[numbers.length + 1];

                for (int i = 0; i < numbers.length; i++) {
                    newNum[i] = numbers[i];
                }
                newNum[numbers.length] = value;
                numbers = newNum;
            } else {
                System.out.print("Индекс: ");
                int index = sc.nextInt();

                if (index < 0 || index >= numbers.length) {
                    System.out.println("Индекс не найден");
                    continue;
                }
                int[] newNum = new int[numbers.length - 1];

                for (int i = 0; i < index; i++) {
                    newNum[i] = numbers[i];
                }
                for (int i = index + 1; i < numbers.length; i++) {
                    newNum[i - 1] = numbers[i];
                }
                numbers = newNum;
            }
            System.out.println("pup: " + Arrays.toString(numbers));
        }
    }
}

