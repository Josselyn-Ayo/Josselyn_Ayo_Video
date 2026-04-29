package controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import red.ClienteUDP;

public class ControladorCliente {

    @FXML private Label lblCedula;
    @FXML private Label lblNombre;
    @FXML private Label lblCorreo;
    @FXML private Label lblPreferencial;
    @FXML private Label lblSaldo;

    private ClienteUDP cliente = new ClienteUDP();
    private String cedula;

    public void setCedula(String cedula) {
        this.cedula = cedula;
        consultar();
    }

    // 🔹 RECARGAR
    @FXML
    private void recargar() {
        try {
            String r = cliente.enviar("RECARGAR;" + cedula);
            if (r.startsWith("ok")) consultar();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 PAGAR
    @FXML
    private void pagar() {
        try {
            String r = cliente.enviar("PAGAR;" + cedula);
            if (r.startsWith("ok")) consultar();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 CONSULTAR TODO
    private void consultar() {
        try {
            String r = cliente.enviar("CONSULTAR;" + cedula);

            System.out.println("CONSULTAR -> " + r);

            if (r.startsWith("ok")) {

                String[] p = r.split(";");

                lblCedula.setText("🪪 Cédula: " + p[1]);
                lblNombre.setText("👤 Nombre: " + p[2]);
                lblCorreo.setText("📧 Correo: " + p[3]);
                lblPreferencial.setText("⭐ Preferencial: " + (p[5].equals("true") ? "Sí" : "No"));
                lblSaldo.setText("💰 Saldo: $" + p[6] + " USD");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}