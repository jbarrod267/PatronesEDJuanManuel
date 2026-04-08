package actividad2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NotificacionFactory factory = new NotificacionFactory();

        System.out.println("Seleccione tipo de notificación: EMAIL, SMS, PUSH");
        String tipoUsuario = sc.nextLine().toUpperCase();

        TipoNotificacion tipo = TipoNotificacion.valueOf(tipoUsuario);

        Notificacion notificacion = factory.crearNotificacion(tipo);

        System.out.println("Introduce el mensaje:");
        String mensaje = sc.nextLine();

        notificacion.enviar(mensaje);

        sc.close();
    }
}