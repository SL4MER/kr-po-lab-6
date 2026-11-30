package ru.pnzgu.fvt.moipvm._25vp3.br2.for_lab_6;

import java.lang.Math;


class Figure implements Comparable<Figure> {

    protected String name;
    protected int cSide;
    protected int sideLen;
    protected int perimeter;
    protected int area;


    /**
     * Конструктор класса Figure.
     * @param name
     * @param cSide
     * @param sideLen
     */
    public Figure(String name, int cSide, int sideLen) {

        this.name = name;
        this.cSide = cSide;

        if (cSide > 2) {
            this.name = name;
            this.sideLen = sideLen;
            this.perimeter = findPerimeter();
            this.area = findArea();
        } else if(cSide <= 2 && cSide > 0) {
            this.sideLen = sideLen;
            this.perimeter = findPerimeter();
        } else {
            this.sideLen = 0;
        }
    }

    public int compareTo(Figure figure) {
        if (area == figure.area)
            return 0;
        else if (area > figure.area)
            return 1;
        else 
            return -1;
    }

    /**
     * Метод поиска периметра.
     * @return perimetr
     */
    protected  int findPerimeter() {
        return (this.cSide * this.sideLen);
    } 

    /**
     * Выводит информацию о фигуре.
     */
    protected void showInfo() {
        System.out.printf("Название: %s\nПлощадь: %d\nКоличество сторон: %d\nПериметр: %d\nДлинна стороны: %d\n", name, area, cSide, perimeter, sideLen);
    }

    /**
     * Геттер имени.
     * @return name
     */
    protected String getName() {
        return this.name;
    }

    /**
     * Изменяет имя фигуры.
     * @param name
     */
    protected void setName(String name) {
        this.name = name;
    }

    /**
     * Изменяет количество сторон фигуры и парaметры, зависящие от него.
     * @param newCount
     * @throws SidesCountException
     */
    protected void editCSide(int newCount) throws SidesCountException {
        this.cSide = newCount;
        this.area = findArea();
        this.perimeter = findPerimeter();
    }

    /**
     * Изменяет длинну стороны фигуры и параметры, зависящие от него.
     * @param sideLen
     */
    protected void editSideLen(int sideLen) {
        this.sideLen = sideLen;
        this.perimeter = findPerimeter();
        this.area = findArea();
    }

    /**
     * Геттер для площади.
     * @return area
     */
    protected int getArea() {
        return this.area;
    }

    /**
     * Находит площадь фигуры.
     * @return area
     */
    protected int findArea() {
        double radian = Math.PI / cSide;
        return (int)((cSide * sideLen) / (4 * Math.tan(radian)));
    }
}