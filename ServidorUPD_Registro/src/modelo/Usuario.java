package modelo;

public class Usuario {

    private String cedula;
    private String nombre;
    private String correo;
    private String telefono;
    private boolean preferencial;
    private double saldo;

    // constructor vacío (IMPORTANTE)
    public Usuario() {}

    // constructor completo
    public Usuario(String cedula, String nombre, String correo,
                   String telefono, boolean preferencial) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.preferencial = preferencial;
    }

    // getters
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public boolean isPreferencial() { return preferencial; }
    public double getSaldo() { return saldo; }

    // setters
    public void setCedula(String cedula) { this.cedula = cedula; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setPreferencial(boolean preferencial) { this.preferencial = preferencial; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
}