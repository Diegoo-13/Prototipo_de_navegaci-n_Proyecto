package utng.gtid2.dab;

import java.io.IOException;

import javafx.fxml.FXML;

public class MaterialesDanadosController {
    @FXML
    private void abrirRegistrarMaterialDanado() throws IOException {
    App.cambiarVista("form_registrar_material_danado");
    
    }

    @FXML
    private void regresarInicio() throws IOException {
    App.cambiarVista("from_inicio");

    }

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
    private void abrirUsuarios() {
        App.cambiarVista("usuarios");
    }

    @FXML
    private void abrirCuenta() {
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
