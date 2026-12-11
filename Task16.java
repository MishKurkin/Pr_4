import java.io.IOException;

/**
 * Задание 16. Количество элементов, равных максимуму.
 * Последовательность натуральных чисел заканчивается нулём.
 * Без глобальных переменных и без параметров: данные читаются с клавиатуры внутри функции.
 * Функция возвращает пару {максимум, сколько раз он встретился}.
 */
public class Task16 {

    /** Читает одно целое число прямо из System.in (без буферизации, состояния не хранит). */
    static int readInt() throws IOException {
        int c = System.in.read();
        while (c != -1 && Character.isWhitespace(c)) c = System.in.read();
        int r = 0;
        while (c >= '0' && c <= '9') {
            r = r * 10 + (c - '0');
            c = System.in.read();
        }
        return r;                      // конец ввода трактуем как 0
    }

    /** @return int[]{максимум, количество элементов, равных максимуму} */
    static int[] maxAndCount() throws IOException {
        int x = readInt();
        if (x == 0) return new int[]{0, 0};          // базовый случай: конец последовательности
        int[] r = maxAndCount();                     // шаг: обработать "хвост"
        if (x > r[0]) return new int[]{x, 1};        // x - новый максимум
        if (x == r[0]) r[1]++;                       // x равен максимуму хвоста
        return r;
    }

    public static void main(String[] args) throws IOException {
        System.out.println(maxAndCount()[1]);
    }
}
