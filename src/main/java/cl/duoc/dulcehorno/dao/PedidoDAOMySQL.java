package cl.duoc.dulcehorno.dao;

import cl.duoc.dulcehorno.model.Cliente;
import cl.duoc.dulcehorno.model.Cupcakes;
import cl.duoc.dulcehorno.model.Galletas;
import cl.duoc.dulcehorno.model.Pedido;
import cl.duoc.dulcehorno.model.Torta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAOMySQL implements PedidoDAO {

    @Override
    public List<Pedido> listar() throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedido p JOIN cliente c ON c.rut = p.rut_cliente ORDER BY p.codigo";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet fila = sentencia.executeQuery()) {
            while (fila.next()) {
                pedidos.add(crearPedido(fila));
            }
        }
        return pedidos;
    }

    @Override
    public void insertar(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedido (codigo, tipo, sabor, dedicatoria, estado, rut_cliente, "
                + "porciones, pisos, unidades, decoracion, docenas, terminacion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, pedido.getCodigo());
            sentencia.setString(2, pedido.getTipo());
            sentencia.setString(3, pedido.getSabor());
            sentencia.setString(4, pedido.getDedicatoria());
            sentencia.setString(5, pedido.getEstado());
            sentencia.setString(6, pedido.getCliente().getRut());
            llenarDatosPropios(sentencia, pedido, 7);
            if (sentencia.executeUpdate() == 0) {
                throw new SQLException("No se pudo guardar el pedido.");
            }
        }
    }

    @Override
    public void actualizar(Pedido pedido) throws SQLException {
        String sql = "UPDATE pedido SET sabor = ?, dedicatoria = ?, estado = ?, rut_cliente = ?, "
                + "porciones = ?, pisos = ?, unidades = ?, decoracion = ?, docenas = ?, terminacion = ? "
                + "WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, pedido.getSabor());
            sentencia.setString(2, pedido.getDedicatoria());
            sentencia.setString(3, pedido.getEstado());
            sentencia.setString(4, pedido.getCliente().getRut());
            llenarDatosPropios(sentencia, pedido, 5);
            sentencia.setString(11, pedido.getCodigo());
            if (sentencia.executeUpdate() == 0) {
                throw new SQLException("No se encontró el pedido " + pedido.getCodigo() + ".");
            }
        }
    }

    @Override
    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM pedido WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, codigo);
            if (sentencia.executeUpdate() == 0) {
                throw new SQLException("No se encontró el pedido " + codigo + ".");
            }
        }
    }

    private void llenarDatosPropios(PreparedStatement sentencia, Pedido pedido, int posicion) throws SQLException {
        sentencia.setNull(posicion, Types.INTEGER);
        sentencia.setNull(posicion + 1, Types.INTEGER);
        sentencia.setNull(posicion + 2, Types.INTEGER);
        sentencia.setNull(posicion + 3, Types.VARCHAR);
        sentencia.setNull(posicion + 4, Types.INTEGER);
        sentencia.setNull(posicion + 5, Types.VARCHAR);

        if (pedido instanceof Torta) {
            Torta torta = (Torta) pedido;
            sentencia.setInt(posicion, torta.getPorciones());
            sentencia.setInt(posicion + 1, torta.getPisos());
        } else if (pedido instanceof Cupcakes) {
            Cupcakes cupcakes = (Cupcakes) pedido;
            sentencia.setInt(posicion + 2, cupcakes.getUnidades());
            sentencia.setString(posicion + 3, cupcakes.getDecoracion());
        } else if (pedido instanceof Galletas) {
            Galletas galletas = (Galletas) pedido;
            sentencia.setInt(posicion + 4, galletas.getDocenas());
            sentencia.setString(posicion + 5, galletas.getTerminacion());
        }
    }

    private Pedido crearPedido(ResultSet fila) throws SQLException {
        Cliente cliente = new Cliente(fila.getString("rut"), fila.getString("nombre"), fila.getString("telefono"));
        String codigo = fila.getString("codigo");
        String sabor = fila.getString("sabor");
        String dedicatoria = fila.getString("dedicatoria");
        String tipo = fila.getString("tipo");

        Pedido pedido;
        if (tipo.equals("Torta")) {
            pedido = new Torta(codigo, sabor, dedicatoria, cliente, fila.getInt("porciones"), fila.getInt("pisos"));
        } else if (tipo.equals("Cupcakes")) {
            pedido = new Cupcakes(codigo, sabor, dedicatoria, cliente, fila.getInt("unidades"), fila.getString("decoracion"));
        } else {
            pedido = new Galletas(codigo, sabor, dedicatoria, cliente, fila.getInt("docenas"), fila.getString("terminacion"));
        }
        pedido.setEstado(fila.getString("estado"));
        return pedido;
    }
}
