import java.io.IOException;

/**
 * Задача 16. Количество элементов, равных максимуму.
 * Последовательность натуральных чисел завершается нулём.
 * Ограничения: нет глобальных переменных, функция ничего не получает
 * в параметрах — сама читает данные с клавиатуры.
 */
public class Task16 {

    // Читает одно число прямо из System.in (без Scanner и глобальных переменных)
    static int readInt() {
        try {
            int c = System.in.read();
            while (c != -1 && (c < '0' || c > '9')) c = System.in.read();
            if (c == -1) return 0;                    // конец ввода считаем нулём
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

    // Возвращает {максимум, количество максимумов} для непрочитанной части
    static int[] maxCount() {
        int x = readInt();
        if (x == 0) {                       // базовый случай: последовательность закончилась
            return new int[]{0, 0};
        }
        int[] rest = maxCount();            // шаг рекурсии: решаем задачу для "хвоста"
        if (x > rest[0]) return new int[]{x, 1};          // новый максимум
        if (x == rest[0]) return new int[]{rest[0], rest[1] + 1}; // ещё один максимум
        return rest;                                       // x меньше максимума
    }

    public static void main(String[] args) {
        System.out.println(maxCount()[1]);
    }
}
