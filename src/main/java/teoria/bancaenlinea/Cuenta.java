package teoria.bancaenlinea;

/**
 * Representa una cuenta bancaria dentro del sistema.
 *
 * Esta clase almacena los datos principales del usuario, como su información
 * personal, credenciales de acceso, saldo disponible y fotografía. También
 * contiene las operaciones básicas para validar el acceso, depositar y retirar
 * dinero.
 *
 * @author Leonardo
 */
public class Cuenta {

    /**
     * Nombre completo del titular de la cuenta.
     */
    private String nombre;

    /**
     * Número de cuenta bancaria del usuario.
     */
    private String numeroCuenta;

    /**
     * Número telefónico del titular.
     */
    private String telefono;

    /**
     * Correo electrónico del titular.
     */
    private String email;

    /**
     * Nombre de usuario utilizado para iniciar sesión.
     */
    private String login;

    /**
     * Contraseña utilizada para acceder a la cuenta.
     */
    private String password;

    /**
     * Saldo disponible en la cuenta.
     */
    private double saldo;

    /**
     * Nombre o ruta de la fotografía asociada a la cuenta.
     */
    private String foto;

    /**
     * Constructor de la clase Cuenta.
     *
     * Permite crear una cuenta con los datos principales del usuario, sus
     * credenciales de acceso, saldo inicial y fotografía.
     *
     * @param nombre nombre completo del titular
     * @param numeroCuenta número de cuenta bancaria
     * @param telefono número telefónico del titular
     * @param email correo electrónico del titular
     * @param login nombre de usuario
     * @param password contraseña de acceso
     * @param saldo saldo inicial de la cuenta
     * @param foto nombre o ruta de la fotografía del usuario
     */
    public Cuenta(String nombre, String numeroCuenta, String telefono, String email, String login, String password, double saldo, String foto) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.telefono = telefono;
        this.email = email;
        this.login = login;
        this.password = password;
        this.saldo = saldo;
        this.foto = foto;
    }

    /**
     * Valida si el usuario y la contraseña ingresados coinciden con los datos
     * registrados en la cuenta.
     *
     * @param usuario nombre de usuario ingresado
     * @param clave contraseña ingresada
     * @return true si los datos coinciden, false en caso contrario
     */
    public boolean validarCuenta(String usuario, String clave) {
        return login.equals(usuario) && password.equals(clave);
    }

    /**
     * Realiza un depósito en la cuenta.
     *
     * La operación solo se realiza si la cantidad ingresada es mayor que cero.
     *
     * @param cantidad cantidad de dinero a depositar
     * @return true si el depósito se realizó correctamente, false si la
     * cantidad no es válida
     */
    public boolean depositar(double cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        saldo += cantidad;
        return true;
    }

    /**
     * Realiza un retiro de la cuenta.
     *
     * La operación solo se realiza si la cantidad es mayor que cero y no supera
     * el saldo disponible.
     *
     * @param cantidad cantidad de dinero a retirar
     * @return true si el retiro se realizó correctamente, false si la cantidad
     * no es válida o no hay saldo suficiente
     */
    public boolean retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }

    /**
     * Obtiene el nombre completo del titular.
     *
     * @return nombre del titular
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el número de cuenta bancaria.
     *
     * @return número de cuenta
     */
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    /**
     * Obtiene el número telefónico del titular.
     *
     * @return teléfono del titular
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene el correo electrónico del titular.
     *
     * @return correo electrónico del titular
     */
    public String getEmail() {
        return email;
    }

    /**
     * Obtiene el nombre de usuario de la cuenta.
     *
     * @return nombre de usuario
     */
    public String getLogin() {
        return login;
    }

    /**
     * Obtiene la contraseña de la cuenta.
     *
     * @return contraseña de acceso
     */
    public String getPassword() {
        return password;
    }

    /**
     * Obtiene el saldo actual de la cuenta.
     *
     * @return saldo disponible
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Obtiene el nombre o ruta de la fotografía del usuario.
     *
     * @return fotografía asociada a la cuenta
     */
    public String getFoto() {
        return foto;
    }
}
