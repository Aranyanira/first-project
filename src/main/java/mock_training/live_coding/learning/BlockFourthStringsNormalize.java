package mock_training.live_coding.learning;

import java.util.Arrays;

public class BlockFourthStringsNormalize {
    public static void main(String[] args) {
        String s = "   Java loves Everyone   who uses    brain   ";
        System.out.println(findLongestWord(s));
    }

    /*
    найти самое длинное слово в строке
    пример: "   Java loves Everyone   who uses    brain   "
    Проверим сначала, что строка не пустая и не содержит пробелов, а также не нулл
    Очистим строку от внешних пробелов, внутренних пробелов
    Разделим на массив слов
    Как-то проверим длину
    Либо циклом, либо сортировкой
    Цикл по каждому слову
     */
    public static String findLongestWord(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("String must not be null or empty");
        }
        String[] strings = str.trim().split("\\s+");
        String max = "";
        for (String s : strings) {
            if (s.length() > max.length()) {
                max = s;
            }
        }
        return max;
    }
}
