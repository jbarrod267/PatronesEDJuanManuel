package actividad1;
import java.util.ArrayList;
import java.util.List;

public class Logger {

    private static Logger instancia;

    private List<String> logs;

    private Logger() {
        logs = new ArrayList<>();
    }

    public static Logger getInstancia() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }

    public void registrar(String mensaje) {
        logs.add("[INFO] " + mensaje);
    }

    public void mostrarLogs() {
        for (String log : logs) {
            System.out.println(log);
        }
    }
}