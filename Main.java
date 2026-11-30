package ru.pnzgu.fvt.moipvm._25vp3.br2.for_lab_6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    /**
     * Даёт пользователю выбрать фигуру для создания
     * @param in
     * @return 1 - фигура с кол-вом сторон < 5; 2 - фигура с количеством сторон > 5
     */
    public static int whichfigure(scanner in) {

        System.out.printf(
                "Выберите фигуру:\nСоздать фигуру с количеством сторон < 5: 1\nСоздать фигуру с количеством сторон > 5: 2\n");
        return in.nextInt();
    }

    /**
     * Выводит информацию для пользователя
     */
    public static void printInfo(FigureCollection collection) {
        System.out.println("завершить работу приложения: 0");
        System.out.println("создать фигуру: 1");
        if (!collection.isEmpty()) {
            System.out.println("вывести список: 2");
            System.out.println("изменить количество сторон фигуры по имени: 3");
            System.out.println("посчитать средний периметр фигур с количеством сторон > 5: 4");
        }
    }

    /**
     * Запрашивает данные и создаёт фигуру с количеством сторон меньше 5.
     * @param name
     * @param cSide
     * @param sideLen
     * @param collection
     * @param in
     */
    public static void createPentagonMinus(String name, int cSide, int sideLen, FigureCollection collection, Scanner in) {
        System.out.printf("Введите целое значение координаты центра Y: ");
        int centerY = in.nextInt(); in.nextLine();
        System.out.printf("Введите целое значение ширины стороны: ");
        float widthOfSides = in.nextFloat(); in.nextLine();
        collection.add(new PentagonMinus(name, cSide, sideLen, centerY, widthOfSides));
    }

    /**
     * Запрашивает данные и создаёт фигуру с количеством сторон больше 5.
     * @param name
     * @param cSide
     * @param sideLen
     * @param collection
     * @param in
     */
    public static void createPentagonPlus(String name, int cSide, int sideLen, FigureCollection collection, Scanner in) {
        System.out.printf("Введите строчное значение ID фигуры: ");
        String ID = in.nextLine();
        System.out.printf("Введите строчное значени цвета границы фигуры: ");
        String colorOfBorder = in.nextLine();
        System.out.printf("Введите true: фигура залита или false: фигура не залита - ");
        boolean hasFilled = in.nextBoolean(); in.nextLine();
        System.out.printf("Введите true: фигура видима или false: фигура невидима - ");
        boolean visible = in.nextBoolean(); in.nextLine();
        System.out.printf("Введите целое значение координаты центра X: ");
        int centerX = in.nextInt(); in.nextLine();
        collection.add(new PentagonPlus(name, cSide, sideLen, ID, colorOfBorder, hasFilled, visible, centerX));
    }

    /**
     * Запрашивает имя, количество сторон и длинну стороны, проверяет
     * корректность количества сторон для выбранного типа фигуры.
     * @param collection
     * @param in
     * @throws SidesCountException
     */
    public static void createFigure(FigureCollection collection, Scanner in) throws SidesCountException {
        int num = whichFigure(in); in.nextLine();
        System.out.printf("Введите имя фигуры: ");
        String name = in.nextLine();
        System.out.printf("Введите Количество сторон: ");
        int cSide = in.nextInt(); in.nextLine();

        if (num == 1 && cSide >= 5)
            throw new SidesCountException("Количество сторон должно быть меньше 5!");
        if (num == 2 && cSide < 5)
            throw new SidesCountException("Количество сторон должно быть больше 5!");

        System.out.printf("Введите целое значение длинны стороны: ");
        int sideLen = in.nextInt(); in.nextLine();

        switch (num) {
            case 1:
                createPentagonMinus(name, cSide, sideLen, collection, in);
                break;
            case 2:
                createPentagonPlus(name, cSide, sideLen, collection, in);
                break;
            default:
                System.out.printf("Выбирая фигуру вы можете ввести 1 или 2\n");
                break;
        }
    }

    /**
     * Обрабатывает пользовательский ввод
     * @param userInput ввод пользователя - целое число выбор опции
     * @param collection коллекция для добавления и хранения объектов класса фигура
     * @param in сканер для считывания пользовательского ввода для дальнейших опций
     * @return true - выйти из приложения, false - остаться
     * @throws SidesCountException если пользователь выбрал фигуру с определённым кол-вом сторон и ввёл недопустимое ол-во сторон
     */
    public static boolean checkUserInput(int userInput, FigureCollection collection, Scanner in) throws SidesCountException {
        switch (userInput) {
            case 0:
                return true;
            case 1:
                createFigure(collection, in);
                return false;
            case 2:
                System.out.println();
                collection.showList();
                return false; 
            case 3:
                System.out.printf("Введите имя фигуры: ");
                String findName = in.nextLine();
                System.out.printf("Введите новое количество сторон: ");
                int newCount = in.nextInt(); in.nextLine();
                collection.editCSideByName(findName, newCount);
                return false;
            case 4:
                collection.averagePerimeter();
                return false;
            default:
                System.out.println("Введите цифру от 0 до 4");
                return false;
            }
        }

        /**
         * main function the entry point of the program
         * @param args
         */
    public static void main(String args[]) {

        FigureCollection collection = new FigureCollection();
        Scanner in = new Scanner(System.in);

        while (true) {
            String output = "\nЛабораторная работа №3. Выполнил Кочедыков Никита гр. 25ВП3"
                    + System.lineSeparator()
                    + "В рамках ООП реализовать иерархию из трёх классов фигур"
                    + System.lineSeparator()
                    + "Родительский класс - абстрактная фигура, дочерние классы - фигура с менее 5 сторонами и с более 5 сторонами"
                    + System.lineSeparator() + "Пользователь вводит параметры для создания фигур\n";

            System.out.println(output);
            printInfo(collection);

            int userInput;
            try {
                userInput = in.nextInt();
                in.nextLine();
            } catch (InputMismatchException ime) {
                System.err.println("Ошибка: введите целое число!");
                in.nextLine();
                continue;
            }

            try {
                if (checkUserInput(userInput, collection, in)) 
                    return;
            } catch (InputMismatchException ime) {
                System.err.println("Ошибка: неверный тип введённых данных!");
                in.nextLine();
            } catch (SidesCountException sce) {
                System.err.println(sce.getMessage());
            }
        }
    }
}