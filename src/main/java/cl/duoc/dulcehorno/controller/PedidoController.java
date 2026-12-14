package cl.duoc.dulcehorno.controller;

import cl.duoc.dulcehorno.HelloApplication;
import cl.duoc.dulcehorno.model.Cliente;
import cl.duoc.dulcehorno.model.Pedido;
import cl.duoc.dulcehorno.model.Refrigerable;
import cl.duoc.dulcehorno.repository.PedidoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class PedidoController {

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cbFiltroTipo;
    @FXML private TableView<Pedido> tblPedidos;
    @FXML private TableColumn<Pedido, String> colCodigo;
    @FXML private TableColumn<Pedido, String> colTipo;
    @FXML private TableColumn<Pedido, Cliente> colCliente;
    @FXML private TableColumn<Pedido, String> colEstado;
    @FXML private TableColumn<Pedido, String> colPrecio;
    @FXML private TableColumn<Pedido, String> colConservacion;
    @FXML private Label lblMensaje;
    @FXML private Label lblTotal;

    private final ObservableList<Pedido> pedidos = FXCollections.observableArrayList();
    private final FilteredList<Pedido> pedidosFiltrados = new FilteredList<>(pedidos);
    private final PedidoRepository repositorio = HelloApplication.getPedidoRepository();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colPrecio.setCellValueFactory(fila -> new SimpleStringProperty("$" + fila.getValue().calcularPrecio()));
        colConservacion.setCellValueFactory(fila -> new SimpleStringProperty(obtenerConservacion(fila.getValue())));
        tblPedidos.setItems(pedidosFiltrados);

        cbFiltroTipo.getItems().addAll("Todos", "Torta", "Cupcakes", "Galletas");
        cbFiltroTipo.setValue("Todos");
        txtBuscar.textProperty().addListener((obs, anterior, texto) -> aplicarFiltro());

        colorearFilasPorEstado();
        actualizarTabla();
    }

    @FXML
    private void aplicarFiltro() {
        String texto = txtBuscar.getText();
        String tipo = cbFiltroTipo.getValue();
        pedidosFiltrados.setPredicate(pedido ->
                pedido.coincideCon(texto) && (tipo.equals("Todos") || pedido.getTipo().equals(tipo)));
    }

    private void colorearFilasPorEstado() {
        tblPedidos.setRowFactory(tabla -> new TableRow<>() {
            @Override
            protected void updateItem(Pedido pedido, boolean vacia) {
                super.updateItem(pedido, vacia);
                if (vacia || pedido == null) {
                    setStyle("");
                } else if (pedido.getEstado().equals("PENDIENTE")) {
                    setStyle(colorDeFondo("#fff3cd"));
                } else if (pedido.getEstado().equals("EN_PRODUCCION")) {
                    setStyle(colorDeFondo("#cfe2ff"));
                } else if (pedido.getEstado().equals("LISTO")) {
                    setStyle(colorDeFondo("#d1e7dd"));
                } else {
                    setStyle(colorDeFondo("#e9d8fd"));
                }
            }
        });
    }

    private String colorDeFondo(String color) {
        return "-fx-control-inner-background: " + color + "; -fx-control-inner-background-alt: " + color + ";";
    }

    @FXML
    private void nuevoPedido() {
        abrirFormulario(null);
    }

    @FXML
    private void editarPedido() {
        Pedido seleccionado = tblPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un pedido de la tabla.", true);
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void eliminarPedido() {
        Pedido seleccionado = tblPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un pedido de la tabla.", true);
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar el pedido " + seleccionado.getCodigo() + "?");
        if (alerta.showAndWait().get() != ButtonType.OK) {
            return;
        }
        try {
            repositorio.eliminar(seleccionado);
            actualizarTabla();
            mostrarMensaje("Pedido eliminado.");
        } catch (SQLException e) {
            mostrarMensaje("No se pudo eliminar: " + e.getMessage(), true);
        }
    }

    private void abrirFormulario(Pedido pedido) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("view/pedido-form-view.fxml"));
            Stage ventana = new Stage();
            ventana.setScene(new Scene(loader.load()));
            ventana.setTitle("Pedido");
            ventana.initModality(Modality.APPLICATION_MODAL);

            PedidoFormController formulario = loader.getController();
            formulario.setPedido(pedido);

            ventana.showAndWait();

            if (formulario.isGuardado()) {
                actualizarTabla();
                mostrarMensaje("Pedido guardado.");
            }
        } catch (IOException e) {
            mostrarMensaje("No se pudo abrir el formulario.", true);
        }
    }

    private void actualizarTabla() {
        pedidos.setAll(repositorio.listar());
        lblTotal.setText("Pedidos registrados: " + repositorio.listar().size()
                + "   |   Total: $" + repositorio.calcularTotal());
    }

    private String obtenerConservacion(Pedido pedido) {
        if (pedido instanceof Refrigerable) {
            return ((Refrigerable) pedido).indicacionConservacion();
        }
        return "Temperatura ambiente";
    }

    private void mostrarMensaje(String texto) {
        mostrarMensaje(texto, false);
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setTextFill(esError ? Color.RED : Color.GREEN);
    }
}
