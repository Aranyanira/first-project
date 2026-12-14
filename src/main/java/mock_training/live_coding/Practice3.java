package mock_training.live_coding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Practice3 {
    public static void main(String[] args) {
        /*
        List<Integer> list = new ArrayList<>(List.of(1, 4, 2, 1, 10, 10));
        List<Integer> listEmpty = new ArrayList<>(List.of());
        List<Integer> listNull = new ArrayList<>();
        System.out.println(isPresentInList(listNull, 10));
         */
        //System.out.println(isInteger("100009"));
        //System.out.println(isInteger("0"));
        //System.out.println(isInteger(null));
        //System.out.println(isInteger(""));
        /*
        System.out.println(isInteger("21")); //А если число больше int? упс

        List<String> first = new ArrayList<>(List.of("Первый", "Второй"));
        List<String> second = new ArrayList<>(List.of("третий", "Четвертый"));
        List<String> wrong = new ArrayList<>();
        List<String> empty = new ArrayList<>(List.of());
        //System.out.println(mergeLists(first, second));
        //System.out.println(mergeLists(wrong, second));
        //System.out.println(mergeLists(first, empty));
        //System.out.println(mergeLists(wrong, empty));

         */
        /*
        String[] stringArray = {"Я", "все", "смогу"};
        String[] stringArrayEmpty = {""};
        String[] stringArrayNull = {};
        System.out.println(concatString(stringArray));
        //System.out.println(concatString(stringArrayEmpty));
        System.out.println(concatString(stringArrayNull));
         */
        String example = "Я тебе не верю ты сон вчерашний который мне пророчил слезы я тебе не верю ты";
        System.out.println(countWords(example));

        String a = "Java";
        a.intern();


    }

    /*
    Проверить наличие элемента в списке
    Проверить, содержит ли список заданное число.
     */
    public static boolean isPresentInList(List<Integer> list, int num) {
        if(list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be null or empty");
        }
        return list.contains(num);
    }

    /*
    Проверка корректности скобочной последовательности
    Проверить, сбалансированы ли круглые скобки в строке.
    Строку сначала парсим в список по пробелам
    Там было что-то про цикл, и что получая открывающуюся скобку, запоминаем, потом, встречая такую же закрывающуюся,
    отмечаем, что тру(?)
    А, или записываем в список открывающиеся скобки
    Как только натыкаемся на закрывающуюся, удаляем из списка одну открывающуюся. В конце смотрим. Если список пустой,
    то тру, сбалансировано. Если нет, то фолз
     */
    public static boolean isBracketSequenceBalanced(String str) {
        int balance = 0;
        for (char c : str.toCharArray()) {
            if (c == '(') {
                balance++;
            } else if (c == ')'){
                balance--;
            }
        }
        if (balance < 0) {
            return false;
        }
        return balance == 0;
    }

    /*
    Проверка, является ли строка числом
    Проверить, можно ли строку безопасно преобразовать в число.
    Ура, угадала, через try-catch (с parseInt)
     */
    public static boolean isInteger(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("String must not be null or empty");
        }
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e){
            return false;
        }
    }

    /*
    Слияние двух списков
    Объединить два списка в один.
    Создать новый список на основе первого. Туда через addAll() добавить элементы второго
    А что, если нужно соблюсти последовательность?
    Если один из списков пустой?
     */
    public static List<String> mergeLists (List<String> firstList, List<String> secondList) {
        if(firstList == null || secondList == null || firstList.isEmpty() || secondList.isEmpty()) {
            throw new IllegalArgumentException("Lists must not be null or empty");
        }
        List<String> result = new ArrayList<>(firstList);
        result.addAll(secondList);
        return result;
    }

    /*
    Вернуть true, если число чётное.
     */
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    /*
    Конкатенация строк через StringBuilder
    Собрать строку из массива слов, разделяя пробелами.
    Есть массив строк (слов), и мы должны собрать все слова в одну строку, разделяя их одним пробелом.
    С помощью StringBuilder
     */
    public static String concatString(String[] arr) {
        if (arr.length == 0 || arr == null) {
            throw new NullPointerException("Array must not be null or empty");
        }
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            str.append(arr[i]);
            if (i != arr.length - 1) {
                str.append(" ");
            }
        }
        return str.toString();
    }
    /*
    Поиск частоты слов в строке
    Подсчитать, сколько раз каждое слово встречается в строке.
    Очевидно, здесь нужна мапа, возьмем HashMap, где ключ - слово, а значение - количество вхождений
    Имея дело с хэш-таблицей, нужно переопределять методы equals() и hashMap(), но как хорошо, что у String они уже перопределены
    Сначала заменяем несколько пробелов на один, а также все сводим к lowerCase
    Разделяем строку в список по пробелу, затем для каждого элемента циклом проходимся
    Сравниваем, есть ли уже такое значение в мапе
    Если нет, создаем новый ключ и записываем значение = 1 (put)
    Если есть, то делаем к значению +1 (определеем переменную Integer через get, затем снова put(str, каунтер +1)
     */
    public static Map<String, Integer> countWords(String s) {
        if (s.isEmpty() || s == null) {
            throw new IllegalArgumentException("String must not be null or empty");
        }
        Map<String, Integer> stringMap = new HashMap<>();
        String[] strings = s.replaceAll("\\s+", " ").toLowerCase().split(" ");
        for (String str : strings) {
            if (!stringMap.containsKey(str)) {
                stringMap.put(str, 1);
            } else {
                Integer strCounter = stringMap.get(str);
                stringMap.put(str, strCounter + 1);
            }
        }
        return stringMap;
    }

    public static Map<String, Integer> countWordsAlternate(String s){
        Map<String, Integer> stringMap = new HashMap<>();
        for (String word : s.toLowerCase().split("\\s+")) {
            stringMap.put(word, stringMap.getOrDefault(word, 0) + 1);
        }
        return stringMap;
    }


}
