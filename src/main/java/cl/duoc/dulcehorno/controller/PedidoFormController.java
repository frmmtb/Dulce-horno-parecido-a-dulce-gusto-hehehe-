package cl.duoc.dulcehorno.controller;

import cl.duoc.dulcehorno.HelloApplication;
import cl.duoc.dulcehorno.model.Cliente;
import cl.duoc.dulcehorno.model.Cupcakes;
import cl.duoc.dulcehorno.model.Galletas;
import cl.duoc.dulcehorno.model.Pedido;
import cl.duoc.dulcehorno.model.Torta;
import cl.duoc.dulcehorno.repository.ClienteRepository;
import cl.duoc.dulcehorno.repository.PedidoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.sql.SQLException;

public class PedidoFormController {

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cbSabor;
    @FXML private TextField txtDedicatoria;
    @FXML private ComboBox<String> cbEstado;
    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private VBox panelTorta;
    @FXML private TextField txtPorciones;
    @FXML private TextField txtPisos;
    @FXML private VBox panelCupcakes;
    @FXML private TextField txtUnidades;
    @FXML private ComboBox<String> cbDecoracion;
    @FXML private VBox panelGalletas;
    @FXML private TextField txtDocenas;
    @FXML private ComboBox<String> cbTerminacion;
    @FXML private Label lblMensaje;

    private final PedidoRepository pedidoRepository = HelloApplication.getPedidoRepository();
    private final ClienteRepository clienteRepository = HelloApplication.getClienteRepository();
    private Pedido pedidoEditado;
    private boolean guardado = false;

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Torta", "Cupcakes", "Galletas");
        cbSabor.getItems().addAll("Chocolate", "Vainilla", "Manjar", "Frutilla", "Tres leches");
        cbDecoracion.getItems().addAll("Simple", "Personalizada");
        cbTerminacion.getItems().addAll("Clásica", "Decorada");
        cbEstado.getItems().addAll("PENDIENTE", "EN_PRODUCCION", "LISTO", "RETIRADO");
        cbEstado.setValue("PENDIENTE");
        cbEstado.setDisable(true);
        cbCliente.getItems().addAll(clienteRepository.listar());
        habilitarCamposDelTipo();
    }

    public void setPedido(Pedido pedido) {
        pedidoEditado = pedido;
        if (pedido == null) {
            return;
        }
        cbTipo.setValue(pedido.getTipo());
        cbTipo.setDisable(true);
        txtCodigo.setText(pedido.getCodigo());
        txtCodigo.setDisable(true);
        cbSabor.setValue(pedido.getSabor());
        txtDedicatoria.setText(pedido.getDedicatoria());
        cbEstado.setValue(pedido.getEstado());
        cbEstado.setDisable(false);
        cbCliente.setValue(pedido.getCliente());

        if (pedido instanceof Torta) {
            Torta torta = (Torta) pedido;
            txtPorciones.setText("" + torta.getPorciones());
            txtPisos.setText("" + torta.getPisos());
        } else if (pedido instanceof Cupcakes) {
            Cupcakes cupcakes = (Cupcakes) pedido;
            txtUnidades.setText("" + cupcakes.getUnidades());
            cbDecoracion.setValue(cupcakes.getDecoracion());
        } else if (pedido instanceof Galletas) {
            Galletas galletas = (Galletas) pedido;
            txtDocenas.setText("" + galletas.getDocenas());
            cbTerminacion.setValue(galletas.getTerminacion());
        }
        habilitarCamposDelTipo();
    }

    public boolean isGuardado() {
        return guardado;
    }

    @FXML
    private void habilitarCamposDelTipo() {
        String tipo = cbTipo.getValue();
        panelTorta.setDisable(!"Torta".equals(tipo));
        panelCupcakes.setDisable(!"Cupcakes".equals(tipo));
        panelGalletas.setDisable(!"Galletas".equals(tipo));
    }

    @FXML
    private void guardar() {
        try {
            Cliente cliente = cbCliente.getValue();
            boolean clienteNuevo = (cliente == null);
            if (clienteNuevo) {
                cliente = new Cliente(txtRut.getText(), txtNombre.getText(), txtTelefono.getText());
            }

            Pedido pedido = crearPedido(cliente);

            if (clienteNuevo) {
                clienteRepository.agregar(cliente);
                cbCliente.getItems().add(cliente);
                cbCliente.setValue(cliente);
            }

            if (pedidoEditado == null) {
                pedidoRepository.agregar(pedido);
            } else {
                pedido.setEstado(cbEstado.getValue());
                pedidoRepository.actualizar(pedido);
            }
            guardado = true;
            cerrarVentana();
        } catch (NumberFormatException e) {
            mostrarError("Porciones, pisos, unidades y docenas deben ser números enteros.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error en la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        cerrarVentana();
    }

    private Pedido crearPedido(Cliente cliente) {
        String tipo = cbTipo.getValue();
        String codigo = txtCodigo.getText();
        String sabor = cbSabor.getValue();
        String dedicatoria = txtDedicatoria.getText();

        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo de pedido.");
        }
        if (tipo.equals("Torta")) {
            int porciones = Integer.parseInt(txtPorciones.getText());
            int pisos = Integer.parseInt(txtPisos.getText());
            return new Torta(codigo, sabor, dedicatoria, cliente, porciones, pisos);
        } else if (tipo.equals("Cupcakes")) {
            int unidades = Integer.parseInt(txtUnidades.getText());
            return new Cupcakes(codigo, sabor, dedicatoria, cliente, unidades, cbDecoracion.getValue());
        } else {
            int docenas = Integer.parseInt(txtDocenas.getText());
            return new Galletas(codigo, sabor, dedicatoria, cliente, docenas, cbTerminacion.getValue());
        }
    }

    private void mostrarError(String texto) {
        lblMensaje.setText(texto);
        lblMensaje.setTextFill(Color.RED);
    }

    private void cerrarVentana() {
        Stage ventana = (Stage) txtCodigo.getScene().getWindow();
        ventana.close();
    }
}
