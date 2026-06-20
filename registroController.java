package utng.gtid2.dab;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class registroController {

    @FXML
    private TextField txtNombreCompleto;

    @FXML
    private TextField txtUsuario;

    @FXML
    private TextField txtCorreoElectronico;

    @FXML
    private TextField txtContraseña;

    @FXML
    private TextField txtRepiteContraseña;

    @FXML
    private void mostrarInformacion() {

        String nombrecompleto = txtNombreCompleto.getText();
        String usuario = txtUsuario.getText();
        String correoelectronico = txtCorreoElectronico.getText();

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Registro");
        alert.setHeaderText("Cuenta creada");
        alert.setContentText(
                "Nombre: " + nombrecompleto +
                "\nUsuario: " + usuario +
                "\nCorreo: " + correoelectronico);

        alert.showAndWait();
    }

    @FXML
    private void volverLogin() {
        App.cambiarVista("form_login");
    }
}