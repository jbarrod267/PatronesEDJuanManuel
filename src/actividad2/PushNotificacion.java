package actividad2;
public class PushNotificacion implements Notificacion {

    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando PUSH: " + mensaje);
    }
}