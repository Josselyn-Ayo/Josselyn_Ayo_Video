package modelo;

public class Tarjeta {

    private String cedula;
    private double saldo;

    public Tarjeta() {}

    public Tarjeta(String cedula, double saldo) {
        this.cedula = cedula;
        this.saldo = saldo;
    }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
}