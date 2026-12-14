package cl.duoc.dulcehorno.dao;

import cl.duoc.dulcehorno.model.Cliente;

import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {

    List<Cliente> listar() throws SQLException;

    void insertar(Cliente cliente) throws SQLException;
}
