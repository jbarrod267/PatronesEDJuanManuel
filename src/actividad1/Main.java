package actividad1;
public class Main {
    public static void main(String[] args) {

        ServicioUsuarios usuarios = new ServicioUsuarios();
        ServicioPedidos pedidos = new ServicioPedidos();

        usuarios.ejecutar();
        pedidos.ejecutar();

        Logger.getInstancia().mostrarLogs();
    }
}