// Login.java - Lógica de validación (Integrante A)
public class Login {

    // Usuarios predefinidos: usuario -> contraseña
    private static final String[][] USUARIOS = {
            { "admin", "admin123" },
            { "juan", "pass456" },
            { "maria", "qwerty" },
    };

    /**
     * Valida si el usuario y contraseña coinciden con los datos predefinidos.
     * 
     * @param usuario  nombre de usuario
     * @param password contraseña
     * @return true si las credenciales son válidas
     */
    public boolean validar(String usuario, String password) {
        if (usuario == null || password == null)
            return false;
        for (String[] par : USUARIOS) {
            if (par[0].equals(usuario) && par[1].equals(password)) {
                return true;
            }
        }
        return false;
    }
}
