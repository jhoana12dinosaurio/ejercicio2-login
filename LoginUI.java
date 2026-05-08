
// LoginUI.java - Interfaz gráfica con JOptionPane (Integrante B)
import javax.swing.*;

public class LoginUI {

    public static void main(String[] args) {
        Login login = new Login();
        int intentos = 3;

        while (intentos > 0) {
            // Pedir usuario
            String usuario = JOptionPane.showInputDialog(
                    null,
                    "Ingrese su usuario:",
                    "Sistema de Login",
                    JOptionPane.PLAIN_MESSAGE);

            if (usuario == null) {
                JOptionPane.showMessageDialog(null, "Aplicación cancelada.");
                return;
            }

            // Pedir contraseña
            JPasswordField passwordField = new JPasswordField(20);
            int opcion = JOptionPane.showConfirmDialog(
                    null,
                    passwordField,
                    "Ingrese su contraseña:",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (opcion != JOptionPane.OK_OPTION) {
                JOptionPane.showMessageDialog(null, "Aplicación cancelada.");
                return;
            }

            String password = new String(passwordField.getPassword());

            if (login.validar(usuario, password)) {
                JOptionPane.showMessageDialog(
                        null,
                        "¡Bienvenido, " + usuario + "!",
                        "Acceso concedido",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            } else {
                intentos--;
                if (intentos > 0) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Credenciales incorrectas. Intentos restantes: " + intentos,
                            "Acceso denegado",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Demasiados intentos fallidos. Aplicación bloqueada.",
                            "Acceso denegado",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}
