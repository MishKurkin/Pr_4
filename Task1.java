import java.util.Scanner;

/** Задание 1. Треугольная последовательность: 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, ... (один цикл for). */
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        // k - текущее число, c - сколько раз k уже выведено
        for (int i = 0, k = 1, c = 0; i < n; i++) {
            sb.append(k).append(i + 1 < n ? " " : "");
            if (++c == k) {   // число k выведено ровно k раз -> переходим к k+1
                k++;
                c = 0;
            }
        }
        System.out.println(sb);
    }
}
