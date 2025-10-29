package ar.centro8.banco;

public class CuentaConvertibilidad extends CuentaCorriente {
  private float tasaConversion = 1420;
  private double saldoDolar;
  private float montoDolar;
  

  public CuentaConvertibilidad(int numeroCuenta, double saldo, ClienteEmpresa clienteEmpresa,double montoDescubierto) {
    super(numeroCuenta,saldo,clienteEmpresa,montoDescubierto);
    //super llama a los atributos de la clase padre evita reescribir los atributos
  }

  public void setCliente(ClienteEmpresa clienteEmpresa) {
    if (clienteEmpresa instanceof ClienteEmpresa) {
      super.setCliente(clienteEmpresa);
    } else {
      System.out.println("Error, solo los cliente empresa pueden acceder");
    }
  }

  //instanceof es una instancia permite comparar y verificar objetos del mismo tipo o no
  public void depositarDolar(float montoDolar) {
    this.saldoDolar += montoDolar;
  }
//this. se refiere al objeto que se crea

  public void extraerDolar(float montoDolar) {
    if (this.saldoDolar > montoDolar) {
      saldoDolar -= montoDolar;
    } else{
      System.out.println("usted no puede retirar mas dolares no dispone de saldo");
    }
      
  }

  public void getConvertirPesoAdolar(double montoPeso) {
    if (montoPeso>0) {
     saldoDolar += montoPeso / tasaConversion;
    setSaldo(getSaldo() + montoDolar / tasaConversion); 
    }else{
      System.out.println("su saldo en dolares con la extraccion es:");
    }
    

  }

  public void getConvertirDolaraPeso(double montoDolar) {
    saldoDolar -= montoDolar;
    setSaldo(getSaldo() + montoDolar * tasaConversion);
  }

  
}
