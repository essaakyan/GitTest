import com.sun.security.jgss.GSSUtil;

import java.util.Random;
import java.util.Scanner;

public class MentorTask {

    public static void main(String[] args) {

        // bestGameCount - число попыток в лучшей игре
        int bestGameCount = 0;

        // начинаем игру
        bestGameCount = startGame(bestGameCount);

        // шаг 3 - печать результата
        System.out.println("Игра закончилась! Кол-во попыток в лучшей игре: " + bestGameCount);
    }

    private static int startGame(Integer bestGameCount) {
        Scanner scan = new Scanner(System.in);
        // Алгоритм:

        // ЧАСТЬ 1 - угадать число
        // шаг 1 - программа загадала число (человек его не знает)
        // шаг 2 - бесконечный цикл do-while - ввод числа, сравнение, совпадение=выход, не совпадение-продолжение
        // шаг 3 - печать результата

        // ЧАСТЬ 2 - отслеживание кол-ва попыток
        // шаг 4 - добавить новое число - счетчик кол-ва попыток

        // ЧАСТЬ 3 - отслеживание кол-ва попыток между играми


        do {
            System.out.println("\nНачинается игра!");
            // number - загаданное число
            int number = new Random().nextInt(10);
            System.out.println("Система загадала число: " + number);


            int gameCount = 0;
            do {
                gameCount++;
                System.out.print("Введите число: ");
                String command = scan.nextLine();
                if ("RESULT".equals(command)) {
                    return bestGameCount;
                }
                int nextNumber = Integer.parseInt(command);
//            System.out.printf("Вы ввели число: %s%n", nextNumber);
                // Сравнение
                if (nextNumber == number) {
                    break;
                } else if (nextNumber > number) {
                    System.out.println("Брат, число меньше");
                } else {
                    System.out.println("Брат, число больше");
                }
            } while (true);

            if (gameCount < bestGameCount) {
                bestGameCount = gameCount;
            }
            if (bestGameCount == 0) {
                bestGameCount = gameCount;
            }

            System.out.println(
                    "Раунд закончился, ты угадал! Искомое число: " + number + ". " +
                            "Кол-во попыток: " + gameCount + ". " +
                            "Кол-во попыток в лучшей игре: " + bestGameCount);

        } while (true);
    }
}
