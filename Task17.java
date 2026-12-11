import java.io.IOException;

/**
 * Задание 17. Максимум последовательности (заканчивается нулём).
 * Без глобальных переменных и параметров; функция возвращает единственное значение - максимум.
 */
public class Task17 {

    static int readInt() throws IOException {
        int c = System.in.read();
        while (c != -1 && Character.isWhitespace(c)) c = System.in.read();
        int r = 0;
        while (c >= '0' && c <= '9') {
            r = r * 10 + (c - '0');
            c = System.in.read();
        }
        return r;
    }

    static int max() throws IOException {
        int x = readInt();
        if (x == 0) return 0;                // базовый случай: конец последовательности
        return Math.max(x, max());           // шаг: max(текущий, максимум остальных)
    }

    public static void main(String[] args) throws IOException {
        System.out.println(max());
    }
}
