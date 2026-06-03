/**
 * Nombre del programa: Ejercicio 4
 * Autor: Diego De La Cruz 
 */


import java.util.Scanner;

// ======================================================
// CLASE CLIENTE
// Representa a un cliente de la tienda.
// Almacena los datos básicos del cliente.
// ======================================================
class Cliente {

    // Atributos privados del cliente
    private int idCliente;
    private String nombre;
    private String telefono;
    private String direccion;

    // Constructor que inicializa los datos del cliente
    public Cliente(int idCliente, String nombre,
                   String telefono, String direccion) {

        this.idCliente = idCliente;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // Métodos GET para obtener los datos del cliente
    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }
}

// ======================================================
// CLASE PRODUCTO
// Representa un producto que vende la tienda.
// Guarda información como nombre, precio y stock.
// ======================================================
class Producto {

    // Atributos privados del producto
    private int idProducto;
    private String nombre;
    private double precio;
    private int stock;

    // Constructor que inicializa los datos del producto
    public Producto(int idProducto, String nombre,
                    double precio, int stock) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos GET para consultar los datos del producto
    public int getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
}

// ======================================================
// CLASE PEDIDO
// Representa un pedido realizado por un cliente.
// Guarda la fecha, cliente asociado y monto total.
// ======================================================
class Pedido {

    // Atributos privados del pedido
    private int idPedido;
    private String fecha;
    private int idCliente;
    private double total;

    // Constructor que inicializa los datos del pedido
    public Pedido(int idPedido, String fecha,
                  int idCliente, double total) {

        this.idPedido = idPedido;
        this.fecha = fecha;
        this.idCliente = idCliente;
        this.total = total;
    }

    // Métodos GET para obtener los datos del pedido
    public int getIdPedido() {
        return idPedido;
    }

    public String getFecha() {
        return fecha;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public double getTotal() {
        return total;
    }
}

// ======================================================
// CAPA DE DATOS DEL CLIENTE (DAO)
// Simula el almacenamiento de clientes.
// ======================================================
class ClienteDAO {

    // Muestra los datos del cliente registrados
    public void guardarCliente(Cliente cliente) {

        System.out.println("\nCliente registrado correctamente");
        System.out.println("ID: " + cliente.getIdCliente());
        System.out.println("Nombre: " + cliente.getNombre());
        System.out.println("Telefono: " + cliente.getTelefono());
        System.out.println("Direccion: " + cliente.getDireccion());
    }
}

// ======================================================
// CAPA DE DATOS DEL PRODUCTO (DAO)
// Simula el almacenamiento de productos.
// ======================================================
class ProductoDAO {

    // Muestra los datos del producto registrados
    public void guardarProducto(Producto producto) {

        System.out.println("\nProducto registrado correctamente");
        System.out.println("ID: " + producto.getIdProducto());
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio: " + producto.getPrecio());
        System.out.println("Stock: " + producto.getStock());
    }
}

// ======================================================
// CAPA DE DATOS DEL PEDIDO (DAO)
// Simula el almacenamiento de pedidos.
// ======================================================
class PedidoDAO {

    // Muestra los datos del pedido registrados
    public void guardarPedido(Pedido pedido) {

        System.out.println("\nPedido registrado correctamente");
        System.out.println("ID Pedido: " + pedido.getIdPedido());
        System.out.println("Fecha: " + pedido.getFecha());
        System.out.println("ID Cliente: " + pedido.getIdCliente());
        System.out.println("Total: " + pedido.getTotal());
    }
}

// ======================================================
// CLASE PRINCIPAL
// Controla la ejecución del programa.
// Solicita datos al usuario y registra clientes,
// productos y pedidos.
// ======================================================
public class Ejercicio_4 {

    public static void main(String[] args) {

        // Objeto Scanner para capturar datos del teclado
        Scanner teclado = new Scanner(System.in);

        // --------------------------------------------------
        // REGISTRO DE CLIENTE
        // Solicita los datos del cliente y crea un objeto
        // Cliente con la información ingresada.
        // --------------------------------------------------
        System.out.println("=== REGISTRO DE CLIENTE ===");

        System.out.print("ID Cliente: ");
        int idCliente = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Telefono: ");
        String telefono = teclado.nextLine();

        System.out.print("Direccion: ");
        String direccion = teclado.nextLine();

        // Crear objeto cliente
        Cliente cliente =
                new Cliente(idCliente,
                            nombre,
                            telefono,
                            direccion);

        // Crear objeto DAO y guardar cliente
        ClienteDAO clienteDAO =
                new ClienteDAO();

        clienteDAO.guardarCliente(cliente);

        // --------------------------------------------------
        // REGISTRO DE PRODUCTO
        // Solicita los datos del producto y crea un objeto
        // Producto con la información ingresada.
        // --------------------------------------------------
        System.out.println("\n=== REGISTRO DE PRODUCTO ===");

        System.out.print("ID Producto: ");
        int idProducto = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Nombre Producto: ");
        String nombreProducto = teclado.nextLine();

        System.out.print("Precio: ");
        double precio = teclado.nextDouble();

        System.out.print("Stock: ");
        int stock = teclado.nextInt();

        // Crear objeto producto
        Producto producto =
                new Producto(idProducto,
                             nombreProducto,
                             precio,
                             stock);

        // Crear objeto DAO y guardar producto
        ProductoDAO productoDAO =
                new ProductoDAO();

        productoDAO.guardarProducto(producto);

        // --------------------------------------------------
        // REGISTRO DE PEDIDO
        // Solicita los datos del pedido y crea un objeto
        // Pedido asociado al cliente registrado.
        // --------------------------------------------------
        System.out.println("\n=== REGISTRO DE PEDIDO ===");

        System.out.print("ID Pedido: ");
        int idPedido = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Fecha: ");
        String fecha = teclado.nextLine();

        System.out.print("Total: ");
        double total = teclado.nextDouble();

        // Crear objeto pedido
        Pedido pedido =
                new Pedido(idPedido,
                           fecha,
                           idCliente,
                           total);

        // Crear objeto DAO y guardar pedido
        PedidoDAO pedidoDAO =
                new PedidoDAO();

        pedidoDAO.guardarPedido(pedido);

        // Mensaje final del sistema
        System.out.println("\n=== PROCESO FINALIZADO ===");

        // Cerrar Scanner para liberar recursos
        teclado.close();
    }
}