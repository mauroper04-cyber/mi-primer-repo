package CuentaBancaria;

public class Cuentabancaria {
    public String titular;
    private double saldo;

    public Cuentabancaria(String titular){
        this.titular =titular;
this.saldo=0.0;
    }

}
public void ingresar(double cantidad) {
    saldo += cantidad;
    System.out.println("Has ingresado: "+cantidad+ "saldo total: "this.saldo);
}
}

