package mock_training.live_coding;

import java.io.PrintWriter;
import java.util.*;

public class Practice4 {
    public static void main(String[] args) {
        Queue<String> q = new ArrayDeque<>();
        q.add("A");
        q.add("B");
        q.add("C");
        /*
        System.out.println(q);
        printQueue(q);
        System.out.println(q);

         */

        List<String> myList = new ArrayList<>(Arrays.asList("Строка", "Большое", "Обалдетькакоебольшое", "Смол"));
        System.out.println(sortByLenght(myList));
    }

    /*
    Вывод элементов очереди
    Использовать Queue для вывода элементов в порядке добавления.

     */

    public static void printQueue(Queue<String> queue) {
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }

/*
Сортировка по длине строки
Отсортировать список строк по длине слов.
Есть список строк, нужно взять каждый элемент, посчитать количество символов и сохранить это значение
Затем отсортировать по этому значению, от большего к меньшему. Компаратором?
Через мапу?
Не, все проще, через method reference
 */
    public static List<String> sortByLenght(List<String> list) {
        list.sort(Comparator.comparingInt(String::length));
        return list;
    }

    /*
    Форматированный вывод чисел
    Вывести числа с 2 знаками после запятой.
     */

}
