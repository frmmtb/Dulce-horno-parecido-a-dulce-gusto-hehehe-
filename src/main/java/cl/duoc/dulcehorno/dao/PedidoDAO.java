package cl.duoc.dulcehorno.dao;

import cl.duoc.dulcehorno.model.Pedido;

import java.sql.SQLException;
import java.util.List;

public interface PedidoDAO {

    List<Pedido> listar() throws SQLException;

    void insertar(Pedido pedido) throws SQLException;

    void actualizar(Pedido pedido) throws SQLException;

    void eliminar(String codigo) throws SQLException;
}
