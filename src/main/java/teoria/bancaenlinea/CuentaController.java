package teoria.bancaenlinea;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * Controlador de la ventana de información de la cuenta.
 *
 * Esta clase se encarga de mostrar los datos principales de la cuenta que
 * inició sesión, como el nombre del titular, número de cuenta, teléfono, correo
 * electrónico y fotografía asociada.
 *
 * @author Leonardo
 */
public class CuentaController {

    /**
     * Etiqueta donde se muestra el nombre completo del titular de la cuenta.
     */
    @FXML
    private Label lblNombre;

    /**
     * Etiqueta donde se muestra el número de cuenta del usuario.
     */
    @FXML
    private Label lblNumeroCuenta;

    /**
     * Etiqueta donde se muestra el número telefónico del usuario.
     */
    @FXML
    private Label lblTelefono;

    /**
     * Etiqueta donde se muestra el correo electrónico del usuario.
     */
    @FXML
    private Label lblCorreo;

    /**
     * Imagen donde se muestra la fotografía del usuario.
     */
    @FXML
    private ImageView imgFoto;

    /**
     * Método que se ejecuta automáticamente al cargar la ventana.
     *
     * Obtiene la cuenta que inició sesión y coloca sus datos en los componentes
     * visuales correspondientes.
     */
    @FXML
    public void initialize() {
        Cuenta cuenta = Banco.getCuentaActual();

        if (cuenta != null) {
            lblNombre.setText(cuenta.getNombre());
            lblNumeroCuenta.setText(cuenta.getNumeroCuenta());
            lblTelefono.setText(cuenta.getTelefono());
            lblCorreo.setText(cuenta.getEmail());
            Image image = new Image(getClass().getResourceAsStream(cuenta.getFoto()));
            imgFoto.setImage(image);
        }

    }

    /**
     * Cierra la ventana actual de información de la cuenta.
     *
     * Obtiene el elemento que generó el evento, localiza la ventana a la que
     * pertenece y posteriormente la cierra.
     *
     * @param event evento generado al presionar el botón de cerrar
     */
    @FXML
    public void onCerrarClick(javafx.event.ActionEvent event) {
        // 1. Obtenemos el elemento visual que disparó el evento (el botón 'X' o el botón 'Cerrar')
        javafx.scene.Node source = (javafx.scene.Node) event.getSource();

        // 2. A partir de ese botón, buscamos en qué ventana (Stage) está metido
        javafx.stage.Stage stage = (javafx.stage.Stage) source.getScene().getWindow();

        // 3. ¡Cerramos esa ventana!
        stage.close();
    }
}
