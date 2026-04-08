package actividad2;
public class NotificacionFactory {

    public Notificacion crearNotificacion(TipoNotificacion tipo) {

        switch (tipo) {
            case EMAIL:
                return new EmailNotificacion();

            case SMS:
                return new SmsNotificacion();

            case PUSH:
                return new PushNotificacion();

            default:
                throw new IllegalArgumentException("Tipo de notificación no válido");
        }
    }
}