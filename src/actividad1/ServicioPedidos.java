package actividad1;
public class ServicioPedidos {

    public void ejecutar() {
        Logger logger = Logger.getInstancia();

        logger.registrar("Pedido creado");
        logger.registrar("Pedido enviado");
    }
}