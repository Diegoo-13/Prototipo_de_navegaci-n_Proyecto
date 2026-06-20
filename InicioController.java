package utng.gtid2.dab;

import java.io.IOException;
import javafx.fxml.FXML;

public class InicioController {

    @FXML
    private void abrirInicio() throws IOException {
        App.cambiarVista("from_inicio");
    }

    @FXML
    private void abrirMateriales() throws IOException {
        App.cambiarVista("materiales");
    }

    @FXML
    private void abrirPrestamos() throws IOException {
        App.cambiarVista("form_prestamos");
    }

    @FXML
    private void abrirNuevoPrestamo() throws IOException {
        App.cambiarVista("form_nuevo_prestamo");
    }

    @FXML
    private void abrirMaterialesDanados() throws IOException {
        App.cambiarVista("form_materialesDanados");
    }

    @FXML
    private void abrirUsuarios() throws IOException {
        App.cambiarVista("usuarios");
    }

    @FXML
    private void abrirCuenta() throws IOException {
        App.cambiarVista("cuenta");
    }

    @FXML
    private void abrirDevoluciones() {
    App.cambiarVista("form_devoluciones");
    }

    @FXML
    private void abrirReportes() {
    App.cambiarVista("form_reportes");
    }
}