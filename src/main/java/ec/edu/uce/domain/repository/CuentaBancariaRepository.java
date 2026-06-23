package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.CuentaBancaria;

public interface CuentaBancariaRepository {
    public void crearCuenta(CuentaBancaria cuentaBancaria);
    public CuentaBancaria buscar(Integer id);
    public void actualizar(CuentaBancaria cuentaBancaria);
    public CuentaBancaria buscarPorNumeroCuenta(String numCuenta);
}
