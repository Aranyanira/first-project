package mock_training.live_coding.learning;

import java.util.Random;

public class BlockSecondNumberAlgorythmsaAndMathOperations {
    public static void main(String[] args) {

    }
    /*Проверка, является ли число простым
    Простое это не равное 0 и 1, а также оно делится без остатка только на 1 и на себя
    Значит, сначала отсеиваем все числа меньше 2
    Затем циклом проверяем остаток от деления каждого числа ДО нашего n
    То есть, если остаток от деление n на число равен 0, значит, не простое
    Но  можно использовать и квадратный корень, тк если у числа есть делитель больше кв корня, то есть
    соотв-й ему делитель меньше кв корня
    Не забываем, что проверить нужно все значения перед тем, как выносить результат, а не до первого несоответствия
     */
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /*
    Вычислить факториал - произведение всех чисел от 1 до n включительно
    Переменная-аккумулятор, начинаем с 1
    Лучше использовать long, он подходит для чисел до 20
    Еще поэтому ставим условие, если число отрицательное или больше 20, выбрасываем исключение
    Если число 0 или 1 - то возвращаем 1. Это уже обрабатывается в цикле
    Начинать можем и с 2, так как умножение на 1 ничего не меняет, а является лишней операцией
     */
    public static long factorial(int n){
        long f = 1;
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Number must not be negative or more than 20");
        }
        for (int i = 2; i <= n; i++) {
            f *= i;
        }
        return f;
    }

    /*
    Вычислить произведение всех четных положительных чисел от 1 до n включительно
    Во-первых, снова ограничиваем до 20
    А если будет отрицательное где-то внутри числа? Например, начнем с -1: надо пропустить -1 и 0
     */
    public static long multiplyEven(int n) {
        long f = 1;
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Number must be between 0 and 20");
        }
        for (int i = 2; i <= n; i+=2) { //перебираем с шагом 2, чтобы сразу доставать только четные
            f *= i;
        }
        return f;
    }
    /**
     * ТУТ МОЖНО ПЕРЕБИРАТЬ С ШАГОМ 2
     */

    /*
    РЕКУРСИЕЙ
    Напиши метод, который рекурсивно вычисляет сумму квадратов всех натуральных чисел от 1 до n включительно.
    то есть, если n = 3, то
    1*1 + 2*2 + 3*3 = 14 наш результат
    Цикл, который возводит каждое значение в квадрат, а затем плюсует со следующим
     */
    public static int sumOfSquares(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number must not be below 0");
        }
        //base case:
        if (n == 0) {
            return 0;
        }
        //recursive case:
        return (n * n) + sumOfSquares(n - 1);
    }

    /*
    Метод, который вычисляет сумму всех цифр числа
    Берем цифру из числа, сохраняя в новую переменную
    Затем плюсуем ее к переменной, которая отвечает за сумму
    И так до тех пор, пока исходное число больше 0
     */
    public static int sumOfAllDigits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException(
                    "Number must not be negative");
        }

        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }
        return sum;
    }
    /*
    Числовой палиндром
    NB после каждого циклая делая n/10, мы удаляем значение из числа, что помешает нам в конце
    сравнить исходное и перевернутое. Надо бы что-то делать
    И отрицательные тут в исключение внести
     */
    public static boolean isPalindrome(int n) {
        if (n < 0) {
            return false;
        }
        int original = n;
        long reversed = 0;
        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        return original == reversed;
    }
    /*
    Последнее упражнение по числовым алгоритмам
Попробуй теперь сгенерировать случайное целое число от 20 до 50 включительно тремя способами:
1. Random.nextInt() с одним аргументом.
int number = random.nextInt(31) + 20;
2. Math.random().
int number = (int) (Math.random() * 31) + 20
3. Random.nextInt() с двумя аргументами.
int number = random.nextInt(20, 51);

     */
    /*
    Теперь пойдут задачи из экселя
     */
    /*
    4. Проверка на простое число
    Определить, является ли число простым (делится только на 1 и себя).
    Итак, простое число. Заводим цикл, который проходит по каждому значению от 2 до n, и если делится без остатка, то
    возвращаем false
    Иначе true
    Но идти до n может быть слишком затратно, можно воспользоваться принципом, что если у числа есть делитель меньше квадратного корня, то есть делитель
    соответственный и больше кв. корня, так что можно проверить все до кв. корня
     */

    public static boolean isSimple(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /*
    5. Факториал числа
    Вычислить факториал числа n (n!).
    Произведение всех чисел от 1 до n
    Отрицательные ошибку. 0 и 1 = 1
     */

    public static int factorialTry(int n) {
        int fc = 1;
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Number must be between 0 and 20");
        }
        for (int i = 2; i <= n; i++) {
            fc *= i;
        }
        return fc;
    }

    /*
    22. Проверка четности числа
    Вернуть true, если число чётное.
    Число может быть отрицательным, 0.
     */
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    /*
    31.П Проверка палиндрома числа
    Проверить, является ли число палиндромом (121, 12321).
    Итак, нужно сначала завести переменную, чтобы сохранить изначальное число
    Затем циклом while из него:
    1) Достать последнюю цифру с %
    2) Добавить эту цифру в новую переменную
    3) Удалить цифру из n
    Проверить, равны ли оба числа
     */
    public static boolean checkIfPalindromeNumber(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number must be positive");
        }
        int original = n;
        long reversed = 0;
        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        return original == reversed;
    }

    /*
    32. Генерация случайного числа от 1 до 10
    Создать метод, возвращающий случайное число от 1 до 10.
     */
    public static int generateNum() {
        return new Random().nextInt(10) + 1;
    }

    /*
    43. Факториал рекурсивно
    Вернуть факториал числа n.
    Нам нужно обозначить базовый кейс
    И рекурсивный кейс, который будет стремиться к базовому
     */
    public static int recursiveFactorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number must not be negative");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * recursiveFactorial(n - 1);
    }

}
