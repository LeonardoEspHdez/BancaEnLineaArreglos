package teoria.bancaenlinea;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Clase principal de la aplicación de banca en línea.
 *
 * Esta clase se encarga de iniciar la aplicación JavaFX, cargar la primera
 * vista del sistema y permitir el cambio entre las diferentes pantallas.
 *
 * @author Leonardo
 */
public class App extends Application {

    /**
     * Escena principal de la aplicación.
     *
     * Se utiliza para cambiar el contenido visual de la ventana principal.
     */
    private static Scene scene;

    /**
     * Ventana principal de la aplicación.
     *
     * Se almacena para poder modificar sus propiedades desde otros métodos,
     * como maximizar la ventana.
     */
    private static Stage stage;

    /**
     * Método inicial de JavaFX.
     *
     * Configura la ventana principal, carga la vista de inicio de sesión,
     * asigna el título de la aplicación y muestra la ventana.
     *
     * @param stage ventana principal proporcionada por JavaFX
     * @throws IOException si ocurre un error al cargar el archivo FXML
     */
    @Override
    public void start(Stage stage) throws IOException {

        App.stage = stage;

        scene = new Scene(loadFXML("login-view"), 492, 555);
        stage.setScene(scene);
        stage.setTitle("Banca en línea");
        stage.show();
    }

    /**
     * Cambia la vista principal de la aplicación.
     *
     * Recibe el nombre de un archivo FXML y lo establece como raíz de la escena
     * actual.
     *
     * @param fxml nombre del archivo FXML sin la extensión
     * @throws IOException si ocurre un error al cargar el archivo FXML
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Maximiza la ventana principal de la aplicación.
     */
    public static void maximizar() {
        stage.setMaximized(true);
    }

    /**
     * Carga un archivo FXML y devuelve su contenido principal.
     *
     * @param fxml nombre del archivo FXML sin la extensión
     * @return nodo raíz cargado desde el archivo FXML
     * @throws IOException si ocurre un error al cargar el archivo FXML
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Método principal del programa.
     *
     * Ejecuta la aplicación JavaFX.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {
        launch();
    }

}
