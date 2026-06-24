package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "cuenta_bancaria")
public class CuentaBancaria {
  @Id
    @SequenceGenerator(name = "cuenta_bancaria_id_seq", sequenceName = "cuenta_bancaria_id_seq", allocationSize = 1)
    @GeneratedValue(generator = "cuenta_bancaria_id_seq", strategy = GenerationType.SEQUENCE)
    @Column(name = "cuenta_bancaria_id")
    private Integer id;
    @Column(name = "numero_cuenta")
    private String numeroCuenta;
    @Column(name = "saldo")
    private BigDecimal saldo;

     @OneToMany(mappedBy = "cuentaOrigen", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
     private List<Transferencia> transferenciasRealizadas = new ArrayList<>();
     @OneToMany(mappedBy = "cuentaDestino", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
     private List<Transferencia> transferenciasRecibidas = new ArrayList<>();

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    public BigDecimal getSaldo() {
        return saldo;
    }
    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}
