package ru.dianin.main;

import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;
import java.util.Scanner;
import ru.dianin.task1.Name;
import ru.dianin.task1.Person;
import ru.dianin.task2.Secret;
import ru.dianin.task3.Point3D;
import ru.dianin.task4.Bird;
import ru.dianin.task4.Cuckoo;
import ru.dianin.task4.Parrot;
import ru.dianin.task4.Sparrow;
import ru.dianin.task5.Cat;
import ru.dianin.task5.Meowing;
import ru.dianin.task5.ToyCat;
import ru.dianin.task6.Point;
import ru.dianin.task7.City;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {
    private final Scanner scanner;

    public Main(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Scanner input = System.console() == null
                ? new Scanner(System.in, StandardCharsets.UTF_8)
                : new Scanner(System.console().reader());
        Main app = new Main(input);
        System.out.println(app);

        try {
            System.out.println("\n1.7. Непустые имена");
            System.out.println("Части имени можно пропускать клавишей Enter.");
            Name name = app.readName();
            System.out.println(name);

            System.out.println("\n1.8. Человек меняется");
            int height = app.readInt("Рост человека", 1, 500);
            String fatherName = app.readLine("Личное имя отца", true);
            int fatherHeight = app.readInt("Рост отца", 1, 500);
            Person father = new Person(fatherName, fatherHeight);
            Person person = new Person(name, height, father);
            System.out.println(person);
            person.setHeight(app.readInt("Новый рост человека", 1, 500));
            System.out.println("Имя: " + person.getName());
            System.out.println("Отец: " + person.getFather());
            System.out.println("Новый рост: " + person.getHeight());

            System.out.println("\n2.2. Секреты");
            String firstKeeper = app.readLine("Имя первого хранителя", true);
            Secret first = new Secret(firstKeeper, app.readLine("Текст секрета", false));
            Secret second = new Secret(first, app.readLine("Имя второго хранителя", true));
            String thirdKeeper = app.readLine("Имя третьего хранителя", true);
            Secret third = new Secret(second, thirdKeeper);
            for (Secret secret : new Secret[]{first, second, third}) {
                System.out.println(secret + " Номер: " + secret.getNumber()
                        + ". Узнали после него: " + secret.countAfter());
            }
            int offset = app.readInt("Смещение от второго хранителя (-1, 0 или 1)", -1, 1);
            System.out.println("Хранитель: " + second.getKeeper(offset));
            System.out.println("Разница длин текста: " + second.lengthDifference(offset));
            try {
                new Secret(first, thirdKeeper);
            } catch (IllegalStateException exception) {
                System.out.println("Повторная передача: " + exception.getMessage());
            }

            System.out.println("\n3.5. Трёхмерная точка");
            Point point3D = new Point3D(app.readInt("X"), app.readInt("Y"), app.readInt("Z"));
            System.out.println(point3D);

            System.out.println("\n4.3. Птицы");
            Bird[] birds = {new Sparrow(), new Cuckoo(), new Parrot(app.readLine("Текст для попугая", true))};
            for (Bird bird : birds) {
                System.out.println(bird);
                bird.sing();
            }

            System.out.println("\n5.4 и 7.2. Мяуканье");
            Cat firstCat = new Cat(app.readLine("Имя первого кота", true));
            Cat secondCat = new Cat(app.readLine("Имя второго кота", true));
            ToyCat toy = new ToyCat(app.readLine("Имя игрушки", true));
            System.out.println(firstCat);
            System.out.println(secondCat);
            System.out.println(toy);
            makeMeow(firstCat, secondCat, toy);
            firstCat.meow(app.readInt("Число повторов для первого кота", 1, Integer.MAX_VALUE));

            System.out.println("\n6.2. Сравнение точек");
            System.out.println("Первая точка");
            Point firstPoint = new Point(app.readInt("X"), app.readInt("Y"));
            System.out.println("Вторая точка");
            Point secondPoint = new Point(app.readInt("X"), app.readInt("Y"));
            System.out.println(firstPoint + " и " + secondPoint);
            System.out.println("Координаты совпадают: " + firstPoint.equals(secondPoint));

            System.out.println("\n7.1. Пакеты. Город из предыдущей работы");
            City from = new City(app.readLine("Первый город", true));
            City to = new City(app.readLine("Второй город", true));
            int cost = app.readInt("Стоимость поездки " + from.getName() + " → " + to.getName(),
                    0, Integer.MAX_VALUE);
            from.addRoute(to, cost);
            System.out.println(from);

            System.out.println("\n7.3. Возведение в степень");
            app.showPower(args);

            System.out.println("\n8.4. Клонирование точки");
            Point copy = firstPoint.clone();
            System.out.println("Копия: " + copy);
            System.out.println("Координаты совпадают: " + firstPoint.equals(copy));
            System.out.println("Хеш-коды совпадают: " + (firstPoint.hashCode() == copy.hashCode()));
            System.out.println("Это разные объекты: " + (firstPoint != copy));
        } catch (NoSuchElementException exception) {
            System.out.println("\nВвод завершён.");
        }
    }

    public static void makeMeow(Meowing... objects) {
        for (Meowing object : objects) {
            object.meow();
        }
    }

    public static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }

    private void showPower(String[] args) {
        String[] values = args;
        while (true) {
            if (values.length != 2) {
                values = new String[]{readLine("Основание", true).strip(),
                        readLine("Показатель степени", true).strip()};
            }
            try {
                System.out.println("Результат: " + power(values[0], values[1]));
                return;
            } catch (NumberFormatException exception) {
                System.out.println("Основание и показатель должны быть целыми числами.");
                values = new String[0];
            }
        }
    }

    private Name readName() {
        while (true) {
            String firstName = readLine("Личное имя", false);
            String surname = readLine("Фамилия", false);
            String patronymic = readLine("Отчество", false);
            try {
                if (!patronymic.isBlank()) {
                    return new Name(firstName, surname, patronymic);
                }
                if (!surname.isBlank()) {
                    return new Name(firstName, surname);
                }
                return new Name(firstName);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private int readInt(String label) {
        return readInt(label, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private int readInt(String label, int min, int max) {
        while (true) {
            try {
                int number = parseInt(readLine(label, true).strip());
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException exception) {
                // После ошибки запрос повторяется.
            }
            System.out.println("Введите целое число от " + min + " до " + max + ".");
        }
    }

    private String readLine(String label, boolean required) {
        while (true) {
            System.out.print(label + ": ");
            String value = scanner.nextLine();
            if (!required || !value.isBlank()) {
                return value;
            }
            System.out.println("Заполните поле.");
        }
    }

    @Override
    public String toString() {
        return "Лабораторная работа № 3. Вариант 3";
    }
}
