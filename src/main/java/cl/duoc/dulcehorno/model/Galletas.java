package cl.duoc.dulcehorno.model;

public class Galletas extends Pedido {

    private int docenas;
    private String terminacion;

    public Galletas(String codigo, String sabor, String dedicatoria, Cliente cliente, int docenas, String terminacion) {
        super(codigo, sabor, dedicatoria, cliente);
        setDocenas(docenas);
        setTerminacion(terminacion);
    }

    @Override
    public int calcularPrecio() {
        if (terminacion.equals("Decorada")) {
            return docenas * 25000;
        }
        return docenas * 9000;
    }

    @Override
    public String getTipo() {
        return "Galletas";
    }

    public int getDocenas() {
        return docenas;
    }

    public void setDocenas(int docenas) {
        if (docenas < 1 || docenas > 20) {
            throw new IllegalArgumentException("Las docenas deben estar entre 1 y 20.");
        }
        this.docenas = docenas;
    }

    public String getTerminacion() {
        return terminacion;
    }

    public void setTerminacion(String terminacion) {
        if (terminacion == null) {
            throw new IllegalArgumentException("Selecciona la terminación de las galletas.");
        }
        this.terminacion = terminacion;
    }
}
