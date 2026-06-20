package utng.gtid2.dab;

import java.io.IOException;
import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        // Inicia mostrando el Login
        scene = new Scene(loadFXML("form_login"), 1000, 650);

        stage.setScene(scene);
        stage.setTitle("Sistema de Gestión de Materiales");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.show();
    }

    public static void cambiarVista(String nombreFXML) {
        try {
            scene.setRoot(loadFXML(nombreFXML));
        } catch (IOException e) {
            System.err.println("No se pudo abrir el archivo: " + nombreFXML + ".fxml");
            e.printStackTrace();
        }
    }

    private static Parent loadFXML(String nombreFXML) throws IOException {

        String ruta = "/utng/gtid2/dab/" + nombreFXML + ".fxml";

        URL archivoFXML = App.class.getResource(ruta);

        if (archivoFXML == null) {
            throw new IOException(
                "No se encontró el archivo FXML en la ruta: " + ruta
            );
        }

        FXMLLoader loader = new FXMLLoader(archivoFXML);
        return loader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}