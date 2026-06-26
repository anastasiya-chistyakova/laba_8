import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[5];
        int[] grades = new int[5];

        System.out.println("=== Система учета студентов ===");

        for (int i = 0; i < names.length; i++) {

            System.out.print("Введите имя студента: ");
            names[i] = sc.nextLine();

            System.out.print("Введите оценку: ");
            grades[i] = sc.nextInt(); // 🔴 3.1 Input Error — пользователь может ввести не число
            sc.nextLine();
        }

        boolean work = true;

        while (work) {

            System.out.println("\n1 - Показать список");
            System.out.println("2 - Средний балл");
            System.out.println("3 - Найти студента");
            System.out.println("4 - Максимальная оценка");
            System.out.println("5 - Деление числа");
            System.out.println("6 - Выход");

            System.out.print("Выберите пункт: ");
            int choice = sc.nextInt(); // 🔴 3.2 Input Error — отсутствует проверка корректности ввода
            sc.nextLine();
            switch (choice) {
                case 1:
                    for (int i = 0; i < names.length; i++) {
                        System.out.println(names[i] + " : " + grades[i]);
                    }
                    break;
                case 2:

                    int sum = 0;

                    for (int grade : grades) {
                        sum += grade;
                    }

                    double average = sum / grades.length; // 🔴 2.1 Logic Error — целочисленное деление

                    System.out.println("Средний балл = " + average);

                    break;

                case 3:

                    System.out.print("Введите имя: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < names.length; i++) {

                        if (names[i].equals(search)) {
                            System.out.println("Студент найден.");
                            found = true;
                        }

                    }

                    if (!found) {
                        System.out.println("Студент не найден.");
                    }
                    break;
                case 4:

                    int max = grades[0];

                    for (int i = 0; i < grades.length; i++) {

                        if (grades[i] > max) {
                            max = grades[i];
                        }

                    }
                    System.out.println("Максимальная оценка = " + max);

                    break;

                case 5:

                    System.out.print("Введите число: ");
                    int a = sc.nextInt();

                    System.out.print("Введите делитель: ");
                    int b = sc.nextInt();

                    int result = a / b; // 🔴 1.1 ArithmeticException — возможно деление на ноль

                    System.out.println("Ответ = " + result);

                    break;

                case 6:

                    work = false;

                    break;

                default:

                    System.out.println("Неверный пункт меню.");

            }

        }
        String text = null;
        System.out.println(text.length()); // 🔴 1.2 NullPointerException — обращение к null
        int[] array = new int[5];
        System.out.println(array[10]); // 🔴 1.3 ArrayIndexOutOfBoundsException — индекс выходит за границы массива
        Integer.parseInt("ABC"); // 🔴 1.4 NumberFormatException — строка не является числом
        for (int i = 0; i <= grades.length; i++) { // 🔴 2.2 Logic Error — неверное условие цикла
            System.out.println(i);

            if (names[0] == "Иван") { // 🔴 2.3 Logic Error — строки сравниваются оператором ==
                System.out.println("Совпадение");
            }
            Scanner scanner2 = new Scanner(System.in); // 🔴 4.1 Resource Leak — создан лишний Scanner и не закрыт
        }
    }
}