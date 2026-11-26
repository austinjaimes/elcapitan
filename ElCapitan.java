
import java.util.Scanner;

public class ElCapitan {

    static Scanner sc = new Scanner(System.in);

    // DATOS DEL ACCESO
    static final String USUARIO = "admin";
    static final String PASSWORD = "1234";

    // DATOS DEL SISTEMA
    static final int TOTAL_MESAS = 6;
    static final int MAX_PLATILLOS = 100;
    static final int MAX_PRODUCTOS_COMANDA = 100;

    static final double IVA = 0.16;

    // DATOS DE LOS PLATILLOS
    static String[] claves = new String[MAX_PLATILLOS];
    static String[] nombres = new String[MAX_PLATILLOS];
    static String[] tipos = new String[MAX_PLATILLOS];
    static double[] precios = new double[MAX_PLATILLOS];
    static boolean[] disponibles = new boolean[MAX_PLATILLOS];

    static int totalPlatillos = 0;

    // DATOS DE LAS MESAS
    static boolean[] ocupadas = new boolean[TOTAL_MESAS];
    static String[] meseros = new String[TOTAL_MESAS];
    static int[] personas = new int[TOTAL_MESAS];

    // DATOS DE LAS COMANDAS
    static int[][] productosMesa =
            new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];

    static int[][] cantidades =
            new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];

    static double[][] preciosComanda =
            new double[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];

    static int[] totalProductosMesa = new int[TOTAL_MESAS];

    // ESTADISTICAS
    static int cuentasCerradas = 0;
    static double ventasTotales = 0;
    static double propinasTotales = 0;

    public static void main(String[] args) {

        cargarPlatillos();

        System.out.println("==================================");
        System.out.println("       RESTAURANTE EL CAPITAN");
        System.out.println("==================================");

        if (iniciarSesion()) {

            int opcion;

            do {
                System.out.println("\n========== MENU PRINCIPAL ==========");
                System.out.println("1. Consultar menu");
                System.out.println("2. Gestionar platillos");
                System.out.println("3. Consultar mesas");
                System.out.println("4. Registrar comanda");
                System.out.println("5. Cerrar cuenta");
                System.out.println("6. Salir");
                System.out.print("Selecciona una opcion: ");

                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1:
                        mostrarMenu();
                        break;

                    case 2:
                        gestionarPlatillos();
                        break;

                    case 3:
                        consultarMesas();
                        break;

                    case 4:
                        registrarComanda();
                        break;

                    case 5:
                        cerrarCuenta();
                        break;

                    case 6:
                        salirSistema();
                        break;

                    default:
                        System.out.println("Opcion incorrecta.");
                }

            } while (opcion != 6);

        } else {
            System.out.println("No se pudo ingresar al sistema.");
        }
    }

    // INICIO DE SESION

    public static boolean iniciarSesion() {

        int intentos = 3;

        while (intentos > 0) {

            System.out.print("\nUsuario: ");
            String usuario = sc.nextLine();

            System.out.print("Contrasena: ");
            String password = sc.nextLine();

            if (usuario.equals(USUARIO)
                    && password.equals(PASSWORD)) {

                System.out.println("\nAcceso correcto. Bienvenido.");
                return true;

            } else {

                intentos--;

                System.out.println("Datos incorrectos.");
                System.out.println("Intentos restantes: " + intentos);
            }
        }

        return false;
    }

    // PLATILLOS DE EJEMPLO

    public static void cargarPlatillos() {

        agregarInicial("ENTR000001", "Papas fritas",
                "Entradas", 55);

        agregarInicial("ENTR000002", "Alitas",
                "Entradas", 95);

        agregarInicial("PLAT000001", "Hamburguesa",
                "Platos fuertes", 120);

        agregarInicial("PLAT000002", "Pizza",
                "Platos fuertes", 150);

        agregarInicial("BEBI000001", "Refresco",
                "Bebidas", 30);

        agregarInicial("BEBI000002", "Agua",
                "Bebidas", 20);

        agregarInicial("POST000001", "Pastel",
                "Postres", 60);
    }

    public static void agregarInicial(String clave,
                                      String nombre,
                                      String tipo,
                                      double precio) {

        claves[totalPlatillos] = clave;
        nombres[totalPlatillos] = nombre;
        tipos[totalPlatillos] = tipo;
        precios[totalPlatillos] = precio;
        disponibles[totalPlatillos] = true;

        totalPlatillos++;
    }

    // GESTION DE PLATILLOS

    public static void gestionarPlatillos() {

        int opcion;

        do {
            System.out.println("\n======= GESTION DE PLATILLOS =======");
            System.out.println("1. Registrar platillo");
            System.out.println("2. Cambiar disponibilidad");
            System.out.println("3. Consultar todos los platillos");
            System.out.println("4. Regresar");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    registrarPlatillo();
                    break;

                case 2:
                    cambiarDisponibilidad();
                    break;

                case 3:
                    mostrarMenu();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 4);
    }

    public static void registrarPlatillo() {

        if (totalPlatillos >= MAX_PLATILLOS) {
            System.out.println("No hay espacio para mas platillos.");
            return;
        }

        String clave;

        System.out.print("\nClave de 10 caracteres: ");
        clave = sc.nextLine();

        if (!validarClave(clave)) {
            System.out.println("La clave debe tener exactamente 10 caracteres alfanumericos.");
            return;
        }

        if (buscarClave(clave) != -1) {
            System.out.println("Esa clave ya esta registrada.");
            return;
        }

        System.out.print("Nombre del platillo: ");
        String nombre = sc.nextLine();

        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        System.out.println("\nTipo de platillo:");
        System.out.println("1. Entradas");
        System.out.println("2. Platos fuertes");
        System.out.println("3. Bebidas");
        System.out.println("4. Postres");
        System.out.print("Selecciona: ");

        int opcion = sc.nextInt();
        sc.nextLine();

        String tipo;

        switch (opcion) {

            case 1:
                tipo = "Entradas";
                break;

            case 2:
                tipo = "Platos fuertes";
                break;

            case 3:
                tipo = "Bebidas";
                break;

            case 4:
                tipo = "Postres";
                break;

            default:
                System.out.println("Tipo incorrecto.");
                return;
        }

        System.out.print("Precio: $");
        double precio = sc.nextDouble();
        sc.nextLine();

        if (precio <= 0) {
            System.out.println("El precio debe ser mayor a cero.");
            return;
        }

        agregarInicial(clave, nombre, tipo, precio);

        System.out.println("Platillo registrado correctamente.");
    }

    public static boolean validarClave(String clave) {

        if (clave.length() != 10) {
            return false;
        }

        for (int i = 0; i < clave.length(); i++) {

            char letra = clave.charAt(i);

            boolean esNumero = letra >= '0' && letra <= '9';

            boolean esMayuscula = letra >= 'A' && letra <= 'Z';

            boolean esMinuscula = letra >= 'a' && letra <= 'z';

            if (!esNumero && !esMayuscula && !esMinuscula) {
                return false;
            }
        }

        return true;
    }

    public static int buscarClave(String clave) {

        for (int i = 0; i < totalPlatillos; i++) {

            if (claves[i].equalsIgnoreCase(clave)) {
                return i;
            }
        }

        return -1;
    }

    public static void cambiarDisponibilidad() {

        System.out.print("\nClave del platillo: ");
        String clave = sc.nextLine();

        int posicion = buscarClave(clave);

        if (posicion == -1) {
            System.out.println("Platillo no encontrado.");
            return;
        }

        System.out.println("Platillo: " + nombres[posicion]);

        if (disponibles[posicion]) {

            disponibles[posicion] = false;
            System.out.println("El platillo ahora esta AGOTADO.");

        } else {

            disponibles[posicion] = true;
            System.out.println("El platillo ahora esta DISPONIBLE.");
        }
    }

    // MOSTRAR MENU POR CATEGORIAS

    public static void mostrarMenu() {

        System.out.println("\n=========== MENU EL CAPITAN ===========");

        String[] categorias = {
            "Entradas",
            "Platos fuertes",
            "Bebidas",
            "Postres"
        };

        for (int c = 0; c < categorias.length; c++) {

            System.out.println("\n--- " + categorias[c] + " ---");

            for (int i = 0; i < totalPlatillos; i++) {

                if (tipos[i].equals(categorias[c])) {

                    System.out.print(claves[i] + " | ");
                    System.out.print(nombres[i] + " | ");
                    System.out.print("$" + precios[i] + " | ");

                    if (disponibles[i]) {
                        System.out.println("Disponible");
                    } else {
                        System.out.println("AGOTADO");
                    }
                }
            }
        }
    }

    // CONSULTAR MESAS

    public static void consultarMesas() {

        System.out.println("\n=========== ESTADO DE MESAS ===========");

        for (int i = 0; i < TOTAL_MESAS; i++) {

            System.out.println("\nMesa " + (i + 1));

            if (!ocupadas[i]) {

                System.out.println("Estado: LIBRE");

            } else {

                System.out.println("Estado: OCUPADA");
                System.out.println("Mesero: " + meseros[i]);
                System.out.println("Personas: " + personas[i]);

                System.out.println("Productos solicitados:");

                for (int j = 0; j < totalProductosMesa[i]; j++) {

                    int producto = productosMesa[i][j];

                    System.out.println(
                        nombres[producto] + " x"
                        + cantidades[i][j]
                        + " = $"
                        + (preciosComanda[i][j] * cantidades[i][j])
                    );
                }

                System.out.println("Total actual: $" +
                        calcularSubtotal(i));
            }
        }
    }

    // REGISTRAR COMANDA

    public static void registrarComanda() {

        consultarMesas();

        System.out.print("\nSelecciona una mesa (1-6): ");
        int mesa = sc.nextInt();
        sc.nextLine();

        if (mesa < 1 || mesa > TOTAL_MESAS) {
            System.out.println("Mesa incorrecta.");
            return;
        }

        int indice = mesa - 1;

        if (!ocupadas[indice]) {

            System.out.println("\nMesa disponible.");

            System.out.print("Nombre del mesero: ");
            meseros[indice] = sc.nextLine();

            System.out.print("Cantidad de personas (1-8): ");
            personas[indice] = sc.nextInt();
            sc.nextLine();

            if (personas[indice] < 1 || personas[indice] > 8) {

                System.out.println("Cantidad de personas incorrecta.");
                return;
            }

            ocupadas[indice] = true;
            totalProductosMesa[indice] = 0;

        } else {

            System.out.println("Agregando productos a la cuenta existente.");
        }

        int opcion = 1;

        while (opcion != 0) {

            mostrarMenu();

            System.out.print("\nClave del producto (0 para terminar): ");
            String clave = sc.nextLine();

            if (clave.equals("0")) {
                break;
            }

            int producto = buscarClave(clave);

            if (producto == -1) {
                System.out.println("Clave no encontrada.");
                continue;
            }

            if (!disponibles[producto]) {
                System.out.println("El producto esta agotado.");
                continue;
            }

            if (totalProductosMesa[indice] >= MAX_PRODUCTOS_COMANDA) {
                System.out.println("La comanda esta llena.");
                break;
            }

            System.out.print("Cantidad: ");
            int cantidad = sc.nextInt();
            sc.nextLine();

            if (cantidad <= 0) {
                System.out.println("Cantidad incorrecta.");
                continue;
            }

            int posicion = totalProductosMesa[indice];

            productosMesa[indice][posicion] = producto;
            cantidades[indice][posicion] = cantidad;
            preciosComanda[indice][posicion] = precios[producto];

            totalProductosMesa[indice]++;

            System.out.println("Producto agregado correctamente.");
            System.out.println("Total actual: $" +
                    calcularSubtotal(indice));

            System.out.print("Agregar otro producto? (1=Si, 0=No): ");
            opcion = sc.nextInt();
            sc.nextLine();
        }
    }

    // CALCULAR SUBTOTAL

    public static double calcularSubtotal(int mesa) {

        double subtotal = 0;

        for (int i = 0; i < totalProductosMesa[mesa]; i++) {

            subtotal += preciosComanda[mesa][i]
                    * cantidades[mesa][i];
        }

        return subtotal;
    }

    // CERRAR CUENTA

    public static void cerrarCuenta() {

        consultarMesas();

        System.out.print("\nNumero de mesa a cerrar (1-6): ");
        int mesa = sc.nextInt();
        sc.nextLine();

        if (mesa < 1 || mesa > TOTAL_MESAS) {
            System.out.println("Mesa incorrecta.");
            return;
        }

        int indice = mesa - 1;

        if (!ocupadas[indice]) {
            System.out.println("La mesa esta libre.");
            return;
        }

        if (totalProductosMesa[indice] == 0) {
            System.out.println("La mesa no tiene productos registrados.");
            return;
        }

        double subtotal = calcularSubtotal(indice);

        double impuesto = subtotal * IVA;

        System.out.println("\n======= CIERRE DE CUENTA =======");
        System.out.println("Mesa: " + mesa);
        System.out.println("Mesero: " + meseros[indice]);

        System.out.println("\nProductos:");

        for (int i = 0; i < totalProductosMesa[indice]; i++) {

            int producto = productosMesa[indice][i];

            double importe = preciosComanda[indice][i]
                    * cantidades[indice][i];

            System.out.println(nombres[producto]
                    + " x" + cantidades[indice][i]
                    + " = $" + importe);
        }

        System.out.println("\nSubtotal: $" + subtotal);
        System.out.println("IVA (16%): $" + impuesto);

        System.out.println("\nPropina sugerida (10%): $"
                + (subtotal * 0.10));

        System.out.print("Porcentaje de propina (0-30): ");
        double porcentaje = sc.nextDouble();
        sc.nextLine();

        if (porcentaje < 0 || porcentaje > 30) {

            System.out.println("Porcentaje incorrecto.");
            return;
        }

        double propina = subtotal * (porcentaje / 100);

        double total = subtotal + impuesto + propina;

        System.out.println("\n========== TICKET ==========");
        System.out.println("RESTAURANTE EL CAPITAN");
        System.out.println("Mesa: " + mesa);
        System.out.println("Mesero: " + meseros[indice]);

        System.out.println("\nSubtotal: $" + subtotal);
        System.out.println("IVA: $" + impuesto);
        System.out.println("Propina (" + porcentaje + "%): $" + propina);
        System.out.println("----------------------------");
        System.out.println("TOTAL: $" + total);

        System.out.println("\nPersonas: " + personas[indice]);
        System.out.println("Total por persona: $"
                + (total / personas[indice]));

        System.out.println("============================");

        System.out.println("Confirmar cierre de cuenta? (1=Si, 2=No): ");
        int confirmar = sc.nextInt();
        sc.nextLine();

        if (confirmar == 1) {

            ventasTotales += subtotal + impuesto;
            propinasTotales += propina;
            cuentasCerradas++;

            ocupadas[indice] = false;
            meseros[indice] = "";
            personas[indice] = 0;
            totalProductosMesa[indice] = 0;

            System.out.println("Cuenta cerrada correctamente.");
            System.out.println("Mesa disponible.");

        } else {

            System.out.println("Se cancelo el cierre.");
        }
    }

    // SALIR Y MOSTRAR ESTADISTICAS

    public static void salirSistema() {

        System.out.print("\nDeseas salir del sistema? (1=Si, 2=No): ");
        int confirmar = sc.nextInt();
        sc.nextLine();

        if (confirmar == 1) {

            System.out.println("\n======= ESTADISTICAS =======");

            System.out.println("Cuentas cerradas: "
                    + cuentasCerradas);

            System.out.println("Ventas totales: $"
                    + ventasTotales);

            System.out.println("Propinas recibidas: $"
                    + propinasTotales);

            System.out.println("============================");

            System.out.println("Gracias por utilizar El Capitan.");

        } else {

            System.out.println("Regresando al menu principal.");
        }
    }
}
