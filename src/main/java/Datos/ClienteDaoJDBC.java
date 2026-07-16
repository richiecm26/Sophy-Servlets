package Datos;
import Dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaoJDBC {

    private static final String SQL_SELECT =
            "SELECT Cod_cliente, nombre_razon_social, Identificacion_NIT, correo, Telefono, contacto, direccion FROM cliente";

    private static final String SQL_SELECT_BY_ID =
            "SELECT Cod_cliente, nombre_razon_social, Identificacion_NIT, correo, Telefono, contacto, direccion " +
                    "FROM cliente WHERE Cod_cliente = ?";

    private static final String SQL_INSERT =
            "INSERT INTO cliente(nombre_razon_social, Identificacion_NIT, correo, Telefono, contacto, direccion) " +
                    "VALUES(?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE cliente SET nombre_razon_social=?, Identificacion_NIT=?, correo=?, Telefono=?, contacto=?, direccion=? " +
                    "WHERE Cod_cliente=?";

    private static final String SQL_DELETE =
            "DELETE FROM cliente WHERE Cod_cliente = ?";

    private static final String SQL_SEARCH =
            "SELECT * FROM cliente " +
                    "WHERE nombre_razon_social LIKE ? " +
                    "OR Identificacion_NIT LIKE ?";


    // 🔹 LIST ALL
    public List<Cliente> listar() {
        List<Cliente> clientes = new ArrayList<>();;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setCod_cliente(rs.getInt("Cod_cliente"));
                cliente.setNombre_razon_social(rs.getString("nombre_razon_social"));
                cliente.setIdentificacion_NIT(rs.getLong("Identificacion_NIT"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getLong("Telefono"));
                cliente.setContacto(rs.getString("contacto"));
                cliente.setDireccion(rs.getString("direccion"));

                clientes.add(cliente);
            }

        } catch (SQLException e) {
            e.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return clientes;
    }

    //  SEARCH
    public List<Cliente> buscar(String textoBusqueda) {

        List<Cliente> clientes = new ArrayList<>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {

            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SEARCH);

            stmt.setString(1, "%" + textoBusqueda + "%");
            stmt.setString(2, "%" + textoBusqueda + "%");

            rs = stmt.executeQuery();

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setCod_cliente(rs.getInt("Cod_cliente"));
                cliente.setNombre_razon_social(rs.getString("nombre_razon_social"));
                cliente.setIdentificacion_NIT(rs.getLong("Identificacion_NIT"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getLong("Telefono"));
                cliente.setContacto(rs.getString("contacto"));
                cliente.setDireccion(rs.getString("direccion"));

                clientes.add(cliente);
            }

        } catch (SQLException ex) {

            ex.printStackTrace(System.out);

        } finally {

            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return clientes;
    }


    //  FIND BY ID
    public Cliente encontrar(Cliente cliente) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Cliente resultado = null;

        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT_BY_ID);
            stmt.setInt(1, cliente.getCod_cliente());
            rs = stmt.executeQuery();

            if (rs.next()) {
                resultado = new Cliente();
                resultado.setCod_cliente(rs.getInt("Cod_cliente"));
                resultado.setNombre_razon_social(rs.getString("nombre_razon_social"));
                resultado.setIdentificacion_NIT(rs.getLong("Identificacion_NIT"));
                resultado.setCorreo(rs.getString("correo"));
                resultado.setTelefono(rs.getLong("Telefono"));
                resultado.setContacto(rs.getString("contacto"));
                resultado.setDireccion(rs.getString("direccion"));
            }

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return resultado;
    }


    // 🔹 INSERT
    public int insertar(Cliente cliente) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;

        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_INSERT);

            stmt.setString(1, cliente.getNombre_razon_social());
            stmt.setLong(2, cliente.getIdentificacion_NIT());
            stmt.setString(3, cliente.getCorreo());
            stmt.setLong(4, cliente.getTelefono());
            stmt.setString(5, cliente.getContacto());
            stmt.setString(6, cliente.getDireccion());

            rows = stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return rows;
    }


    // 🔹 UPDATE
    public int actualizar(Cliente cliente) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;

        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_UPDATE);

            stmt.setString(1, cliente.getNombre_razon_social());
            stmt.setLong(2, cliente.getIdentificacion_NIT());
            stmt.setString(3, cliente.getCorreo());
            stmt.setLong(4, cliente.getTelefono());
            stmt.setString(5, cliente.getContacto());
            stmt.setString(6, cliente.getDireccion());
            stmt.setInt(7, cliente.getCod_cliente());

            rows = stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return rows;
    }


    // 🔹 DELETE
    public int eliminar(Cliente cliente) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;

        try {
            conn = Conexion.getConnection();
            conn.setAutoCommit(false);

            stmt = conn.prepareStatement(SQL_DELETE);
            stmt.setInt(1, cliente.getCod_cliente());

            rows = stmt.executeUpdate();
            conn.commit();

        } catch (SQLException ex) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException e) {
                e.printStackTrace(System.out);
            }
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return rows;
    }
}