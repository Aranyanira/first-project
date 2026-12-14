package mock_training.live_coding.learning.group_3_tasks;

public class FirstFile {
    public static void main(String[] args) {
        String[] arr = {"You", "give", "love", "a", "bad", "name"};
        System.out.println(collectString(arr));
        System.out.println(collectStringWithJoin(arr));
        String ex = "ad28i5";
        System.out.println(countSumNumInString(ex));
    }

    /*
    6. Подсчет гласных
    посчитать количество гласных букв в строке
    корнер кейсы: согласные, символы, пробелы, цифры
    исключение: строка = нулл
     */
    public static int countVowels(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int count = 0;
        String vowels = "aeiou";
        for (char c : str.toLowerCase().toCharArray()) {
            if (vowels.indexOf(c) >= 0) {
                count++;
            }
        }
        return count;
    }

    /*
    24. Конкатенация строк через StringBuilder
    Собрать строку из массива слов, разделяя пробелами.
    Есть массив
    Создаем стрингбилдер
    Циклом пройтись по каждому элементу, добавив его в строку
    При этом после каждого добавляя пробел, кроме последнего
     */
    public static String collectString(String[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
    //24. another way with String.join()
    public static String collectStringWithJoin(String[] arr) {
        return String.join(" ", arr);
    }

    /*
    34. Удаление всех пробелов из строки
    Удалить все пробелы из строки, включая в начале, в середине и в конце.
     */
    public static String removeSpaces(String str) {
        return str.replaceAll("\\s+", "");
    }

    /*
    40. Сумма чисел в строке
    Найти сумму всех чисел, встречающихся в строке.
    Есть строка ad28i5 - сумма чисел = 15 или 33?
    Допустим, 33
    Тогда нужна переменная-накопитель текущего числа
    И переменная суммы
    Циклом идем по каждому символу, и если это цифра, то записываем в накопитель
    Как только сталкиваемся с другим символом - этот накопитель прибавляем к переменной-сумме, а потом обнуляем для следующей итерации
    И, чтобы не забыть последнее число, если оно будет в конце строки, еще раз перед возвратом значения суммировать
     */
    public static int countSumNumInString(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int currentNum = 0;
        int sum = 0;
        for (char i : str.toCharArray()) {
            if (Character.isDigit(i)) {
                currentNum = currentNum * 10 + Character.getNumericValue(i);
            } else {
                sum += currentNum;
                currentNum = 0;
            }
        }
        return sum += currentNum;

    }

    /*
    41. Реализация startsWith без стандартных методов.
    Изначально проверим, что частичное слово не больше основного, иначе заканчиваем с фолс
    Значит, наш метод будет принимать какое-то слово и часть этого слова
    Потом циклом посимвольно будем сравнивать, совпадают ли они
    Если в какой-то момент нет, заканчиваем с фолс
    Если дошли до конца частичного слова, значит, все совпало, в конце возвращаем true
     */
    public static boolean startsWith(String word, String prefix) {
        if (prefix.length() > word.length()) return false;
        for (int i = 0; i < prefix.length(); i++) {
            if (word.charAt(i) != prefix.charAt(i)) return false;
        }
        return true;
    }

    /*
    42. Подсчет гласных
    Подсчитать количество гласных в строке.
    Составим список гласных, которые можем встретить с строке - aeiou
    Заведем переменную счетчик
    Пойдем по строке посимвольно: если видим совпадение, увеличиваем счетчик
     */
    public static int vowelsSum(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        int counter = 0;
        for (char c : str.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                counter++;
            }
        }
        return counter;
    }

    /*
    49. Удалить все пробелы из строки
     */
    public static String removeSpacesTwo(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        return str.replaceAll("\\s+", "");
    }

    /*
    52. Разворот строки
    Вернуть строку в обратном порядке.
    Используем стрингбилдер и встроенный метод реверс()
     */
    public static String reverseString(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        return new StringBuilder(str).reverse().toString();
    }

    /*
    53. Удалить гласные из строки
    Удалить все гласные из строки.
    регулярным выражанием, например
     */
    public static String removeVowelsFromString(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String must not be null");
        }
        return str.replaceAll("(?i)[aeiou]", "");
    }

}
