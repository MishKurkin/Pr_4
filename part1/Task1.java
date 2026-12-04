import java.util.Scanner;

/**
 * Задача 1. Треугольная последовательность 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, ...
 * (каждое k встречается ровно k раз). Вывести первые n членов.
 */
public class Task1 {

    /**
     * Рекурсивное решение.
     * left  — сколько членов ещё нужно вывести,
     * k     — текущее число,
     * times — сколько раз k уже выведено.
     */
    static void print(int left, int k, int times) {
        if (left == 0) return;                 // базовый случай: всё выведено
        System.out.print(k + " ");
        if (times + 1 == k) {
            print(left - 1, k + 1, 0);         // k выведено k раз -> переходим к k+1
        } else {
            print(left - 1, k, times + 1);     // выводим k ещё раз
        }
    }

    /** Вариант из подсказки: ровно один цикл for. */
    static void printOneLoop(int n) {
        int k = 1, times = 0;
        for (int i = 0; i < n; i++) {
            System.out.print(k + " ");
            if (++times == k) { k++; times = 0; }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print(n, 1, 0);
        System.out.println();
        System.out.print("(один цикл for): ");
        printOneLoop(n);
        System.out.println();
    }
}
