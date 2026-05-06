package zona_fit.data;

import zona_fit.database.Conexion;
import zona_fit.dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ClienteDAO implements IClienteDAO {

    @Override
    public List<Cliente> listarClientes()  {
        List<Cliente> clientes = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;

        Connection con = Conexion.getConnection();

        String sql = "SELECT * FROM cliente ORDER BY id";
        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Cliente cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));

                clientes.add(cliente);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al listar clientes " + e);
        }
        finally {
            try {
                con.close();
            } catch (Exception e) {
                throw new RuntimeException("Error al cerrar conexión " +e);
            }
        }

        return clientes;
    }

    @Override
    public boolean buscarClienteId(Cliente cliente) {
        PreparedStatement ps;
        ResultSet rs;
        Connection con = Conexion.getConnection();
        String sql = "SELECT * FROM cliente WHERE id = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            rs = ps.executeQuery();
            if (rs.next()){
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                return true;
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al recuperar cliente por id: " +e);

        } finally {
            try{
                con.close();
            } catch (Exception e) {
                throw new RuntimeException("Error al cerrar la conexión: "+e);
            }
        }


        return false;
    }

    @Override
    public boolean agregarCLiente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = Conexion.getConnection();
        String sql = "INSERT INTO cliente (nombre, apellido, membresia)"
                + " VALUES(?, ?, ?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());

            ps.setString(2, cliente.getApellido());
            ps.setInt(3, cliente.getMembresia());

            ps.execute();
            return true;

        } catch (Exception e ){
            System.out.println("Error al agregar cliente" + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (SQLException e) {
                throw new RuntimeException("Error al cerrar conexión" + e);
            }
        }

        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = Conexion.getConnection();
        String sql = "UPDATE cliente SET nombre=?, apellido=?, membresia=?" + " WHERE id =?";

        try {
            ps= con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setInt(3, cliente.getMembresia());
            ps.setInt(4, cliente.getId());

            ps.execute();

            return true;

        } catch (Exception e) {
            throw new RuntimeException("Error al modificar cliente " + e);
        }finally {
            try {
                con.close();
            } catch (SQLException e) {
                throw new RuntimeException("Erro al cerrar la conexión" + e);
            }
        }

    }

    @Override
    public boolean eliminarCLiente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = Conexion.getConnection();
        String sql = "DELETE FROM cliente WHERE id = ?";

        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            ps.execute();
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);

        } finally {
            try {
                con.close();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

    }

//   public static void main(String[] args) {
//        var clienteDAO = new ClienteDAO();
//
//     var cliente1 = new Cliente(2);
//       System.out.println("Clientes antes de la busqueda: " +cliente1);
//        var encontrado = clienteDAO.buscarClienteId(cliente1);
//        if (encontrado) System.out.println("Cliente encontrado: " +cliente1);
//        else System.out.println("No se encoentro cliente");
//
//        var nuevoCliente = new Cliente("Daniel", "Ortiz", 200);
//        var agregado = clienteDAO.agregarCLiente(nuevoCliente);
//        if (agregado) System.out.println("Ciente agregado: "+ nuevoCliente);
//        else System.out.println("No se agrego el cliente: " + nuevoCliente);
//
       //! Modificar cliente
//       var modificarCleinte = new Cliente(5, "Matias", "Viana Carlsson", 777);
//       var modificado = clienteDAO.modificarCliente(modificarCleinte);
//       if (modificado) System.out.println("Cliente modificado = " + modificarCleinte);
//       else System.out.println("No se modifico el cliente " + modificarCleinte);
//
       //? CLiente a eliminar
//       var clienteEliminar = new Cliente(2);
//       var eliminado = clienteDAO.eliminarCLiente(clienteEliminar);
//       if (eliminado) System.out.println("Cliente eliminado = " + clienteEliminar);
//       else System.out.println("Error al eliminar cliente");
//
//       System.out.println("Listar clientes");
//       var clientes = clienteDAO.listarClientes();
//       clientes.forEach(System.out::println);
//
//   }
}
