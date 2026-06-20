package utng.gtid2.dab;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtContrasena;

    @FXML
    private Hyperlink hlOlvidoContrasena;

    @FXML
    private void iniciarSesion() {
        App.cambiarVista("from_inicio");
    }

    @FXML
    private void cancelar(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();
        stage.close();
    }

    @FXML
    private void iniciarRegistro() {
        App.cambiarVista("form_recupera");
    }

    @FXML
    private void iniciarUsuario() {
        App.cambiarVista("form_registro");
    }

}