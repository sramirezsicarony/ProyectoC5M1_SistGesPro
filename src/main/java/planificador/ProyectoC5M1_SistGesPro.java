package planificador;

import java.util.Scanner;

public class ProyectoC5M1_SistGesPro {

    // Variables estáticas del producto
    static String nombreProducto = "N/A";
    static double precioUnitario = 0.0;
    static int cantidadInventario = 0;

    // Scanner estático para usar en todos los métodos
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean seguir = true;

        while (seguir) {
            mostrarMenuPrincipal();
            System.out.print("Ingrese su opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    registrarProducto();
                    break;
                case "2":
                    mostrarInformacionProducto();
                    break;
                case "3":
                    calcularValorTotalInventario();
                    break;
                case "4":
                    mostrarResumenCompletoProducto();
                    break;
                case "5":
                    limpiarDatosProducto();
                    break;
                case "0":
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    seguir = false;
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

            System.out.println(); // línea en blanco para separar iteraciones
        }

        scanner.close();
    }

    // 1. Mostrar Menú Principal
    public static void mostrarMenuPrincipal() {
        System.out.println("--- Sistema de Gestión de Productos ---");
        System.out.println();
        System.out.println("1. Registrar nuevo producto");
        System.out.println("2. Mostrar información del producto actual");
        System.out.println("3. Calcular valor total del inventario");
        System.out.println("4. Mostrar resumen completo del producto");
        System.out.println("5. Limpiar datos del producto actual");
        System.out.println("0. Salir");
    }

    // 2. Registrar la Información de un Producto
    public static void registrarProducto() {
        // Si ya hay un producto, preguntar si se desea sobrescribir
        if (hayProductoRegistrado()) {
            System.out.print("Ya existe un producto registrado. ¿Desea sobrescribir los datos? (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();

            if (!respuesta.equals("s")) {
                System.out.println("Registro cancelado. No se modificaron los datos del producto.");
                return;
            }
        }

        // Solicitar nombre del producto
        String nombre;
        do {
            System.out.print("Ingrese el nombre del producto: ");
            nombre = scanner.nextLine();
            if (!validarNombreProducto(nombre)) {
                System.out.println("Nombre inválido. No puede estar vacío ni contener solo espacios.");
            }
        } while (!validarNombreProducto(nombre));

        // Solicitar precio unitario
        double precio = 0.0;
        boolean precioValido = false;
        do {
            System.out.print("Ingrese el precio unitario (mayor que 0): ");
            String entrada = scanner.nextLine();
            try {
                precio = Double.parseDouble(entrada);
                if (!validarPrecio(precio)) {
                    System.out.println("Precio inválido. Debe ser mayor que 0.");
                } else {
                    precioValido = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Formato inválido. Ingrese un número válido para el precio.");
            }
        } while (!precioValido);

        // Solicitar cantidad en inventario
        int cantidad = 0;
        boolean cantidadValida = false;
        do {
            System.out.print("Ingrese la cantidad en inventario (entero mayor o igual a 0): ");
            String entrada = scanner.nextLine();
            try {
                cantidad = Integer.parseInt(entrada);
                if (!validarCantidad(cantidad)) {
                    System.out.println("Cantidad inválida. Debe ser un entero mayor o igual a 0.");
                } else {
                    cantidadValida = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Formato inválido. Ingrese un número entero válido para la cantidad.");
            }
        } while (!cantidadValida);

        // Asignar a las variables estáticas
        nombreProducto = nombre;
        precioUnitario = precio;
        cantidadInventario = cantidad;

        System.out.println("Producto registrado correctamente.");
    }

    // 3. Mostrar Información del Producto Actual
    public static void mostrarInformacionProducto() {
        if (!hayProductoRegistrado()) {
            System.out.println("No hay datos de producto registrados actualmente.");
            return;
        }

        System.out.println("--- Información del Producto Actual ---");
        System.out.println("Nombre: " + nombreProducto);
        System.out.printf("Precio Unitario: $%,.2f%n", precioUnitario);
        System.out.println("Cantidad en Inventario: " + cantidadInventario);
    }

    // 4. Calcular Valor Total del Inventario
    public static double calcularValorTotalInventario() {
        if (!hayProductoRegistrado()) {
            System.out.println("No hay datos de producto registrados. No es posible calcular el valor total del inventario.");
            return 0.0;
        }

        double valorTotal = precioUnitario * cantidadInventario;
        System.out.printf("Valor total del inventario: $%,.2f%n", valorTotal);
        return valorTotal;
    }

    // 5. Mostrar Resumen Completo del Producto
    public static void mostrarResumenCompletoProducto() {
        if (!hayProductoRegistrado()) {
            System.out.println("No hay datos de producto registrados actualmente.");
            return;
        }

        double valorTotal = precioUnitario * cantidadInventario;
        String estadoStock = obtenerEstadoStock(cantidadInventario);

        System.out.println("--- Resumen del Producto ---");
        System.out.println("Nombre: " + nombreProducto);
        System.out.printf("Precio Unitario: $%,.2f%n", precioUnitario);
        System.out.println("Cantidad en Inventario: " + cantidadInventario);
        System.out.printf("Valor Total en Inventario: $%,.2f%n", valorTotal);
        System.out.println("Estado del Stock: " + estadoStock);
    }

    // 6. Limpiar Datos del Producto Actual
    public static void limpiarDatosProducto() {
        nombreProducto = "N/A";
        precioUnitario = 0.0;
        cantidadInventario = 0;

        System.out.println("Los datos del producto actual han sido borrados exitosamente.");
    }

    // 7. Validar Precio
    public static boolean validarPrecio(double precio) {
        return precio > 0;
    }

    // 8. Validar Cantidad
    public static boolean validarCantidad(int cantidad) {
        return cantidad >= 0;
    }

    // 9. Validar Nombre del Producto
    public static boolean validarNombreProducto(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    // Método auxiliar: comprobar si hay datos reales de producto
    private static boolean hayProductoRegistrado() {
        // Consideramos que no hay producto si está en el estado inicial
        return !(nombreProducto.equals("N/A") && precioUnitario == 0.0 && cantidadInventario == 0);
    }

    // Método auxiliar: determinar estado del stock
    private static String obtenerEstadoStock(int cantidad) {
        if (cantidad < 5) {
            return "Stock bajo";
        } else if (cantidad <= 20) {
            return "Stock suficiente";
        } else {
            return "Stock alto";
        }
    }
}
