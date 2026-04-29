package controlador;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import red.ClienteUDP;

public class ControladorRegistro {

    @FXML private TextField txtCedula;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCorreo;
    @FXML private CheckBox chkPreferencial;
    @FXML private Label lblEstado;

    private ClienteUDP cliente = new ClienteUDP();

    @FXML
    private void crearUsuario() {
        try {

            String mensaje = "REGISTRAR;" +
                    txtCedula.getText().trim() + ";" +
                    txtNombre.getText().trim() + ";" +
                    txtCorreo.getText().trim() + ";" +
                    "0999999999;" +
                    chkPreferencial.isSelected();

            String respuesta = cliente.enviar(mensaje);
            lblEstado.setText(respuesta);

        } catch (Exception e) {
            e.printStackTrace();
            lblEstado.setText("Error de comunicación");
        }
    }

    @FXML
    private void regresar() {
        try {
            Stage stage = (Stage) txtCedula.getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/inicio.fxml"));
            stage.setScene(new Scene(loader.load()));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}