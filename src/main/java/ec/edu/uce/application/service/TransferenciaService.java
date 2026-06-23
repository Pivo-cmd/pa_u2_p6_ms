package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TransferenciaService {
    @Inject
    private TransferenciaRepository repo;
    @Inject
    private CuentaBancariaRepository cuentaRepo;

    public void agregar(Transferencia transferencia) {
        repo.aregar(transferencia);
    }

    public Transferencia buscar(Integer id) {
        return repo.buscar(id);
    }

    public void transferir(String numorigen,
            String numDestino,
            BigDecimal monto) {
        CuentaBancaria origen = cuentaRepo.buscarPorNumeroCuenta(numorigen);
        CuentaBancaria destino = cuentaRepo.buscarPorNumeroCuenta(numDestino);
        if (origen == null) {
            throw new RuntimeException("La cuenta origen no existe");
        }

        if (destino == null) {
            throw new RuntimeException("La cuenta destino no existe");
        }

        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));

        cuentaRepo.actualizar(origen);
        cuentaRepo.actualizar(destino);

        Transferencia transferencia = new Transferencia();
        transferencia.setCuentaOrigen(origen);
        transferencia.setCuentaDestino(destino);
        transferencia.setMonto(monto);

        repo.aregar(transferencia);

        System.out.println(
                "Se transfirió $" + monto +
                        " de la cuenta " + origen.getNumeroCuenta() +
                        " a la cuenta " + destino.getNumeroCuenta());
    }
}