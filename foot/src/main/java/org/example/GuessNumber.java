package org.example;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int secret = new Random().nextInt(100) + 1;
        int attempts = 0;
        boolean guessed = false;
        
        System.out.println("Отгадайте от 1 до 10");
        
        while (attempts < 10 && !guessed) {
            System.out.print("Введите число: ");
            int guess = in.nextInt();
            attempts++;
            
            if (guess < 1 || guess > 100) {
                System.out.println("Число от 1 до 100");
                attempts--;

            } else if (guess < secret) {
                System.out.println("Число больше");

            } else if (guess > secret) {
                System.out.println("Число меньше");

            } else {
                System.out.println("Так и есть");

                System.out.println("Вы угадали за " + attempts + " попыток");
                guessed = true;
            }
        }
        if (!guessed) {
            System.out.println("В следующий раз повезет. Я загадл чило  " + secret);
        }
    }
}
