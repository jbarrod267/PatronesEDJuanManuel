package actividad1;
public class ServicioUsuarios {

    public void ejecutar() {
        Logger logger = Logger.getInstancia();

        logger.registrar("Usuario creado");
        logger.registrar("Usuario eliminado");
    }
}