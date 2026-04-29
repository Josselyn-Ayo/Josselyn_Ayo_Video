package controlador;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ControladorInicio {

    @FXML private TextField txtCedula;

    @FXML
    private void buscarUsuario() throws Exception {

        String cedula = txtCedula.getText().trim();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/cliente.fxml"));
        Scene scene = new Scene(loader.load());

        // 🔥 PASAR LA CÉDULA AL SIGUIENTE CONTROLADOR
        ControladorCliente controller = loader.getController();
        controller.setCedula(cedula);

        Stage stage = (Stage) txtCedula.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void registrarUsuario() throws Exception {

        Stage stage = (Stage) txtCedula.getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/registro.fxml"));
        stage.setScene(new Scene(loader.load()));
        stage.show();
    }
}