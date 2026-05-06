package zona_fit.data;

import zona_fit.dominio.Cliente;

import java.util.List;

public interface IClienteDAO {
    List<Cliente> listarClientes();
    boolean buscarClienteId (Cliente cliente);
    boolean agregarCLiente (Cliente cliente);
    boolean modificarCliente (Cliente cliente);
    boolean eliminarCLiente (Cliente cliente);
}
