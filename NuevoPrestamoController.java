package utng.gtid2.dab;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class NuevoPrestamoController {

    @FXML private TextField txtIdPrestamo;
    @FXML private ComboBox<String> cmMaterial;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtSolicitante;
    @FXML private TextField txtAreaGrupo;
    @FXML private TextField txtResponsableEntrega;
    @FXML private DatePicker dpFechaPrestamo;
    @FXML private TextField txtHoraSalida;
    @FXML private DatePicker dpFechaDevolucion;
    @FXML private Label txtEstadoInicial;
    @FXML private TextArea txtObservaciones;

    @FXML
    private void initialize() {
        cmMaterial.getItems().addAll(
            "Laptop",
            "Taladro",
            "Cable HDMI",
            "Mouse",
            "Monitor",
            "Teclado"
        );

        txtEstadoInicial.setText("Activo");
        
    }

    @FXML
    private void registrarPrestamo() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Registro exitoso");
        alerta.setHeaderText(null);
        alerta.setContentText("Préstamo registrado con éxito.");
        alerta.showAndWait();
    }

    @FXML
    private void limpiarFormulario() {
        txtIdPrestamo.clear();
        cmMaterial.getSelectionModel().clearSelection();
        txtCantidad.clear();
        txtSolicitante.clear();
        txtResponsableEntrega.clear();
        dpFechaPrestamo.setValue(null);
        txtHoraSalida.clear();
        dpFechaDevolucion.setValue(null);
        txtObservaciones.clear();

        txtEstadoInicial.setText("Activo");
    }

    @FXML
    private void regresarInicio() throws IOException {
        App.cambiarVista("from_inicio");
    }
}