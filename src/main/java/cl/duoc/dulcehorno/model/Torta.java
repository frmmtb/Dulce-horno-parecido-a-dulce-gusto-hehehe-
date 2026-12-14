package cl.duoc.dulcehorno.model;

public class Torta extends Pedido implements Refrigerable {

    private int porciones;
    private int pisos;

    public Torta(String codigo, String sabor, String dedicatoria, Cliente cliente, int porciones, int pisos) {
        super(codigo, sabor, dedicatoria, cliente);
        setPorciones(porciones);
        setPisos(pisos);
    }

    @Override
    public int calcularPrecio() {
        return porciones * 2000 + (pisos - 1) * 10000;
    }

    @Override
    public String getTipo() {
        return "Torta";
    }

    @Override
    public String indicacionConservacion() {
        return "Refrigerar entre 2 y 6 °C";
    }

    public int getPorciones() {
        return porciones;
    }

    public void setPorciones(int porciones) {
        if (porciones < 10 || porciones > 60) {
            throw new IllegalArgumentException("Las porciones deben estar entre 10 y 60.");
        }
        this.porciones = porciones;
    }

    public int getPisos() {
        return pisos;
    }

    public void setPisos(int pisos) {
        if (pisos < 1 || pisos > 3) {
            throw new IllegalArgumentException("Los pisos deben estar entre 1 y 3.");
        }
        this.pisos = pisos;
    }
}
