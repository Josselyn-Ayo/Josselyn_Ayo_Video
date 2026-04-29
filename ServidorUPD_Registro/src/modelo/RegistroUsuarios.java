package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import servidor.ConexionBD;

public class RegistroUsuarios {

    // 🔹 REGISTRAR
    public String registrarUsuario(Usuario usuario) {

        try (Connection con = ConexionBD.conectar()) {

            PreparedStatement ps = con.prepareStatement(
                    "insert into usuarios (cedula,nombre,correo,telefono,preferencial) values (?, ?, ?, ?, ?)");

            ps.setString(1, usuario.getCedula().trim());
            ps.setString(2, usuario.getNombre().trim());
            ps.setString(3, usuario.getCorreo().trim());
            ps.setString(4, usuario.getTelefono().trim());
            ps.setBoolean(5, usuario.isPreferencial());

            ps.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(
                    "insert into tarjetas (cedula,saldo) values (?,0)");
            ps2.setString(1, usuario.getCedula().trim());
            ps2.executeUpdate();

            return "ok: usuario registrado";

        } catch (Exception e) {
            e.printStackTrace();
            return "error registro";
        }
    }

    // 🔹 BUSCAR
    public Usuario buscarUsuario(String cedula) {

        try (Connection con = ConexionBD.conectar()) {

            PreparedStatement ps = con.prepareStatement(
                    "select u.cedula,u.nombre,u.correo,u.telefono,u.preferencial,t.saldo " +
                            "from usuarios u join tarjetas t on u.cedula=t.cedula where u.cedula=?");

            ps.setString(1, cedula.trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Usuario u = new Usuario();

                u.setCedula(rs.getString(1));
                u.setNombre(rs.getString(2));
                u.setCorreo(rs.getString(3));
                u.setTelefono(rs.getString(4));
                u.setPreferencial(rs.getBoolean(5));
                u.setSaldo(rs.getDouble(6));

                return u;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}