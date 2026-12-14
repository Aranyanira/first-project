package mock_training.live_coding.learning;

import java.util.Arrays;
import java.util.List;

public class BlockFirstArrayPassThrough {
    public static void main(String[] args) {
        int[] arr = {3, -2, 0, -7, -1, 5};
        int[] arrTwo = {};
        int[] arrThree = {1};
        int[] arrFour = {10, 10};
        /**System.out.println(countNegative(arr));
        System.out.println(sumEven(arrTwo));
        System.out.println(findMaxEven(arrTwo));
        System.out.println(findMaxEven(arrThree));
         */
        //System.out.println(secondMax(arr));
        //System.out.println(secondMax(arrTwo));
        //System.out.println(secondMax(arrThree));
        //System.out.println(secondMax(arrFour));

        /*
        List<Integer> list = new ArrayList<>(List.of(1, 10, 100, -5));
        List<Integer> emptyList = new ArrayList<>(List.of());
        List<Integer> nullList = new ArrayList<>();
        List<Integer> oneElementList = new ArrayList<>(List.of(-5));

        System.out.println(sumInList(list));
        //System.out.println(sumInList(emptyList));
        //System.out.println(sumInList(nullList));
        System.out.println(sumInList(oneElementList));
         */
        int[] array = new int[] {0};
        int[] arrayEmpty = new int[] {1};
        int[] arrayNull = null;
        int[] arrayOnePositive = new int[] {-3, 0, 2, 15};
        int[] arrayOneNegative = new int[] {};

        System.out.println(Arrays.toString(countEvenAndUnevenNumbers(array)));
        System.out.println(Arrays.toString(countEvenAndUnevenNumbers(arrayEmpty)));
        //System.out.println(Arrays.toString(countEvenAndUnevenNumbers(arrayNull)));
        System.out.println(Arrays.toString(countEvenAndUnevenNumbers(arrayOnePositive)));
        System.out.println(Arrays.toString(countEvenAndUnevenNumbers(arrayOneNegative)));
        /*
        System.out.println(findPositiveNumbersCount(array));
        System.out.println(findPositiveNumbersCount(arrayEmpty));
        //System.out.println(findPositiveNumbersCount(arrayNull));
        System.out.println(findPositiveNumbersCount(arrayOnePositive));
        System.out.println(findPositiveNumbersCount(arrayOneNegative));

         */
        System.out.println(5 / 2);



    }

    public static int countNegative(int[] arr) {
        int negativeCount = 0;
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

            for (int i : arr) {
                if(i < 0) {
                    negativeCount++;
                }
            }
        return negativeCount;
    }

    public static int sumEven(int[] arr) {
        int sum = 0;
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int i : arr) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    /*
    Поиск экстремума. Найти максимальное четное число в массиве
    Найти четное: остаток от деления на 2
    Найти максимальное: сравнивать и если больше текущего максимального, то присвоить
     */
    public static int findMaxEven(int[] arr) {
        boolean found = false;
        int max = Integer.MIN_VALUE;
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int i : arr) {
            if (i % 2 == 0) {
                found = true;
                if (i > max) {
                    max = i;
                }
            }
        }
        if (!found) {
            System.out.println("No even numbers");
        }
        return max;
    }
    //А теперь задачи из экселя по этой теме: 2, 3, 7, 10, 45, 47, 51, 54

    /*
    2. Сумма чисел в массиве.
    Посчитать сумму всех чисел в массиве.
    Пройтись по массиву и сложить элементы др с др
    Гранич.: пустой, нулл, отриц. значения
     */
    public static int sum(int[] arr) {
        int sum = 0;
        if(arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int i : arr) {
            sum += i;
        }
        return sum;
    }

    /*
    3. Поиск максимального числа
    Найти наибольшее число в массиве.
     */
    public static int findMax(int[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("Array must not be null");

        int max = arr[0];

        for(int i : arr) {
            if (i > max) {
                max = i;
            }
        }
        return max;
    }

    /*
    7. Поиск второго максимального элемента
    Найти второй по величине элемент в массиве.
    Ввод двух переменных: максимум и второй максимум
    Если элемент больше максимума, то записываем максимум во второй максимум, потом элемент в максимум
    Если элемент больше второго максимума, но меньше максимума, то записываем второй максимум
    Ситуации: массив из одного значения. Из двух одинаковых. Пустой, нулл, отрицательные значения
     */
    public static int secondMax(int[] arr){
        int max = arr[0];
        Integer secondMax = null;

        for (int i : arr) {
            if (i > max) {
                secondMax = max;
                max = i;
            } else if (i < max && (secondMax == null || i > secondMax)) {
                secondMax = i;
            }
        }
        if (secondMax == null) {
            throw new NullPointerException("В массиве нет второго наибольшего");
        }
        return secondMax;
    }

    /*
    10. Сумма значений в списке.
    Посчитать сумму всех чисел в List<Integer>.
    Аккумулятор
    Можно через стримы
     */
    public static int sumInList(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be null or empty");
        }
        int sum = 0;
        for (int l : list) {
            sum += l;
        }
        return sum;
    }

    public static int sumInListWithStream(List<Integer> list) {
        return list.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
    /*
    task from chatty Gpt to understand the reduce method in streamAPI
     */
    public static int countEvenNumbersSumWithStream(List<Integer> list) {
        return list.stream()
                .filter(n -> n % 2 == 0)
                .reduce(0, (a, b) -> a + b);
    }

    /*
    Посчитать сумму квадратов всех чётных чисел в списке.
     */
    public static int countSquareOfSumWithStreamAPI(List<Integer> list) {
        return list.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(n -> n * n)
                .reduce(0, (a, b) -> a + b);
    }

    /*
    45. Максимум в массиве
    Найти максимальный элемент.
     */
    public static int findMaxElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int max = arr[0];
        for (int e : arr) {
            if (e > max) {
                max = e;
            }
        }
        return max;
    }
    /*
    47. Положительные числа
    Подсчитать количество положительных чисел.
    0 положительным не является
    Проверки:
    Одно число - не положительное
    Одно число - положительное
    Пустой массив
    Массив null
     */
    public static int findPositiveNumbersCount(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        int counter = 0;
        for (int e : arr){
            if (e > 0) {
                counter++;
            }
        }
        return counter;
    }

    /*
    51. Четные и нечетные
    Подсчитать четные и нечетные числа.
    А потом создать массив, в котором первое число - четные, второе - нечетные
    Две переменные
    Проверки:
    Пустой массив
    Массив нулл
    Массив с одним четным
    Массив с одним нечетным
    Массив нескольких чисел, в т.ч. 0 и отрицательными
     */
    public static int[] countEvenAndUnevenNumbers(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        int evenCounter = 0;
        int unevenCounter = 0;
        for (int e : arr) {
            if (e % 2 == 0) {
                evenCounter++;
            } else {
                unevenCounter++;
            }
        }
        return new int[]{evenCounter, unevenCounter};
    }

    /*
    54. Минимум в массиве
    Найти минимальное число в массиве.
    Так же, как и с максимумом
     */
    public static int findMinInArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int min = arr[0];
        for (int e : arr) {
            if (e < min) {
                min = e;
            }
        }
        return min;
    }
    /*
    Повторение
    3. Поиск максимального числа
    Найти наибольшее число в массиве.
    Принимаем массив, далее проходим по каждому элементу
    если текущий > максимального, присваеваем новое максимальное
    Корнер кейсы: пустой массив, нулл массив, 1 элемент, два одинаковых
     */
    public static int findMaxElementOneMore(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int max = arr[0];
        for (int n : arr) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }
    /*
    Повторение
    10. Сумма значений в списке
    Посчитать сумму всех чисел в List<Integer>.
    В списке пройтись циклом и к каждому предыдущему сложить следующее
    Корнер кейсы: пустой список, нулл список, отрицательные числа
     */
    public static int calculateSumInList(List<Integer> list) {
        int sum = 0;
        for (int e : list) {
            sum += e;
        }
        return sum;
    }
    /*
    Повторение
    51. Четные и нечетные
    Подсчитать четные и нечетные числа.
    Два счетчика для четных и нечетных
    Корнер кейсы: пустой массив, нулл массив, есть отрицательные, есть одинаковые
     */
    public static int[] countEvenAndNotEven(int[] arr) {
        int evenCount = 0;
        int unevenCount = 0;
        for (int e : arr) {
            if (e % 2 == 0) {
                evenCount++;
            } else unevenCount++;
        }
        return new int[]{evenCount, unevenCount};
    }

    /*
    Повторение
    7. Поиск второго максимального элемента
    Найти второй по величине элемент в массиве.
    Две переменные: макс и секондМакс
    Если текущее число больше макс, то макс становится секондМакс, а макс - текущим
    Но если текущее число меньше макс, но больше секондМакс, то перезаписываем секондМакс
    Корнер кейсы: один элемент в массиве, два одинаковых элемента
    нулл массив, пустой массив
     */
    public static int findSecondMaxAgain(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int max = arr[0];
        Integer secondMax = 0;
        for (int e : arr) {
            if (e > max) {
                secondMax = max;
                max = e;
            }
            else if (e < max && (secondMax == null || e > secondMax)) {
                secondMax = e;
            }
        }
        if (secondMax == null) {
            throw new NullPointerException("В массиве нет второго наибольшего");
        }
        return secondMax;
    }



}

