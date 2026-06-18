package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
        @Inject
        private ClienteService cs;
        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            Cliente c1 = new Cliente();
            c1.setCedula("123456789");
            c1.setNombre("Edardo");
            c1.setApellido("Garcia");

            //Pedidos
            Pedido p1 = new Pedido();
            p1.setTotal(100.0);
            p1.setFecha(LocalDate.of(2000, 10, 2));
            p1.setCliente(c1);
            Pedido p2 = new Pedido();
            p2.setTotal(200.0);
            p2.setFecha(LocalDate.of(2001,10, 5));
            p2.setCliente(c1);
            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p1);
            pedidos.add(p2);

            c1.setPedidos(pedidos);
            cs.guardar(c1);
            return 0;
        }
    }
}