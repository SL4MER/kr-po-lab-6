package ru.pnzgu.fvt.moipvm._25vp3.br2.for_lab_6;

public class PentagonMinus extends Figure{

    private int centerY;
    private float widthOfSides;
    private String type;
    private boolean isTwoDimensional;
    private boolean isReal;

    /**
     * Конструктор для класса PentagonMinus.
     * @param name
     * @param cSide
     * @param sideLen
     * @param centerY
     * @param widthOfSides
     */
    public PentagonMinus(String name, int cSide, int sideLen, int centerY, float widthOfSides) {
        super(name, cSide, sideLen);
        switch (cSide) {
            case 4: this.type = "Квадрат"; break;
            case 3: this.type = "Треугольник"; break;
            case 2: this.type = "Ломанная линия"; break;
            case 1: this.type = "Прямая"; break;
            case 0: this.type = "Точка"; break;
            default: this.type = "Нереальная фигура"; break;
        }
        this.widthOfSides = cSide > 0 ? widthOfSides : 0;
        this.centerY = cSide >= 0 ? centerY : 0;
        this.isTwoDimensional = cSide > 1 ? true : false;
        this.isReal = cSide >= 0 ? true : false;
    }

    /**
     * showing info for user via command line interface
     */
    public void showInfo() {
        super.showInfo();
        System.out.printf("Координата цента Y: %d\nТип фигуры: %s\nШирина соторон: %.2f\nСуществует: %b\nДвумерная: %b\n", this.centerY, this.type, this.widthOfSides, this.isReal, this.isTwoDimensional);
    }

    /**    
     * Изменяет количество сторон, изменяя все зависимые данные 
     * и проверяя возможно ли такое количество для данного класса
     * если нет - выкидывает исключение.
     */
    public void editCSide(int newCount) throws SidesCountException {
        if (newCount >= 5) 
            throw new SidesCountException("Количество сторон должно быть меньше 5!");
        if (newCount >= 0) {
            this.isReal = true;
            super.editCSide(newCount);
            switch (newCount) {
                case 4: this.type = "Квадрат"; break;
                case 3: this.type = "Треугольник"; break;
                case 2: this.type = "Ломанная линия"; break;
                case 1: this.type = "Прямая"; break;
                case 0: this.type = "Точка"; break;
                default: this.type = "Нереальная фигура"; break;
            }
            this.isTwoDimensional = newCount > 1 ? true : false;
            showInfo();
        }
    }

    /**
     * Возвращает ID фигуры.
     * @return
     */
    public String getType() {
        return this.type;
    }

    /**
     * Возвращает координату центра фигуры.
     * @return
     */
    public int getCenterY() {
        return this.centerY;
    }

    /**
     * Возвращает ширину стороны фигуры.
     * @return
     */
    public float getWidthOfSides() {
        return this.widthOfSides;
    }
}