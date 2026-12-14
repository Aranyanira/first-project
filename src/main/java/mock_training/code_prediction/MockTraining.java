package mock_training.code_prediction;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;

public class MockTraining {
    public static void task1() {
        Stream.of("d2", "a2", "b1", "b3", "c") //создается стрим (поток) из переданных элементов
                .map(s -> { //map преобразует элементы
                    //это промежуточная операция, не выполняется, пока не вызвана терминальная
                    System.out.println("map: " + s); // сначала печатаем в том виде, в котором есть
                    return s.toUpperCase(); // дальше передаем измененый элемент
                })
                .anyMatch(s -> { // anyMatch это терминальная операция.
                    // проверяет, подходит ли хоть один элемент под условие
                    // Как только возвращает true, прекращает выполнение потока
                    System.out.println("anyMatch: " + s); // печатаем уже капсом
                    return s.startsWith("A"); // проверяем, совпадает ли по условию
                });
        // поток работает так, что один элемент проходит все операции, и уже потом следующий элемент и так далее
    }

    public static void task2() {
        Stream<Integer> stream =
                Stream.of(1, 2, 3, 4, 5).filter(i -> i % 2 != 0);
        stream.forEach(System.out::println); // на этом поток закончил работу
        System.out.println(stream.reduce(5, Integer::sum)); // reduce объединяет элементы в одно значение
        // 5 это начальное значение, с которым бы складывали остальные. По типу 5 + 1 -> 6 + 3 -> 9 + 5
        // но так как потоки одноразовые, то переиспользовать его нельзя. Будет ошибка IllegalStateException
    }

    /*
    public static int prepareCollection() {
        Set<A> set = new HashSet<>(); // создаем коллекцию уникальных элементов, хэш-таблица в основе
        set.add(new A()); // добавляем туда только что созданный объект типа А
        set.add(new B()); // добавляем туда только что созданный объект типа В
        set.add(new B()); // добавляем туда еще один только что созданный объект типа В
        // чтобы можно было добавить туда В, надо, чтобы они были совместимы с А
        // например, В имплементирует А, наследуется от А
        return set.size(); // поскольку мы не видим переопределеных hashCode() и equals(), то делаем вывод,
        // что их не переопределяли, используется стандартная реализация Object
        // в таком случае ответ будет 3. Для множества это 3 уникальных элемента, так как equals() по умолчанию
        // сравнивает ссылки на объекты
    }
     */

   /* public static void main(String[] args) {
        task1();
        task2();
    }
    */
    /*
   public static void main(String[] args) {
       List<List<String>> lists = // создаем список списков строк, вложенный
               List.of(List.of("a", "b", "c"), List.of("d", "e", "f"));

       System.out.println(
               lists.stream()
                       .flatMap(list -> list.stream()) // преобразует элементы в потоки и желает один список
                       .peek(System.out::println) // смотрим на элементы
                       // выводим каждый элемент, который проходит через операцию
                       .anyMatch(s -> s.equals("b")) // есть ли хоть один элемент под условие. Когда да,
               // выводит true и останавливается
       );
   }
     */
/*
    public static void main(String... args) {
        Boolean b = new Boolean("/true"); // передаем просто строку /true и просим преобразовать его в логическое
        // значение, true или false
        // и спрашиваем, совпадает ли оно с true
        // если нет, даже без учета регистра, то вернет true
        // иначе все остальное вернет false
        System.out.println(b);
    }
 */
    //Задача 5
    /*
   public static void main(String[] args) {
       List<String> list = new ArrayList<>(); // создаем список, основанный на динамическом массиве
       list.add("a"); // добавляем 4 элемента
       list.add("b");
       list.add("c");
       list.add("d");

       for (String elem : list) { // реализуем цикл
           if (elem.equals("a")) { // как только находим элемент, совпадающий с "а", удаляем его
               list.remove(elem); // удаляем мы через обращение к списку, из-за чего произойдет ConcurrentModificationException
               // цикл forEach внутри себя использует итератор, который внутри реализует механизм изменения коллекции.
               // Удаляем элемент мы, обращаясь к самой коллекции, в обход итератора. Он не знает, что список изменен,
               // но когда видит, что произошло
               // изменение, то выбрасывает исключение
           }
       }
   }
     */

}

//Задание 6
/*
public class B {
    B b = new B(); // при созданиие объекта класса В создается еще один объект В, при котором создается еще один объект и так далее
    // возникает StackOverFlow, переполнение стека, потому что процесс бесконечен
    // но допустим, мы прошли дальше. Фигня с тернарным оператором

    public int show() {
        return (true ? null : 0); // условие ? значение_если_true : значение_если_false
        //в теории всегда true, значит, вернут null
        // но метод должен возвращать значение примитивного типа int, а null - не int, не может там храниться
        // в итоге будет NullPointerException
    }

    public static void main(String[] args) {
        B b = new B();
        b.show();
    }
}
*/

/*
//Задание 7
class ExceptionProcess1 {
    public static void main(String[] args) {
        try {
            try {
                throw new Exception(""); //здесь начинается внутренний try-catch-finally
            } catch (RuntimeException e) { // это не ловим, так как RuntimeException это подкласс Exception, не наоборот
                // а выбросили выше мы Exception, поэтому это разное
                System.out.print("1"); // соотвественно, 1 не пишем
            } finally {
                System.out.print("2"); //блок finally выполняем всегда
            }
            System.out.print("3"); // мы выбросили исключение в любом случае, его не поймали, не обработали. Значит,
            // этот кусок кода не пишем
        } catch (Exception e) {
            System.out.print("4"); // выходим из внутреннего блока сюда
            // вот тут уже ловим Exception и пишем 4
        } finally {
            System.out.print("5"); //опять же, finally всегда выполняется, пишем
        }
        System.out.print("6"); // Поскольку исключение было обработано внешним catch, программа продолжает выполнение.
        // Выводим 6.
    }
}
 */
/*
//Задание 8
public class Main {
    public static void main(String[] args) { // код не скомпилируется
        Long value = 10L;
        switch (value) {
            case 10L: //switch не поддерживает типы long, Long, float, double, boolean
                System.out.println("Ten");
                break;
            case 0L:
                System.out.println("Zero");
                break;
            default:
                System.out.println("Default");
                break;
        }
    }
}
 */
/*
//Задание 9
public class Main {
    public static void main(String[] args) {
        var a = new int[1]; //создаем массив из 1 элемента
        a[0] = 21;// записываем этому элементу значение 21
        Integer b = Integer.valueOf(17); //создаем объект типа b, обертку над int, задаем значение 17

        inc(a[0]); //вызывается метод void inc(int a), так как a это примитивный тип int
        //значение-то увеличиваетс до 22, но метод завершается, и локальная переменная внутри метода пух, исчезает
        // внутрь метода передали копию, не сохраняется в массив
        inc(b); // тут выбираем понятный void inc(Integer b)
        // Но есть нюанс - Integer immutable, то есть, неизменяемый.
        // Его значение нельзя изменить внутри существующего объекта
        // Из Integer извлекается примитивное значение 17 (unboxing).
        //Выполняется сложение 17 + 1.
        // Создаётся/получается новый объект Integer со значением 18 (boxing).
        //Локальная переменная b начинает ссылаться на новое значение.
        //Исходная переменная b в main не меняется.

        System.out.println(a[0]);
        System.out.println(b);
    }

    public static void inc(int[] a) { //а если бы меняли через этот метод, то получили бы 22
        //потому что в метод передаётся копия ссылки на этот объект, но обе ссылки указывают на один и тот же массив
        a[0]++;
    }

    public static void inc(int a) {
        a++;
    }

    public static void inc(Integer b) {
        b++;
    }
    //Java всегда передаёт аргументы по значению.
    // Даже когда передаётся объект, копируется именно ссылка, а не сам объект.
}
 */
/*
//Задача 10
public class A1 {

    public static void print() { //о, это статический метод, а вызываем его у объектов
        System.out.println("Static");
    }

    public static void main(String[] args) {
        A1 a = null; // эта переменная не ссылается ни на один объект
        a.print(); // казалось бы, NullPointerException, но нет, Java сама считает, что вызываем статический
        // метод от A1.print();
        // поэтому будет напечатано Static

        A1 b;
        b.print(); //из-за этой получим ошибку комлиляции, что не инициализировали объект

        A1 c = new A1(); // тут по базе, создали инстанс и инициализировали его
        c.print();
    }
}
 */
