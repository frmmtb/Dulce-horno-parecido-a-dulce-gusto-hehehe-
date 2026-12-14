package cl.duoc.dulcehorno.repository;

import cl.duoc.dulcehorno.dao.ClienteDAO;
import cl.duoc.dulcehorno.model.Cliente;

import java.sql.SQLException;
import java.util.List;

public class ClienteRepository {

    private final ClienteDAO dao;
    private final List<Cliente> clientes;

    public ClienteRepository(ClienteDAO dao) throws SQLException {
        this.dao = dao;
        this.clientes = dao.listar();
    }

    public List<Cliente> listar() {
        return clientes;
    }

    public void agregar(Cliente cliente) throws SQLException {
        for (Cliente existente : clientes) {
            if (existente.getRut().equals(cliente.getRut())) {
                throw new IllegalArgumentException("Ya existe un cliente con el RUT " + cliente.getRut() + ".");
            }
        }
        dao.insertar(cliente);
        clientes.add(cliente);
    }
}
