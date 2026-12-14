package mock_training.live_coding;

import java.util.*;
import java.util.stream.Collectors;

public class Practice2 {
    public static void main(String[] args) {
        /*System.out.println(countWords("I am so nervous."));
        System.out.println(countWords("How many tasks do I have to solve to understand"));
        System.out.println(countWords("I"));
        //System.out.println(countWords(null));
        System.out.println(countWords(" "));
         */
        /*
        List<Integer> numbers = new ArrayList<>(List.of(1, 6, -10, 3));
        List<Integer> numbers1 = new ArrayList<>(List.of(1));
        List<Integer> numbers2 = new ArrayList<>(List.of());
        System.out.println(sum(numbers));
        System.out.println(sum(numbers1));
        System.out.println(sum(numbers2));
         */
        /*
        int[] arr = {-1, 2, 12, 5, 100, 5};
        int[] arr2 = {1};
        int[] arr3 = {};
        System.out.println(isUnique(arr));
        System.out.println(isUnique(arr2));
        System.out.println(isUnique(arr3));
         */
        /*
        List<String> list = new ArrayList<>(List.of("Апельсин", "апельсин", "Банан", "Яблоко", "ананас", "Агава"));
        filterList(list);

         */
        /*
        List<Integer> intList = new ArrayList<>(List.of(1, 4, 6, 10, 9, 1, 10));
        List<Integer> intListTwo = new ArrayList<>(List.of(1, 1, 1, 1));
        System.out.println(removeDuplicates(intList));
        System.out.println(removeDuplicates(intListTwo));
         */

        List<Integer> intList = new ArrayList<>(List.of(1, 2, 3, 5, 7));
        List<Integer> intListNull = new ArrayList<>();
        List<Integer> intListOneEl = new ArrayList<>(List.of(1));
        System.out.println(removeUnevenNumbers(intList));
        //System.out.println(removeUnevenNumbers(intListNull));
        System.out.println(removeUnevenNumbers(intListOneEl));
    }

    /*
    Проверить, являются ли две строки анаграммами друг друга.
    Значит, что букв столько же, и из них можно сложить другое слово. нос - сон, покраснение - пенсионерка
    приводим к нижнему регистру, убираем пробелы, отсортировать символы и сравнить строки

    Создаем массив символов char[] и записываем в него результат операции над строкой:
    заменить все пробелы на пустоту, приведение к нижнему регистру и превращение в массив символов
    Делаем то же самое для второй строки.
    Дальше методами класса Arrays делаем sort обеих строк
    и возвращаем с тем же классом Arrays результат equals
     */
    public static boolean isAnagram(String str1, String str2) {
        char[] stringOne = str1.replaceAll("\\s+", "").toLowerCase().toCharArray();
        char[] stringTwo = str2.replaceAll("\\s+", "").toLowerCase().toCharArray();

        Arrays.sort(stringOne);
        Arrays.sort(stringTwo);
        return Arrays.equals(stringOne, stringTwo);
    }

    /*
    Посчитать количество слов в строке.
    Получить строку e.g. "I am so nervous."
    Слова в строке разделить по пробелам, убедиться, что между словами единичные пробелы
    Создать массив строк, куда положить слова, разделяя по пробелам.
    Подсчитать количество элементов в массиве
    ?Что сделать с точкой?
     */
    public static int countWords(String s) {
        if (s == null || s.length() < 1) {
            throw new NullPointerException("Строка не должна быть пустой");
        }
        String[] words = s.replaceAll("\\s+", " ").split(" ");
        return words.length;
    }
    /*
    Посчитать сумму всех чисел в List<Integer>.
    Создать переменную sum = 0
    Циклом складывать
    Если список пустой, ошибка
     */
    public static int sum (List<Integer> numbers) {
        int sum = 0;
        if (numbers == null || numbers.isEmpty()) throw new NullPointerException("Список не может быть пустым или null");
        for (int n : numbers) {
            sum += n;
        } return sum;
    }

    /*
    Проверить, все ли элементы в массиве уникальны.
    Речь о числах или строках, символах? Допустим, числах
    Переводим массив в множество, и при добавлении циклом проверяем, если такой элемент уже добавлялся, то возвращаем false

     */
    public static boolean isUnique(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new NullPointerException("Array must not be null or empty");
        }
        Set<Integer> intSet = new HashSet<>();
        for (int n : arr) {
            if (intSet.contains(n)) {
                return false;
            }
            intSet.add(n);
        } return true;
    }

    /*
    Написать метод деления с обработкой исключения деления на ноль.
    Метод принимает 2 числа, пусть будет целочисленным
    Если второе число = 0, выбрасываем исключение
    А, тут нужно через try-catch
     */
    public static double divide(int a, int b) {
        try {
           return a/b;
        } catch (ArithmeticException e){
            return 0;
        }
    }
    /*
    Фильтрация списка строк по префиксу
    Оставить только строки, начинающиеся с 'A'.
    Важно ли, что только с большой буквы "А"? Допустим, да
    Метод получает список ArrayList<String>, потом циклом проходится по каждому значению
    Если начинается на "А", то идем дальше
    Если !начинается на А, делаем remove, но не через list, а через итератор(?)
    Проверка на не пустой список
     */
    public static List<String> filterList(List<String> list) {
        Iterator<String> iter = list.iterator();

        if (list.isEmpty() || list == null) {
            throw new IllegalArgumentException("Список не может быть пустым или равняться нулю");
        }
        while (iter.hasNext()) {
            String el = iter.next();
        if (!el.startsWith("А")) {
                iter.remove();
            }
        }
        return list;
        //ИЛИ
        /*
        Без итератора, через forEach
        removeIf(el -> !el.startsWith("A");
         */
    }
    //Второй способ со Stream API
    public static List<String> filterListWithStreamAPI(List<String> list) {
        return list.stream()
                .map(String::trim)
                //.map(String::toLowerCase)
                .filter(n -> n.startsWith("А"))
                .collect(Collectors.toList());
    }

    /*
    Удаление дубликатов из списка
    Удалить дубликаты из List<Integer>.
    Нужно  ли сохранять порядок? Допустим, да
    Тогда надо пропустить список через Set, а именно LinkedHashSet, а потом снова в линкедЛист
     */
    public static List<Integer> removeDuplicates(List<Integer> list) {
        Set<Integer> set = new LinkedHashSet(list);
        return new ArrayList<Integer>(set);
    }

    /*
    Фильтрация нечетных чисел
    Оставить в списке только нечетные числа.
    У нас будет список ArrayList
    Мы из него берем и через StreamAPI фильтруем значения, которые при делении на 2 дают 0, а потом снова собираем
    в List
    Добавить проверку на нул и пустой список
     */
    public static List<Integer> removeUnevenNumbers(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be null or empty");
        }
        return list.stream()
                .filter(n -> n % 2 == 0)
                .toList();
    }
}
