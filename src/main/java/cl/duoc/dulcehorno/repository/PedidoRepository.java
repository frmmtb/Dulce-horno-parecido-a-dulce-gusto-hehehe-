package cl.duoc.dulcehorno.repository;

import cl.duoc.dulcehorno.dao.PedidoDAO;
import cl.duoc.dulcehorno.model.Pedido;

import java.sql.SQLException;
import java.util.List;

public class PedidoRepository {

    private final PedidoDAO dao;
    private final List<Pedido> pedidos;

    public PedidoRepository(PedidoDAO dao) throws SQLException {
        this.dao = dao;
        this.pedidos = dao.listar();
    }

    public List<Pedido> listar() {
        return pedidos;
    }

    public void agregar(Pedido pedido) throws SQLException {
        if (buscarPorCodigo(pedido.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un pedido con el código " + pedido.getCodigo() + ".");
        }
        dao.insertar(pedido);
        pedidos.add(pedido);
    }

    public void actualizar(Pedido pedido) throws SQLException {
        dao.actualizar(pedido);
        for (int i = 0; i < pedidos.size(); i++) {
            if (pedidos.get(i).getCodigo().equals(pedido.getCodigo())) {
                pedidos.set(i, pedido);
            }
        }
    }

    public void eliminar(Pedido pedido) throws SQLException {
        dao.eliminar(pedido.getCodigo());
        pedidos.remove(pedido);
    }

    public Pedido buscarPorCodigo(String codigo) {
        for (Pedido pedido : pedidos) {
            if (pedido.getCodigo().equals(codigo)) {
                return pedido;
            }
        }
        return null;
    }

    public int calcularTotal() {
        int total = 0;
        for (Pedido pedido : pedidos) {
            total += pedido.calcularPrecio();
        }
        return total;
    }
}
