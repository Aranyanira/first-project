package mock_training.live_coding.learning;

import java.util.Arrays;

public class BlockThirdWorkingWithStrings {
    public static void main(String[] args) {
        /*
        String example = "Итак11112*, пробуеМ!NoWW89A";
        //System.out.println(Arrays.toString(countLetterCases(example)));
        //System.out.println(removeDigits(example));
        String nullString = null;
        //System.out.println(reverseStringManually(example));
        //System.out.println(reverseStringManually(nullString));
        //System.out.println(Arrays.toString(countVowelsAndConsonants(example)));
        String ex = "-1-23-02-HKD**!2";
        String compString = "aabbbc";
        String empty = "";
        String corner = "iiaaiiiiiiiiiiiiyyyyyyyy";
        //System.out.println(sumDigitsInString(ex));
        //System.out.println(sumNumbersInString(ex));
        /*
        System.out.println(compressString(compString));
        System.out.println(compressStringAgain(compString));
        System.out.println(findLongestSequence(compString));
        System.out.println(findLongestSequence(corner));

         */
        /*
        String[] arr = {"Java", "is", "cool"};
        System.out.println(keepOnlyLetters(example));
        System.out.println(joinWords(arr));
        */
        System.out.println(endsWith("Кудри", "дри"));
        System.out.println(endsWith("Кудри", "дери"));
    }

    /*Напиши метод, который подсчитывает отдельно количество букв верхнего и нижнего регистра в строке.
    Метод должен возвращать массив из двух элементов:
- Первый элемент — количество букв верхнего регистра.
- Второй элемент — количество букв нижнего регистра.
Цифры, пробелы и знаки препинания игнорируем. При null выбрасываем IllegalArgumentException.
     */
    public static int[] countLetterCases(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int lowerCaseCount = 0;
        int upperCaseCount = 0;
        for (char c : str.toCharArray()) {
            if (Character.isLowerCase(c)) {
                lowerCaseCount++;
            } else if (Character.isUpperCase(c)) {
                upperCaseCount++;
            }
        }
        return new int[] {lowerCaseCount, upperCaseCount};
    }

    public static int[] countLetterCasesWithCharAt(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int lowerCaseCount = 0;
        int upperCaseCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isLowerCase(c)) {
                lowerCaseCount++;
            } else if (Character.isUpperCase(c)) {
                upperCaseCount++;
            }
        }
        return new int[] {lowerCaseCount, upperCaseCount};
    }

    /*
    Напиши метод, который удаляет из строки все цифры, сохраняя остальные символы в исходном порядке.
    СОздаем стрингбилдер
    пока ничего не удаляем
    Берем исходную строку и превращаем в последовательность символов
    Если это буква, добавляем в сб
     */
    public static String removeDigits(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must npt be null");
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    /*
    Метод, который разворачивает строку вручную
    Если строка нулл, то исключение
    Создаем пустой стрингБилдер
    Берем изначальную строку и разбиваем ее на паследовательность символов
    Циклом в обратном порядке, где начинаем с конца строки, пока индекс >=0 и по убыванию
    Каждый элемент добавляем в стрингБилдер
    Возвращаем с туСтринг()
     */
    public static String reverseStringManually(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            sb.append(c);
        }
        return sb.toString();
    }
    /*
    Напиши метод, который отдельно подсчитывает количество гласных и согласных букв в строке.
    Если строка нулл - исключение
    Проверяем, точно ли это буква.
    Все-таки я бы сделала к нижнему регистру
    Английский алфавит
     */
    public static int[] countVowelsAndConsonants(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int vowelCounter = 0;
        int consonantCounter = 0;
        String vowels = "aeiou";
        for (char c : str.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                if (vowels.indexOf(c) >= 0) {
                    vowelCounter++;
                } else {
                    consonantCounter++;
                }
            }
        }
        return new int[] {vowelCounter, consonantCounter};
    }
    /*
        public static int[] countVowelsAndConsonants(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int vowelCounter = 0;
        int consonantCounter = 0;
        String vowels = "aeiou";
        for (char c : str.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                if (vowels.indexOf(c) >= 0) {
                    vowelCounter++;
                } else {
                    consonantCounter++;
                }
            }
        }
        return new int[] {vowelCounter, consonantCounter};
    }
     */

    /*
    метод, который меняет регистр на противоположный
    исключение: если строка нулл
    корнер кейсы: есть символы, пробелы, цифры, пустая строка
    Создать стрингбилдер
    при помощи цикла пройтись поэлементно по оригинальной строке
    Если это буква, у которой верхний регистр, то делаем нижний
    Если это буква, у которой нижний регистр, то делаем верхний
    Остальные символы пропускаем, как есть
     */
    public static String invertCase(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isLowerCase(c)) {
                sb.append(Character.toUpperCase(c));
            } else if (Character.isUpperCase(c)) {
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /*
    Сумма цифр в строке
    найти все цифры в строке и сложить их числовые значения
    При нулл исключение
    корнер кейсы: пустая строка, отрицательные числа, символы, буквы, пробелы
    Берем строку и преобразуем в послед-ть символов
    Символ - является ли цифрой
    если да: прибавляем в нашу еременную-аккумулятор
    если нет: игнорируем
     */
    public static int sumDigitsInString(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int sum = 0;
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)) {
                sum += Character.getNumericValue(c);
            }
        }
        return sum;
    }
    /*
    Пока решаем без split и прочего
    Собираем именно числа из последовательности цифр
    Каждый другой символ - разделитель
    Перемемменая суммы
    Переменная текущего числа
    Циклом смотрим на символ: если он цифра, то добавляем в currentNumber
    Если он не цифра, то суммируем полученный результат к сумме и обнуляем текущую переменную
    Как добавить и последнее число?
     */

    public static int sumNumbersInString(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int sum = 0;
        int currentNumber = 0;
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)) {
                currentNumber = currentNumber * 10 + Character.getNumericValue(c);
            } else {
                sum += currentNumber;
                currentNumber = 0;
            }
        }
        return sum + currentNumber;
    }
    /*
    Необходимо преобразовать строку так,
    чтобы каждая последовательность одинаковых символов заменялась самим символом и количеством его повторений.
    aabbbc -> 2a3b1c
    Переменная-накопитель для одинаковых символов.
    Циклом: сравниваем текущий символ с предыдущим: если такой же, то +1 к текущеу накопителю
    Если уже другая, обнуляем накопитель и считаем заново
    Собираем строку: пишем накопитель + сам символ
    Игнорируем знаки
     */
    public static String compressString(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        StringBuilder sb = new StringBuilder();
        int currentSymbolCount = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                currentSymbolCount++;
            } else {
                sb.append(currentSymbolCount);
                sb.append(str.charAt(i - 1));
                currentSymbolCount = 1;
            }
        }
        sb.append(currentSymbolCount);
        sb.append(str.charAt(str.length() - 1));
        return sb.toString();
    }

    /*
    сумма целых чисел в строке
    Необходимо найти все числа в строке и вычислить их сумму. П
    оследовательные цифры образуют одно число, остальные символы являются разделителями.
    public static int sumNumbersInString(String str)
    Переменная-накопитель текущего числа
    Переменная-сумма
    Идем циклом по символам - когда видим, что цифра, то записываем в накопитель
    Когда сталкиваемся с другим символом, перестаем накапливать, складываем число в сумму и обнуляем накопитель
    Для последнего сложения уже после цикла еще раз складываем накопитель в сумму на случай, если
    в строке после числа не шло ничего
     */
    public static int sumNumbersInStringAgain(String str){
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int currentNumber = 0;
        int sum = 0;
        for (char a : str.toCharArray()) {
            if (Character.isDigit(a)) {
                currentNumber = currentNumber * 10 + Character.getNumericValue(a);
            } else {
                sum += currentNumber;
                currentNumber = 0;
            }
        }
        return sum += currentNumber;
    }

    /*
    Сжатие строки
    public static String compressString(String str)
    Необходимо заменить каждую последовательность одинаковых символов самим символом и количеством его повторений.
    aaabbcccc -> a3b2c4
    Будет переменная-накопитель
    Будет стрингбилдер, чтобы собирать новую строку
    Цикл: сравниваем с предыдущим значением, ну и начинаем с накопитель = 1, чтобы учесть первый символ
    Если символ совпадает с предыдущим, то обрабатываем предыдущие
    накопитель++
    Если не совпадает с предыдущим, то обрабатываем предыдущие
    делаем запись в стрингбилдер символ + накопитель
    затем обнуляем накопитель
    И в конце после цикла еще раз собираем такую строку, чтобы не забыть последнюю итерацию
     */
    public static String compressStringAgain(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        if (str.isEmpty()) {
            return "";
        }
        int symbolCounter = 1;
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                symbolCounter++;
            } else {
                sb.append(str.charAt(i - 1));
                sb.append(symbolCounter);
                symbolCounter = 1;
            }
        }
        sb.append(str.charAt(str.length() - 1));
        sb.append(symbolCounter);
        return sb.toString();
    }
    /*
    Найти длину самой длинной последовательности одинаковых символов, идущей подряд
    public static int findLongestSequence(String str)
    Итак, мы снова собираем строки, но теперь не записываем результат, а находим максимум
    Переменная максимум
    Переменная-накопитель, тоже начинаем с 1
    Если текущий совпадает с предыдущим, накопитель++
    Если не совпадает, обрабатываем:
    Сравниваем накопитель с максимумом: если первый больше, то теперь максимум он
    Обнуляем накопитель до 1
     */
    public static int findLongestSequence(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int max = 0;
        int symbolCounter = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                symbolCounter++;
            } else {
                if (symbolCounter > max) {
                    max = symbolCounter;
                }
                symbolCounter = 1;
            }
        }
        if (symbolCounter > max) {
            max = symbolCounter;
        }
        return max;
    }

    /*
    Удалить из строки все, кроме английских букв, сохраняя изначальный регистр
     */
    public static String keepOnlyLetters(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        return str.replaceAll("(?i)[^a-z]", "");
    }

    /*
    Метод, который заменяет последовательность пробельных символов одним обычным пробелом
     */
    public static String normalizeSpaces(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        return str.replaceAll("\\s+", " ");
    }

    /*
    Добавлять разделитель перед каждым словом, кроме первого, а не в конце
     */
    public static String joinWords(String[] words) {
        if (words == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if(i > 0) {
               sb.append(" ");
            }
            sb.append(words[i]);
        }
        return sb.toString();
    }
    /*
    Проверка, заканчивается ли строка последовательностью символов
    Если префикс длиннее слова, возвращаем фолс, это бессмысленно
    Далее цикл в обратную сторону
    Начинаем с конца по длине префикса
    Если
     */
    public static boolean endsWith(String word, String suffix) {
        if (suffix.length() > word.length()) return false;
        for (int i = suffix.length() - 1; i >= 0; i--) {
            if (word.charAt(i + (word.length() - suffix.length())) != suffix.charAt(i)) return false;
        }
        return true;
    }
}

