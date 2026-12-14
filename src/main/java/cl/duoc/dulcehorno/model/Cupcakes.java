package cl.duoc.dulcehorno.model;

public class Cupcakes extends Pedido implements Refrigerable {

    private int unidades;
    private String decoracion;

    public Cupcakes(String codigo, String sabor, String dedicatoria, Cliente cliente, int unidades, String decoracion) {
        super(codigo, sabor, dedicatoria, cliente);
        setUnidades(unidades);
        setDecoracion(decoracion);
    }

    @Override
    public int calcularPrecio() {
        if (decoracion.equals("Personalizada")) {
            return unidades * 4000;
        }
        return unidades * 3000;
    }

    @Override
    public String getTipo() {
        return "Cupcakes";
    }

    @Override
    public String indicacionConservacion() {
        return "Refrigerar";
    }

    public int getUnidades() {
        return unidades;
    }

    public void setUnidades(int unidades) {
        if (unidades < 6 || unidades > 96) {
            throw new IllegalArgumentException("Las unidades deben estar entre 6 y 96.");
        }
        this.unidades = unidades;
    }

    public String getDecoracion() {
        return decoracion;
    }

    public void setDecoracion(String decoracion) {
        if (decoracion == null) {
            throw new IllegalArgumentException("Selecciona la decoración de los cupcakes.");
        }
        this.decoracion = decoracion;
    }
}
