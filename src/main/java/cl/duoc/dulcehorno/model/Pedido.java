package cl.duoc.dulcehorno.model;

public abstract class Pedido {

    private String codigo;
    private String sabor;
    private String dedicatoria;
    private String estado;
    private Cliente cliente;

    public Pedido(String codigo, String sabor, String dedicatoria, Cliente cliente) {
        setCodigo(codigo);
        setSabor(sabor);
        setDedicatoria(dedicatoria);
        setCliente(cliente);
        this.estado = "PENDIENTE";
    }

    public abstract int calcularPrecio();

    public abstract String getTipo();

    public boolean coincideCon(String texto) {
        String buscado = texto.toLowerCase();
        return codigo.toLowerCase().contains(buscado)
                || cliente.getNombre().toLowerCase().contains(buscado);
    }

    public String getCodigo() {
        return codigo;
    }

    private void setCodigo(String codigo) {
        if (codigo == null || !codigo.matches("(TOR|CUP|GAL)-\\d{4}")) {
            throw new IllegalArgumentException("El código debe tener el formato TOR-0001, CUP-0001 o GAL-0001.");
        }
        this.codigo = codigo;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        if (sabor == null) {
            throw new IllegalArgumentException("Selecciona un sabor.");
        }
        this.sabor = sabor;
    }

    public String getDedicatoria() {
        return dedicatoria;
    }

    public void setDedicatoria(String dedicatoria) {
        if (dedicatoria == null || dedicatoria.isBlank()) {
            throw new IllegalArgumentException("La dedicatoria es obligatoria.");
        }
        if (dedicatoria.length() > 40) {
            throw new IllegalArgumentException("La dedicatoria puede tener máximo 40 caracteres.");
        }
        this.dedicatoria = dedicatoria;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !(estado.equals("PENDIENTE") || estado.equals("EN_PRODUCCION")
                || estado.equals("LISTO") || estado.equals("RETIRADO"))) {
            throw new IllegalArgumentException("El estado debe ser PENDIENTE, EN_PRODUCCION, LISTO o RETIRADO.");
        }
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El pedido debe tener un cliente.");
        }
        this.cliente = cliente;
    }
}
