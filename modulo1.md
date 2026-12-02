
import java.util.Scanner;

public class ElCapitan {

    static Scanner sc = new Scanner(System.in);

    // DATOS DEL ACCESO
    static final String USUARIO = "admin";
    static final String PASSWORD = "1234";

    public static void main(String[] args) {

        String usuario;
        String password;

        int intentos = 0;
        boolean acceso = false;

        System.out.println("================================");
        System.out.println("       RESTAURANTE EL CAPITAN");
        System.out.println("================================");

        // INICIO DE SESION
        while (intentos < 3 && acceso == false) {

            System.out.print("\nIngrese su usuario: ");
            usuario = sc.nextLine();

            System.out.print("Ingrese su contraseña: ");
            password = sc.nextLine();

            if (usuario.equals(USUARIO) && password.equals(PASSWORD)) {

                acceso = true;

                System.out.println("\n¡Inicio de sesion exitoso!");
                System.out.println("Bienvenido al sistema.");

            } else {

                intentos++;

                System.out.println("\nUsuario o contraseña incorrectos.");
                System.out.println("Intentos restantes: " + (3 - intentos));

            }
        }

        if (acceso == false) {
            System.out.println("\nAcceso bloqueado.");
            System.out.println("Se agotaron los 3 intentos.");
        }

        sc.close();
    }
}
