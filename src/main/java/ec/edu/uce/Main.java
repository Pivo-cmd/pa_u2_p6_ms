package ec.edu.uce;

import java.math.BigDecimal;

import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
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
        private TransferenciaService transSer;
        
        @Inject
        private CuentaBancariaRepository cuentaRepo;

        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            
            
            // CuentaBancaria c1 = new CuentaBancaria();
            // c1.setNumeroCuenta("1020390");
            // c1.setSaldo(new BigDecimal("500"));
            // cuentaRepo.crearCuenta(c1);
            // CuentaBancaria c2 = new CuentaBancaria();
            // c2.setNumeroCuenta("123039123");
            // c2.setSaldo(new BigDecimal("200"));
            // cuentaRepo.crearCuenta(c2);

            transSer.transferir(
                    "1020390",
                    "123039123",
                    new BigDecimal("100"));
            return 0;
        }
    }
}