package mock_training.live_coding;

import java.util.Arrays;

public class practice_1 {
    public static void main(String[] args) {
        int[] arr = {1, -10};

        System.out.println(findSecondMax(arr));
    }

    //Проверить, является ли строка палиндромом (одинаково читается в обе стороны).
    public static boolean isPalindrome(String word) {
        if (word == null || word == "") {
            throw new IllegalArgumentException("Строка не может быть пустой");
        }
        String clean = word.replaceAll("\\s+", "").toLowerCase();
        StringBuilder sb = new StringBuilder(clean);
        return sb.reverse().toString().equals(clean);
    }

    //Посчитать сумму всех чисел в массиве.
    public static int countSum(int[] ints) {
        int sum = 0;
        if (ints == null || ints.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым.");
        }
        for (int i : ints) {
            sum+=i;
        }
        return sum;
    }

    //Найти наибольшее число в массиве.
    //Присвоить переменной значение первого жлемента массива, сравнивать остальные с ним
    //Проверка на пустой массив, на null, на отрицательные числа
    public static int findMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new NullPointerException("Массив не может быть пустым или равен null");
        }
        int max = arr[0];
        for (int i: arr) {
            if (i > max) {
                max = i;
            }
        }
        return max;
    }

    //Определить, является ли число простым (делится только на 1 и себя).
    //Остаток от деления на самого себя
    //Если число: отрицательное, 0, большим
    // 0 и 1 простыми не являются, не забудь
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for(int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    //Вычислить факториал числа n (n!).
    //Факториал это все числа, от 1 до n, умноженные друг на друга?
    //Отрицательные, 0, null, большие
    //Нюанс: для больших чисел от 13 в int результат уже не поместится, поэтому лучше брать long или даже BigInteger
    public static int factorial(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("Число не может быть отрицательным");
        }
        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        return factorial;
    }

    //Посчитать количество гласных букв в строке.
    //Русские или английские? Большие и маленькие считаем за одни или как разные?
    //Уникальных гласных или вообще?
    //А если уникальных?
    public static int vowelCounter(String str) {
        int count = 0;
        for (char s : str.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(s) >= 0) {
                count++;
            }
        }
        return count;
    }

    public static int uniqueVowelCounter(String str) {
        int count = 0;
        for (char s : str.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(s) >= 0) {
                count++;
            }
        }
        return count;
    }

    /*Найти второй по величине элемент в массиве.
    Сортировать по возрастанию и взять [1]? Не, по-другому, через цикл
    Если в массиве 1 значение? Если у второго по величине есть дубликат? Отрицательные числа?
    Вводим 2 переменные: max и secondMax. Инициализируем первую первым значением из массива, а вторую 0.
    Проверяем вначале массив на == null или length < 2
    Затем пишем цикл форич, где будет условие:
    если элемент > max, то записываем сначала secondMax = max и уже потом max = элемент
    для случаев, когда элемент меньше max, но больше secondMax, пишем условие else if, записывая новое secondMax
     */
    public static int findSecondMax(int[] arr) {
        int max = arr[0];
        int secondMax = 0;
        boolean hasSecond = false;
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Массив не может быть пустым или равным нулю.");
        }
            for (int n : arr) {
                if(n > max) {
                    secondMax = max;
                    max = n;
                    hasSecond = true;
                } else if (n < max && n > secondMax) {
                    secondMax = n;
                    hasSecond = true;
                }
        }
            if (!hasSecond) {
                throw new IllegalArgumentException("Не наден второй максимум");
            } return secondMax;
    }

}
