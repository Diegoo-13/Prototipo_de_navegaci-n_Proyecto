package utng.gtid2.dab;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;

public class ReportesController {

    @FXML
    private ComboBox<String> cmbReporte;

    @FXML
    private DatePicker dpInicio;

    @FXML
    private DatePicker dpFin;

    @FXML
    public void initialize() {

        cmbReporte.getItems().addAll(
            "Todos",
            "Usuarios",
            "Devoluciones",
            "Materiales",
            "Dañados",
            "General"
        );

        cmbReporte.setValue("Todos");
    }

    @FXML
    private void filtrar(ActionEvent event) {

        String estado = cmbReporte.getValue();

        cargarDatos(estado);
    }

    private void cargarDatos(String estado) {

        String sql = "SELECT * FROM prestamos WHERE 1=1 ";

        if (!estado.equals("Todos")) {
            sql += "AND estado = '" + estado + "'";
        }

        System.out.println("SQL GENERADO:");
        System.out.println(sql);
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