package utng.gtid2.dab;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class recuperaController {

    @FXML
    private TextField txtCorreo;

    @FXML
    private Label lblEstado;

    @FXML
    private void enviarInformacion() {
        String correo = txtCorreo.getText();

        lblEstado.setText(
            "Estado: Las instrucciones se han enviado a " + correo
        );
    }

    @FXML
    private void volverLogin() {
        App.cambiarVista("form_login");
    }
}
