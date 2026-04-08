package actividad3;
public class Main {
    public static void main(String[] args) {

        Pedido pedidoBasico = new Pedido.Builder("Juan", "Calle Real 5")
                .build();

        Pedido pedidoCompleto = new Pedido.Builder("Ana", "Av. Andalucía 10")
                .setTelefono("123456789")
                .setEmail("ana@email.com")
                .setObservaciones("Entregar por la tarde")
                .build();

        System.out.println(pedidoBasico);
        System.out.println(pedidoCompleto);
    }
}