package servidor;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.sql.*;

public class ServidorUDP {

    public void iniciar(int puerto) throws Exception {

        DatagramSocket socket = new DatagramSocket(puerto);
        System.out.println("✅ Servidor activo en puerto " + puerto);

        while (true) {

            byte[] buffer = new byte[1024];
            DatagramPacket entrada = new DatagramPacket(buffer, buffer.length);
            socket.receive(entrada);

            String mensaje = new String(entrada.getData(), 0, entrada.getLength()).trim();
            System.out.println(" RECIBIDO: " + mensaje);

            String[] p = mensaje.split(";");

            String respuesta = "error";

            try {

                switch (p[0].toUpperCase()) {

                    case "REGISTRAR":
                        respuesta = registrar(p);
                        break;

                    case "RECARGAR":
                        respuesta = recargar(p[1]);
                        break;

                    case "PAGAR":
                        respuesta = pagar(p[1]);
                        break;

                    case "CONSULTAR":
                        respuesta = consultar(p[1]);
                        break;
                }

            } catch (Exception e) {
                e.printStackTrace();
                respuesta = "error";
            }

            DatagramPacket salida = new DatagramPacket(
                    respuesta.getBytes(),
                    respuesta.length(),
                    entrada.getAddress(),
                    entrada.getPort()
            );

            socket.send(salida);
        }
    }

    // 🔹 REGISTRAR
    private String registrar(String[] p) {
        try (Connection con = ConexionBD.conectar()) {

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO usuarios VALUES (?,?,?,?,?)");

            ps.setString(1, p[1]); // cedula
            ps.setString(2, p[2]); // nombre
            ps.setString(3, p[3]); // correo
            ps.setString(4, p[4]); // telefono
            ps.setBoolean(5, Boolean.parseBoolean(p[5])); // preferencial

            ps.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(
                    "INSERT INTO tarjetas VALUES (?,0)");
            ps2.setString(1, p[1]);
            ps2.executeUpdate();

            return "ok";

        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    // 🔹 RECARGAR
    private String recargar(String cedula) {
        try (Connection con = ConexionBD.conectar()) {

            double monto = 5.0;

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE tarjetas SET saldo = saldo + ? WHERE cedula=?");
            ps.setDouble(1, monto);
            ps.setString(2, cedula);
            ps.executeUpdate();

            // GUARDAR MOVIMIENTO
            PreparedStatement mov = con.prepareStatement(
                    "INSERT INTO movimientos (cedula,tipo,monto) VALUES (?,?,?)");
            mov.setString(1, cedula);
            mov.setString(2, "recarga");
            mov.setDouble(3, monto);
            mov.executeUpdate();

            return "ok";

        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    //  PAGAR
    private String pagar(String cedula) {
        try (Connection con = ConexionBD.conectar()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT saldo FROM tarjetas WHERE cedula=?");
            ps.setString(1, cedula);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) return "error";

            double saldo = rs.getDouble(1);
            double costo = 0.30;

            if (saldo < costo) return "sin saldo";

            PreparedStatement upd = con.prepareStatement(
                    "UPDATE tarjetas SET saldo = saldo - ? WHERE cedula=?");
            upd.setDouble(1, costo);
            upd.setString(2, cedula);
            upd.executeUpdate();

            //  GUARDAR MOVIMIENTO
            PreparedStatement mov = con.prepareStatement(
                    "INSERT INTO movimientos (cedula,tipo,monto) VALUES (?,?,?)");
            mov.setString(1, cedula);
            mov.setString(2, "pago");
            mov.setDouble(3, costo);
            mov.executeUpdate();

            return "ok";

        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    //  CONSULTAR
    private String consultar(String cedula) {
        try (Connection con = ConexionBD.conectar()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT u.cedula, u.nombre, u.correo, u.telefono, u.preferencial, t.saldo " +
                            "FROM usuarios u JOIN tarjetas t ON u.cedula=t.cedula WHERE u.cedula=?"
            );

            ps.setString(1, cedula);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return "ok;" +
                        rs.getString(1) + ";" +   // cedula
                        rs.getString(2) + ";" +   // nombre
                        rs.getString(3) + ";" +   // correo
                        rs.getString(4) + ";" +   // telefono
                        rs.getBoolean(5) + ";" +  // preferencial
                        rs.getDouble(6);          // saldo
            }

            return "error";

        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }
}