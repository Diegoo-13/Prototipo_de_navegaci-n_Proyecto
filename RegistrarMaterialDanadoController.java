package utng.gtid2.dab;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class RegistrarMaterialDanadoController {

    @FXML private TextField txtIdMaterial;
    @FXML private TextField txtMaterial;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private DatePicker dpFechaIncidente;
    @FXML private TextField txtReportadoPor;
    @FXML private TextField txtResponsable;
    @FXML private TextField txtEstadoInicial;
    @FXML private TextArea txtDescripcionDanio;

    @FXML
    private void initialize() {
        cmbTipo.getItems().addAll(
            "Herramienta",
            "Equipo",
            "Accesorio",
            "Cable",
            "Periférico"
        );

        txtEstadoInicial.setText("En revisión");
        txtEstadoInicial.setEditable(false);
    }

    @FXML
    private void registrarMaterialDanado() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Registro exitoso");
        alerta.setHeaderText(null);
        alerta.setContentText("Material dañado registrado con éxito.");
        alerta.showAndWait();
    }

    @FXML
    private void regresarMaterialesDanados() throws IOException {
        App.cambiarVista("form_materialesDanados");
    }
}