package teoria.bancaenlinea;

/**
 * Clase encargada de administrar las cuentas del sistema bancario.
 *
 * En esta versión, las cuentas se almacenan dentro de un arreglo fijo. La clase
 * permite autenticar usuarios, guardar la cuenta que inició sesión, cerrar la
 * sesión actual y obtener el arreglo completo de cuentas registradas.
 *
 * @author Leonardo
 */
public class Banco {

    /**
     * Arreglo donde se almacenan las cuentas disponibles en el sistema.
     */
    private static Cuenta[] cuentas = new Cuenta[3];

    /**
     * Cuenta que inició sesión actualmente.
     */
    private static Cuenta cuentaActual;

    /**
     * Bloque de inicialización del arreglo de cuentas.
     *
     * Aquí se cargan las cuentas iniciales del sistema con sus datos
     * personales, credenciales de acceso, saldo inicial y fotografía.
     */
    static {
        cuentas[0] = new Cuenta(
                "Juan Pérez",
                "123456789",
                "4491112233",
                "juan@correo.com",
                "juan",
                "1234",
                5000,
                "juan.png"
        );

        cuentas[1] = new Cuenta(
                "María López",
                "987654321",
                "4492223344",
                "maria@correo.com",
                "maria",
                "1234",
                8200,
                "maria.png"
        );

        cuentas[2] = new Cuenta(
                "Carlos García",
                "456789123",
                "4493334455",
                "carlos@correo.com",
                "carlos",
                "1234",
                12000,
                "carlos.png"
        );
    }

    /**
     * Valida las credenciales ingresadas por el usuario.
     *
     * Recorre el arreglo de cuentas y verifica si existe una cuenta cuyo
     * usuario y contraseña coincidan con los datos ingresados. Si la
     * autenticación es correcta, guarda esa cuenta como la cuenta actual.
     *
     * @param usuario nombre de usuario ingresado
     * @param password contraseña ingresada
     * @return la cuenta autenticada si los datos son correctos; null si no
     * existe coincidencia
     */
    public static Cuenta autenticar(String usuario, String password) {
        for (int i = 0; i < cuentas.length; i++) {
            if (cuentas[i].validarCuenta(usuario, password)) {
                cuentaActual = cuentas[i];
                return cuentaActual;
            }
        }
        return null;
    }

    /**
     * Obtiene la cuenta que inició sesión actualmente.
     *
     * @return cuenta actual del sistema
     */
    public static Cuenta getCuentaActual() {
        return cuentaActual;
    }

    /**
     * Cierra la sesión actual.
     *
     * Limpia la referencia de la cuenta activa para indicar que ningún usuario
     * tiene sesión iniciada.
     */
    public static void cerrarSesion() {
        cuentaActual = null;
    }

    /**
     * Obtiene todas las cuentas registradas en el sistema.
     *
     * @return arreglo con las cuentas disponibles
     */
    public static Cuenta[] getCuentas() {
        return cuentas;
    }
}
