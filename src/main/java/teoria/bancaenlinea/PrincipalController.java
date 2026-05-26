package teoria.bancaenlinea;

import java.io.IOException;
import java.util.Optional;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/**
 * Controlador de la ventana principal del cliente.
 *
 * Esta clase permite mostrar la información principal de la cuenta activa,
 * realizar depósitos y retiros, abrir la ventana de información de la cuenta y
 * controlar el cierre de sesión desde el botón salir o desde la X de la
 * ventana.
 *
 * @author Leonardo
 */
public class PrincipalController {
    // =========================
    // COMPONENTES PRINCIPALES
    // =========================

    /**
     * Etiqueta donde se muestra el saldo actual de la cuenta.
     */
    @FXML
    private Label lblSaldo;

    /**
     * Etiqueta donde se muestra el mensaje de bienvenida del usuario.
     */
    @FXML
    private Label lblBienvenida;

    /**
     * Botón utilizado para abrir el panel de depósito.
     */
    @FXML
    private Button btnDepositar;

    /**
     * Botón utilizado para abrir el panel de retiro.
     */
    @FXML
    private Button btnRetirar;

    /**
     * Botón utilizado para abrir la ventana de información de la cuenta.
     */
    @FXML
    private Button btnMiCuenta;

    /**
     * Botón utilizado para cerrar sesión y salir de la aplicación.
     */
    @FXML
    private Button btnSalir;

    // =========================
    // PANEL DE TRANSACCIONES
    // =========================
    /**
     * Panel donde se realizan las operaciones de depósito y retiro.
     */
    @FXML
    private Pane panelTransaccion;

    /**
     * Etiqueta donde se muestra el título de la operación actual.
     */
    @FXML
    private Label lblTituloOperacion;

    /**
     * Campo de texto donde el usuario ingresa la cantidad de la operación.
     */
    @FXML
    private TextField txtCantidad;

    /**
     * Etiqueta utilizada para mostrar mensajes de error o validación.
     */
    @FXML
    private Label lblMensaje;

    /**
     * Etiqueta donde se muestra el monto máximo permitido para la operación.
     */
    @FXML
    private Label lblMaximo;

    // =========================
    // VARIABLES
    // =========================
    /**
     * Cuenta que inició sesión actualmente.
     */
    private Cuenta cuentaActual;

    /**
     * Indica el tipo de operación seleccionada.
     *
     * Si es true, la operación corresponde a un depósito. Si es false, la
     * operación corresponde a un retiro.
     */
    private boolean esDeposito = true;

    /**
     * Monto máximo permitido para realizar un depósito.
     */
    private static final double LIMITE_DEPOSITO = 1000000.00;

    // =========================
    // INITIALIZE
    // =========================
    /**
     * Método que se ejecuta automáticamente al cargar la ventana.
     *
     * Obtiene la cuenta activa, muestra la bienvenida, actualiza el saldo,
     * oculta el panel de transacciones, configura la validación del campo de
     * cantidad y prepara la confirmación al cerrar la ventana desde la X.
     */
    @FXML
    public void initialize() {

        // Obtener la cuenta que inició sesión
        cuentaActual = Banco.getCuentaActual();

        // Validar que exista una cuenta activa
        if (cuentaActual == null) {
            lblBienvenida.setText("No hay sesión iniciada");
            lblSaldo.setText("$0.00");
            panelTransaccion.setVisible(false);
            return;
        }

        // Mostrar nombre del usuario
        lblBienvenida.setText("Bienvenido, " + cuentaActual.getNombre());

        // Mostrar saldo actual
        actualizarSaldo();

        // Ocultar panel al iniciar
        panelTransaccion.setVisible(false);

        // Limpiar mensajes
        lblMensaje.setText("");

        lblMensaje.setVisible(false);
        lblMensaje.setManaged(false);

        // Cuando el usuario escriba, ocultar automáticamente el mensaje de error
        txtCantidad.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*(\\.\\d*)?")) {

                javafx.application.Platform.runLater(() -> {
                    txtCantidad.setText(oldValue);
                    txtCantidad.positionCaret(oldValue.length());
                });

                return;
            }
            lblMensaje.setText("");
            lblMensaje.setVisible(false);
            lblMensaje.setManaged(false);
        });

        // Mostrar saldo máximo permitido
        actualizarLimiteOperacion();

        Platform.runLater(() -> {

            Stage stage = (Stage) btnSalir.getScene().getWindow();

            stage.setOnCloseRequest((WindowEvent event) -> {

                boolean deseaSalir = confirmarSalida();

                if (deseaSalir) {

                    Banco.cerrarSesion();
                    System.exit(0);

                } else {

                    event.consume();

                }
            });
        });
    }

    // =========================
    // ACTUALIZAR SALDO
    // =========================
    /**
     * Actualiza la etiqueta del saldo con el saldo actual de la cuenta.
     */
    private void actualizarSaldo() {
        lblSaldo.setText(String.format("$%,.2f", cuentaActual.getSaldo()));
    }

    // =========================
    // MOSTRAR PANEL DE DEPÓSITO
    // =========================
    /**
     * Prepara el panel de transacciones para realizar un depósito.
     *
     * Limpia el campo de cantidad, borra mensajes anteriores, actualiza el
     * límite de operación y muestra el panel correspondiente.
     */
    @FXML
    private void onDepositarClick() {
        esDeposito = true;
        lblTituloOperacion.setText("Depositar Efectivo");
        txtCantidad.clear();
        lblMensaje.setText("");

        // En depósito no hay límite, pero mostramos el saldo actual
        actualizarLimiteOperacion();

        panelTransaccion.setVisible(true);
    }

    // =========================
    // MOSTRAR PANEL DE RETIRO
    // =========================
    /**
     * Prepara el panel de transacciones para realizar un retiro.
     *
     * Limpia el campo de cantidad, borra mensajes anteriores, actualiza el
     * saldo disponible como monto máximo y muestra el panel correspondiente.
     */
    @FXML
    private void onRetirarClick() {
        esDeposito = false;
        lblTituloOperacion.setText("Retirar Efectivo");
        txtCantidad.clear();
        lblMensaje.setText("");

        // Mostrar el saldo disponible como máximo
        actualizarLimiteOperacion();

        panelTransaccion.setVisible(true);
    }

    // =========================
    // CONFIRMAR OPERACIÓN
    // =========================
    /**
     * Confirma la operación de depósito o retiro.
     *
     * Convierte la cantidad ingresada a número, valida que sea mayor que cero,
     * verifica el límite máximo de depósito y realiza la operación
     * correspondiente. Si la operación es correcta, actualiza el saldo y oculta
     * el panel de transacciones.
     */
    @FXML
    private void onConfirmarClick() {
        try {
            double cantidad = Double.parseDouble(txtCantidad.getText());

            // Validar cantidad mayor que cero
            if (cantidad <= 0) {
                mostrarError("Ingresa una cantidad válida");
                return;
            }

            // VALIDAR LÍMITE MÁXIMO DE DEPÓSITO
            if (esDeposito && cantidad > LIMITE_DEPOSITO) {
                mostrarError(String.format("El depósito máximo permitido es de $%,.2f", LIMITE_DEPOSITO));
                return;
            }

            boolean operacionExitosa;

            if (esDeposito) {
                operacionExitosa = cuentaActual.depositar(cantidad);
            } else {
                operacionExitosa = cuentaActual.retirar(cantidad);
            }

            // Si no hay saldo suficiente
            if (!operacionExitosa) {
                mostrarError("Saldo insuficiente");
                return;
            }

            // Operación exitosa
            actualizarSaldo();
            actualizarLimiteOperacion();

            // Ocultar mensaje de error
            lblMensaje.setVisible(false);
            lblMensaje.setManaged(false);
            lblMensaje.setText("");

            // Limpiar campo
            txtCantidad.clear();

            // Ocultar panel
            panelTransaccion.setVisible(false);

        } catch (NumberFormatException e) {
            mostrarError("Solo se permiten números");
        }
    }

    // =========================
    // CANCELAR OPERACIÓN
    // =========================
    /**
     * Cancela la operación actual.
     *
     * Oculta el panel de transacciones, limpia el campo de cantidad y elimina
     * cualquier mensaje de error mostrado.
     */
    @FXML
    private void onCancelarClick() {
        panelTransaccion.setVisible(false);
        txtCantidad.clear();
        lblMensaje.setText("");
        lblMensaje.setVisible(false);
        lblMensaje.setManaged(false);
    }

    // =========================
    // MI CUENTA
    // =========================
    /**
     * Abre la ventana con la información de la cuenta actual.
     *
     * Carga la vista correspondiente, configura la ventana como modal y utiliza
     * un fondo transparente para mantener el diseño visual de la interfaz.
     */
    @FXML
    private void onMiCuentaClick() {

        try {
            javafx.fxml.FXMLLoader fxmlLoader = new javafx.fxml.FXMLLoader(getClass().getResource("cuenta-view.fxml"));
            javafx.scene.Parent root = fxmlLoader.load();

            javafx.stage.Stage stage = new javafx.stage.Stage();

            stage.initStyle(javafx.stage.StageStyle.TRANSPARENT);

            stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);

            javafx.scene.Scene scene = new javafx.scene.Scene(root);
            scene.setFill(javafx.scene.paint.Color.TRANSPARENT);
            stage.setScene(scene);
            stage.showAndWait();

        } catch (java.io.IOException e) {
            System.out.println("No se pudo cargar la ventana de Mi Cuenta.");
            e.printStackTrace();
        }
    }

    // =========================
    // SALIR
    // =========================
    /**
     * Muestra una confirmación para cerrar sesión desde el botón de salir.
     *
     * Si el usuario confirma la salida, se cierra la sesión actual y termina la
     * aplicación.
     */
    @FXML
    private void onSalirClick() {

        boolean deseaSalir = confirmarSalida();

        if (deseaSalir) {

            Banco.cerrarSesion();
            System.exit(0);

        }
    }

    /**
     * Muestra una alerta de confirmación para cerrar sesión.
     *
     * @return true si el usuario confirma la salida, false si cancela
     */
    private boolean confirmarSalida() {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Cerrar sesión");
        alert.setHeaderText("¿Deseas salir de la aplicación?");
        alert.setContentText("Se cerrará tu sesión actual.");

        alert.initModality(javafx.stage.Modality.APPLICATION_MODAL);

        Optional<ButtonType> resultado = alert.showAndWait();

        return resultado.isPresent() && resultado.get() == ButtonType.OK;
    }

    // =========================
    // Saldo Maximo
    // =========================
    /**
     * Actualiza el texto del monto máximo según el tipo de operación.
     *
     * En depósitos se muestra un límite fijo y en retiros se muestra el saldo
     * disponible de la cuenta.
     */
    private void actualizarLimiteOperacion() {
        if (esDeposito) {
            // En depósito mostrar un máximo fijo
            lblMaximo.setText(String.format("Máximo: $%,.2f", LIMITE_DEPOSITO));
        } else {
            // En retiro mostrar el saldo disponible
            lblMaximo.setText(String.format("Máximo: $%,.2f", cuentaActual.getSaldo()));
        }
    }

    // =========================
    // Mostrar el error
    // =========================
    /**
     * Muestra un mensaje de error en el panel de transacciones.
     *
     * También hace visible la etiqueta del mensaje, reserva espacio para ella
     * dentro de la interfaz y selecciona el contenido del campo de cantidad
     * para facilitar la corrección.
     *
     * @param mensaje mensaje que se mostrará al usuario
     */
    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);

        // Hacer visible el Label
        lblMensaje.setVisible(true);

        // managed=true hace que JavaFX reserve espacio y lo muestre
        lblMensaje.setManaged(true);

        // Seleccionar todo el texto del TextField
        txtCantidad.requestFocus();
        txtCantidad.selectAll();
    }
}
