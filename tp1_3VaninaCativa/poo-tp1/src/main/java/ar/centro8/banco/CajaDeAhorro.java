package ar.centro8.banco;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class CajaDeAhorro extends Cuenta {

    public CajaDeAhorro(int numeroCuenta, double saldo, Cliente clienteAsociado) {
        super(numeroCuenta, saldo, clienteAsociado);

    }

    public void getCobrarInteres(double tazaInteres) {
        tazaInteres = 7;
        setSaldo(getSaldo() + getSaldo() * tazaInteres);
    }

}
