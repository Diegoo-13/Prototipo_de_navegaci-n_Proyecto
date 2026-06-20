package utng.gtid2.dab;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;

public class devolucionesController {

    @FXML
    private TextField txtBuscar;

    @FXML
    private ComboBox<String> cmbEstado;

    @FXML
    private ComboBox<String> cmbArea;

    @FXML
    private TableView<?> tblMateriales;

    @FXML
    public void initialize() {

        cmbEstado.getItems().addAll(
                "Todos",
                "Pendiente",
                "Retrasado",
                "Devuelto"
        );

        cmbEstado.setValue("Todos");

        cmbArea.getItems().addAll(
                "Todas las Áreas",
                "Soporte Técnico",
                "Desarrollo",
                "Redes"
        );

        cmbArea.setValue("Todas las Áreas");
    }

    // ===== Navegación =====

    @FXML
    private void abrirInicio() {
        App.cambiarVista("from_inicio");
    }

    @FXML
    private void abrirMateriales() {
        App.cambiarVista("materiales");
    }

    @FXML
    private void abrirPrestamos() {
        App.cambiarVista("form_prestamos");
    }

    @FXML
    private void abrirMaterialesDanados() {
        App.cambiarVista("form_materialesDanados");
    }

    @FXML
    private void abrirDevoluciones() {
        App.cambiarVista("form_devoluciones");
    }

    @FXML
    private void abrirReportes() {
        App.cambiarVista("form_reportes");
    }

    @FXML
    private void abrirUsuarios() {
        App.cambiarVista("usuarios");
    }

    @FXML
    private void abrirCuenta() {
        App.cambiarVista("cuenta");
    }
}