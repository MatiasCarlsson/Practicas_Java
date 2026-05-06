package zona_fit;

import zona_fit.data.ClienteDAO;
import zona_fit.dominio.Cliente;

import java.util.List;
import java.util.Scanner;


public class Main {
    static void main() {
        boolean salir = false;
        while (!salir){
            menu();
            salir = ejecutarOpciones();
        }
    }

    private static boolean ejecutarOpciones () {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la opción: ");
        int opcion = sc.nextInt();
        ClienteDAO clienteDAO = new ClienteDAO();
        switch (opcion) {
           case 1 -> listarClientes(clienteDAO);
           case 2 -> {
               System.out.print("Ingrese el ID del cliente a buscar: ");
               int idBuscar = sc.nextInt();
               var clienteBuscar = new Cliente(idBuscar);
               var buscar = clienteDAO.buscarClienteId(clienteBuscar);

               if (buscar) System.out.println("Cliente encontrado = " + clienteBuscar);
               else System.out.println("Error al eliminar cliente");

           } case 3 -> {
               System.out.println("Ingrese el nombre, apellido y membresía del cliente a añadir");
               var nuevoCliente = solicitarDatosCliente();
               var agregado = clienteDAO.agregarCLiente(nuevoCliente);

               if (agregado) System.out.println("Cliente agregado: " + nuevoCliente);
               else System.out.println("No se agrego el cliente: " + nuevoCliente);

           } case 4 -> {
               System.out.println("Modificar cliente");
               System.out.print("Ingrese el ID del cliente a modificar: ");
               int idModificar = sc.nextInt();
               Cliente modificarCliente = solicitarDatosCliente();
               modificarCliente.setId(idModificar);
               var modificado = clienteDAO.modificarCliente(modificarCliente);

               if (modificado) System.out.println("Cliente modificado = " + modificarCliente);
               else System.out.println("No se modifico el cliente " + modificarCliente);

           } case 5 -> {
                System.out.print("Ingrese el ID del cliente a eliminar: ");
                int idELiminar = sc.nextInt();
                var clienteEliminar = new Cliente(idELiminar);
                var eliminado = clienteDAO.eliminarCLiente(clienteEliminar);

                if (eliminado) System.out.println("Cliente eliminado = " + clienteEliminar);
                else System.out.println("Error al eliminar cliente");

           } case 6 -> {
               System.out.println("Regrese pronto");
               return true;

           } default -> System.out.println("Opción invalida, reintente con valores del 1 al 5");
        }
        return false;
    }
    private static void menu() {
        System.out.println("""
                Menú de opciones:\
                
                \t1. Listar clientes\
                
                \t2. Buscar Cliente\
                
                \t3. Agregar cliente\
                
                \t4. Modificar cliente\
                
                \t5. Eliminar cliente\
                
                \t6. Salir
                """);
    }

    private static Cliente solicitarDatosCliente(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre: ");
        String nombreCLiente = sc.nextLine();
        System.out.print("Apellido: ");
        String apellidoCLiente = sc.nextLine();
        System.out.print("Membresía: ");
        int membresiaCliente = sc.nextInt();
        return new Cliente(nombreCLiente, apellidoCLiente, membresiaCliente);
    }

    private static void listarClientes (ClienteDAO clienteDAO){
        System.out.println("Listar clientes");
        List<Cliente> clientes = clienteDAO.listarClientes();
        clientes.forEach(System.out::println);
    }

}
