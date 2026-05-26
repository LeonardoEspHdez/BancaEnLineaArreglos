package teoria.bancaenlinea;

import java.io.IOException;
import javafx.application.Platform;

import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 * Controlador de la ventana de inicio de sesión.
 *
 * Esta clase se encarga de validar los datos ingresados por el usuario,
 * autenticar la cuenta en el sistema y abrir la ventana principal cuando el
 * inicio de sesión es correcto.
 *
 * @author Leonardo
 */
public class LoginController {

    /**
     * Campo de texto donde el usuario ingresa su nombre de usuario.
     */
    @FXML
    private TextField txtUsuario;

    /**
     * Campo de contraseña donde el usuario ingresa su clave de acceso.
     */
    @FXML
    private PasswordField txtPassword;

    /**
     * Etiqueta utilizada para mostrar mensajes de error o validación.
     */
    @FXML
    private Label lblMensaje;

    /**
     * Botón utilizado para iniciar sesión.
     */
    @FXML
    private Button btnLogin;

    /**
     * Contenedor principal de la vista de inicio de sesión.
     */
    @FXML
    private Pane loginRoot;

    /**
     * Método que se ejecuta automáticamente al cargar la ventana.
     *
     * Inicializa el mensaje de error como oculto, limpia su contenido y agrega
     * eventos a los campos de usuario y contraseña para ocultar el mensaje
     * cuando el usuario vuelve a escribir.
     */
    @FXML
    public void initialize() {
        lblMensaje.setVisible(false);
        lblMensaje.setText("");

        txtUsuario.textProperty().addListener((obs, oldText, newText) -> {
            lblMensaje.setVisible(false);
            lblMensaje.setText("");
        });

        txtPassword.textProperty().addListener((obs, oldText, newText) -> {
            lblMensaje.setVisible(false);
            lblMensaje.setText("");
        });

        Platform.runLater(() -> {
            loginRoot.requestFocus();
        });
    }

    /**
     * Valida los campos del formulario e intenta iniciar sesión.
     *
     * Primero verifica que el usuario y la contraseña no estén vacíos. Después
     * autentica los datos ingresados mediante la clase Banco. Si la cuenta es
     * válida, abre la ventana principal; de lo contrario, muestra un mensaje de
     * error.
     */
    @FXML
    private void onLoginButtonClick() {
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText().trim();

        if (usuario.isEmpty()) {
            lblMensaje.setVisible(true);
            lblMensaje.setText("Ingresa el usuario");
            return;
        }

        if (password.isEmpty()) {
            lblMensaje.setVisible(true);
            lblMensaje.setText("Ingresa la contraseña");
            return;
        }

        Cuenta cuenta = Banco.autenticar(usuario, password);

        if (cuenta != null) {
            abrirVentanaPrincipal();
        } else {
            lblMensaje.setVisible(true);
            lblMensaje.setText("Nombre de Usuario o Contraseña Incorrectos");
        }
    }

    /**
     * Abre la ventana principal del sistema.
     *
     * Cambia la vista actual por la vista principal y maximiza la ventana de la
     * aplicación.
     */
    private void abrirVentanaPrincipal() {
        try {
            App.setRoot("principal-view");
            App.maximizar();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
