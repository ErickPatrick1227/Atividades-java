package figuraGeometrica.Formas;

import figuraGeometrica.Figura2D;
import figuraGeometrica.Figura3D;

public class Piramide extends Figura3D {
    private double baseArea;
    private double altura;
    private double apotema;

    private Figura2D base;

    public double getBaseArea() {
        return baseArea;
    }

    public void setBaseArea(double baseArea) {
        this.baseArea = baseArea;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getApotema() {
        return apotema;
    }

    public void setApotema(double apotema) {
        this.apotema = apotema;
    }
}
