package cl.duoc.dulcehorno;

import cl.duoc.dulcehorno.dao.ClienteDAOMySQL;
import cl.duoc.dulcehorno.dao.ConexionBD;
import cl.duoc.dulcehorno.dao.PedidoDAOMySQL;
import cl.duoc.dulcehorno.repository.ClienteRepository;
import cl.duoc.dulcehorno.repository.PedidoRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class HelloApplication extends Application {

    private static PedidoRepository pedidoRepository;
    private static ClienteRepository clienteRepository;

    public static PedidoRepository getPedidoRepository() {
        return pedidoRepository;
    }

    public static ClienteRepository getClienteRepository() {
        return clienteRepository;
    }

    @Override
    public void start(Stage stage) throws IOException {
        try {
            ConexionBD.probarConexion();
            clienteRepository = new ClienteRepository(new ClienteDAOMySQL());
            pedidoRepository = new PedidoRepository(new PedidoDAOMySQL());
        } catch (SQLException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "No se pudo conectar a MySQL: " + e.getMessage());
            alerta.showAndWait();
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("view/pedidos-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 560);
        stage.setTitle("Pastelería Dulce Horno");
        stage.setScene(scene);
        stage.show();
    }
}
