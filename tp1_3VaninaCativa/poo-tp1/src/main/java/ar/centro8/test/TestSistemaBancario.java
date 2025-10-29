package ar.centro8.test;

import ar.centro8.banco.CajaDeAhorro;
import ar.centro8.banco.ClienteEmpresa;
import ar.centro8.banco.ClienteIndividual;
import ar.centro8.banco.CuentaConvertibilidad;
import ar.centro8.banco.CuentaCorriente;

public class TestSistemaBancario {
    public static void main(String[] args) {
        System.out.println("Test sistema bancario");

        System.out.println("Cliente Individual");

        ClienteIndividual clienteIndividual1 = new ClienteIndividual(1, "Tilo", "Wolf", "2300000");
        System.out.println(clienteIndividual1);

        System.out.println("cliente empresa");

        ClienteEmpresa clienteEmpresa1 = new ClienteEmpresa(5, "Lacrimosa", "309999955");
        System.out.println(clienteEmpresa1);

        CajaDeAhorro cajaDeAhorro1 = new CajaDeAhorro(9, 70000, clienteEmpresa1);
        System.out.println(cajaDeAhorro1);
        cajaDeAhorro1.depositarEfectivo(10000);
        System.out.println(cajaDeAhorro1.getSaldo());
        cajaDeAhorro1.extraerEfectivo(1000);
        System.out.println(cajaDeAhorro1.getSaldo());
        System.out.println(cajaDeAhorro1.getCobrarInteres());
        CuentaCorriente cuentaCorriente1 = new CuentaCorriente(1, 100000, clienteEmpresa1, 0);
        System.out.println(cuentaCorriente1);
        cuentaCorriente1.depositarEfectivo(10000);
        System.out.println(cuentaCorriente1.getSaldo());

        cuentaCorriente1.extraerEfectivo(1000);
        System.out.println(cuentaCorriente1.getSaldo());

        CuentaConvertibilidad cuentaConvertibilidad1= new CuentaConvertibilidad(100, 100000, clienteEmpresa1, 500);
        System.out.println(cuentaConvertibilidad1);
        
        cuentaConvertibilidad1.depositarDolar(1000);
        System.out.println("usted deposito "+cuentaConvertibilidad1.getSaldo());

        cuentaConvertibilidad1.getConvertirDolaraPeso(1000);
        System.out.println("sus dolares equivalen a "+ cuentaConvertibilidad1.getSaldo());

        cuentaConvertibilidad1.extraerDolar(5000);
        System.out.println(cuentaConvertibilidad1.getSaldo());
    }  



}
