import java.io.IOException;

/**
 * Задача 17. Максимум последовательности.
 * Последовательность натуральных чисел завершается нулём.
 * Ограничения: нет глобальных переменных, рекурсивная функция без параметров,
 * сама читает данные и возвращает единственное значение — максимум.
 */
public class Task17 {

    static int readInt() {
        try {
            int c = System.in.read();
            while (c != -1 && (c < '0' || c > '9')) c = System.in.read();
            if (c == -1) return 0;
            int x = 0;
            while (c >= '0' && c <= '9') {
                x = x * 10 + (c - '0');
                c = System.in.read();
            }
            return x;
        } catch (IOException e) {
            return 0;
        }
    }

    static int max() {
        int x = readInt();
        if (x == 0) {               // базовый случай: встретили завершающий ноль
            return 0;               // 0 меньше любого натурального числа
        }
        return Math.max(x, max());  // шаг рекурсии: max(текущий, максимум хвоста)
    }

    public static void main(String[] args) {
        System.out.println(max());
    }
}
