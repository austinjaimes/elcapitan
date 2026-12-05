
import java.util.Scanner;

public class ElCapitan {

    static Scanner teclado = new Scanner(System.in);

    // DATOS DE ACCESO
    static final String USUARIO = "admin";
    static final String PASSWORD = "1234";

    // MODULO 2: GESTION DE PLATILLOS
    static final int MAX_PLATILLOS = 50;

    static String[] claves = new String[MAX_PLATILLOS];
    static String[] nombres = new String[MAX_PLATILLOS];
    static String[] tipos = new String[MAX_PLATILLOS];
    static double[] precios = new double[MAX_PLATILLOS];
    static boolean[] disponibles = new boolean[MAX_PLATILLOS];

    static int totalPlatillos = 0;

    // MODULO 4: GESTION DE MESAS
    static final int TOTAL_MESAS = 6;
    static final int MAX_PERSONAS = 8;

    static boolean[] mesasOcupadas = new boolean[TOTAL_MESAS];
    static String[] meseros = new String[TOTAL_MESAS];
    static int[] personasMesa = new int[TOTAL_MESAS];

    // MODULO 5: REGISTRO DE COMANDAS
    static final int MAX_PRODUCTOS_COMANDA = 20;

    static int[][] productosMesa =
        new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];

    static int[][] cantidadesMesa =
        new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];

    static double[][] preciosComanda =
        new double[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];

    static int[] totalProductosMesa = new int[TOTAL_MESAS];

    // MODULO 7: ESTADISTICAS
    static int cuentasCerradas = 0;
    static double ventasTotales = 0;
    static double propinasTotales = 0;


    // MODULO 1: INICIO DE SESION
    public static void main(String[] args) {

        int intentos = 0;
        boolean acceso = false;

        while (intentos < 3 && acceso == false) {

            System.out.println("\n===== EL CAPITAN =====");
            System.out.print("Usuario: ");
            String usuario = teclado.nextLine();

            System.out.print("Contrasena: ");
            String password = teclado.nextLine();

            if (usuario.equals(USUARIO) &&
                password.equals(PASSWORD)) {

                acceso = true;
                System.out.println("\nAcceso correcto.");

            } else {

                intentos++;
                System.out.println("Datos incorrectos.");
                System.out.println("Intentos restantes: " + (3 - intentos));
            }
        }

        if (acceso == true) {

            int opcion;

            do {

                System.out.println("\n===== MENU PRINCIPAL =====");
                System.out.println("1. Registrar platillo");
                System.out.println("2. Consultar platillos");
                System.out.println("3. Cambiar disponibilidad");
                System.out.println("4. Consultar menu");
                System.out.println("5. Ocupar mesa");
                System.out.println("6. Consultar mesas y comandas");
                System.out.println("7. Registrar comanda");
                System.out.println("8. Salir del sistema");
                System.out.println("9. Cerrar cuenta");

                System.out.print("\nSelecciona una opcion: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                switch (opcion) {

                    case 1:
                        registrarPlatillo();
                        break;

                    case 2:
                        consultarPlatillos();
                        break;

                    case 3:
                        cambiarDisponibilidad();
                        break;

                    case 4:
                        consultarMenu();
                        break;

                    case 5:
                        ocuparMesa();
                        break;

                    case 6:
                        consultarMesas();
                        break;

                    case 7:
                        registrarComanda();
                        break;

                    case 8:
                        System.out.println("¿Estas seguro de que deseas salir? (S/N): ");
                        String salir = teclado.nextLine();
                        if(salir.equals("S") || salir.equals("s")) {
                            opcion = 8;
                        } else {
                            System.out.println("Regresando al menú principal.");
                        }
                        break;
                    case 9:
                        cerrarCuenta();
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } while (opcion != 8);

            System.out.println("\n===== ESTADISTICAS FINALES =====");
            System.out.println("Cuentas cerradas: " + cuentasCerradas);
            System.out.println("Ventas totales: $" + ventasTotales);
            System.out.println("Propinas totales: $" + propinasTotales);

            System.out.println("\nGracias por utilizar El Capitan.");

        } else {

            System.out.println("\nAcceso bloqueado. No puedes ingresar al sistema.");
        }
    }


    // MODULO 2: REGISTRAR PLATILLO
    public static void registrarPlatillo() {

        if (totalPlatillos >= MAX_PLATILLOS) {

            System.out.println("Ya se alcanzo el limite de platillos.");

        } else {

            System.out.println("\n===== REGISTRAR PLATILLO =====");

            System.out.print("Ingresa la clave de 10 caracteres: ");
            String clave = teclado.nextLine();

            if (clave.length() != 10) {

                System.out.println("La clave debe tener exactamente 10 caracteres.");

            } else {

                boolean repetida = false;

                for (int i = 0; i < totalPlatillos; i++) {

                    if (claves[i].equals(clave)) {
                        repetida = true;
                    }
                }

                if (repetida == true) {

                    System.out.println("Esta clave ya esta registrada.");

                } else {

                    System.out.print("Nombre del platillo: ");
                    String nombre = teclado.nextLine();

                    System.out.println("\nSelecciona el tipo:");
                    System.out.println("1. Entrada");
                    System.out.println("2. Plato fuerte");
                    System.out.println("3. Bebida");
                    System.out.println("4. Postre");

                    System.out.print("Opcion: ");
                    int opcionTipo = teclado.nextInt();
                    teclado.nextLine();

                    String tipo = "";

                    switch (opcionTipo) {

                        case 1:
                            tipo = "Entrada";
                            break;

                        case 2:
                            tipo = "Plato fuerte";
                            break;

                        case 3:
                            tipo = "Bebida";
                            break;

                        case 4:
                            tipo = "Postre";
                            break;

                        default:
                            System.out.println("Tipo no valido.");
                    }

                    if (tipo.equals("") == false) {

                        System.out.print("Precio: $");
                        double precio = teclado.nextDouble();
                        teclado.nextLine();

                        if (precio > 0) {

                            claves[totalPlatillos] = clave;
                            nombres[totalPlatillos] = nombre;
                            tipos[totalPlatillos] = tipo;
                            precios[totalPlatillos] = precio;
                            disponibles[totalPlatillos] = true;

                            totalPlatillos++;

                            System.out.println("\nPlatillo registrado correctamente.");

                        } else {

                            System.out.println("El precio debe ser mayor a cero.");
                        }
                    }
                }
            }
        }
    }


    // MODULO 2: CONSULTAR PLATILLOS
    public static void consultarPlatillos() {

        System.out.println("\n===== PLATILLOS REGISTRADOS =====");

        if (totalPlatillos == 0) {

            System.out.println("No hay platillos registrados.");

        } else {

            for (int i = 0; i < totalPlatillos; i++) {

                System.out.println("\nClave: " + claves[i]);
                System.out.println("Nombre: " + nombres[i]);
                System.out.println("Tipo: " + tipos[i]);
                System.out.println("Precio: $" + precios[i]);

                if (disponibles[i] == true) {
                    System.out.println("Estado: Disponible");
                } else {
                    System.out.println("Estado: Agotado");
                }
            }
        }
    }


    // MODULO 2: CAMBIAR DISPONIBILIDAD
    public static void cambiarDisponibilidad() {

        System.out.println("\n===== CAMBIAR DISPONIBILIDAD =====");

        System.out.print("Ingresa la clave del platillo: ");
        String clave = teclado.nextLine();

        int posicion = -1;

        for (int i = 0; i < totalPlatillos; i++) {

            if (claves[i].equals(clave)) {
                posicion = i;
            }
        }

        if (posicion == -1) {

            System.out.println("No se encontro el platillo.");

        } else {

            disponibles[posicion] = !disponibles[posicion];

            if (disponibles[posicion] == true) {
                System.out.println("El platillo ahora esta disponible.");
            } else {
                System.out.println("El platillo ahora esta agotado.");
            }
        }
    }


    // MODULO 3: CONSULTAR MENU
    public static void consultarMenu() {

        System.out.println("\n========== MENU EL CAPITAN ==========");

        System.out.println("\n----- ENTRADAS -----");
        mostrarCategoria("Entrada");

        System.out.println("\n----- PLATOS FUERTES -----");
        mostrarCategoria("Plato fuerte");

        System.out.println("\n----- BEBIDAS -----");
        mostrarCategoria("Bebida");

        System.out.println("\n----- POSTRES -----");
        mostrarCategoria("Postre");
    }


    // MODULO 3: MOSTRAR CATEGORIA
    public static void mostrarCategoria(String categoria) {

        boolean hayPlatillos = false;

        for (int i = 0; i < totalPlatillos; i++) {

            if (tipos[i].equals(categoria)) {

                hayPlatillos = true;

                System.out.println("\nNombre: " + nombres[i]);
                System.out.println("Clave: " + claves[i]);
                System.out.println("Precio: $" + precios[i]);

                if (disponibles[i] == true) {
                    System.out.println("Estado: Disponible");
                } else {
                    System.out.println("Estado: AGOTADO");
                }
            }
        }

        if (hayPlatillos == false) {
            System.out.println("No hay platillos registrados en esta categoria.");
        }
    }


    // MODULO 4: OCUPAR MESA
    public static void ocuparMesa() {

        System.out.println("\n===== OCUPAR MESA =====");

        consultarMesas();

        System.out.print("\nSelecciona el numero de mesa (1-6): ");
        int numeroMesa = teclado.nextInt();
        teclado.nextLine();

        while (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {

            System.out.print("Mesa no valida. Selecciona del 1 al 6: ");
            numeroMesa = teclado.nextInt();
            teclado.nextLine();
        }

        int posicion = numeroMesa - 1;

        if (mesasOcupadas[posicion] == true) {

            System.out.println("Esta mesa ya esta ocupada.");

        } else {

            System.out.print("Nombre del mesero: ");
            String mesero = teclado.nextLine();

            System.out.print("Numero de personas (1-8): ");
            int personas = teclado.nextInt();
            teclado.nextLine();

            while (personas < 1 || personas > MAX_PERSONAS) {

                System.out.print("Cantidad no valida. Ingresa de 1 a 8: ");
                personas = teclado.nextInt();
                teclado.nextLine();
            }

            mesasOcupadas[posicion] = true;
            meseros[posicion] = mesero;
            personasMesa[posicion] = personas;

            System.out.println("\nMesa ocupada correctamente.");
        }
    }


    // MODULO 6: CONSULTAR MESAS Y COMANDAS
    public static void consultarMesas() {

        System.out.println("\n===== CONSULTA DE MESAS =====");

        for (int i = 0; i < TOTAL_MESAS; i++) {

            System.out.println("\nMesa " + (i + 1));

            if (mesasOcupadas[i] == true) {

                System.out.println("Estado: Ocupada");
                System.out.println("Mesero: " + meseros[i]);
                System.out.println("Personas: " + personasMesa[i]);

                if (totalProductosMesa[i] == 0) {

                    System.out.println("Todavia no hay productos en la comanda.");

                } else {

                    System.out.println("\nProductos solicitados:");

                    for (int j = 0; j < totalProductosMesa[i]; j++) {

                        int posicionPlatillo = productosMesa[i][j];

                        System.out.println(
                            nombres[posicionPlatillo] +
                            " | Cantidad: " + cantidadesMesa[i][j] +
                            " | Importe: $" +
                            (preciosComanda[i][j] * cantidadesMesa[i][j])
                        );
                    }

                    System.out.println("Total consumido: $" + calcularTotalMesa(i));
                }

            } else {

                System.out.println("Estado: Libre");
            }
        }
    }


    // MODULO 5: REGISTRAR COMANDA
    public static void registrarComanda() {

        System.out.println("\n===== REGISTRAR COMANDA =====");

        consultarMesas();

        System.out.print("\nSelecciona el numero de mesa: ");
        int numeroMesa = teclado.nextInt();
        teclado.nextLine();

        while (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {

            System.out.print("Mesa no valida. Selecciona del 1 al 6: ");
            numeroMesa = teclado.nextInt();
            teclado.nextLine();
        }

        int posicionMesa = numeroMesa - 1;

        if (mesasOcupadas[posicionMesa] == false) {

            System.out.println("No puedes registrar una comanda en una mesa libre.");

        } else {

            String continuar = "S";

            while (continuar.equals("S") || continuar.equals("s")) {

                if (totalProductosMesa[posicionMesa] >= MAX_PRODUCTOS_COMANDA) {

                    System.out.println("La comanda alcanzo el limite de productos.");
                    continuar = "N";

                } else {

                    consultarMenu();

                    System.out.print("\nIngresa la clave del platillo: ");
                    String clave = teclado.nextLine();

                    int posicionPlatillo = -1;

                    for (int i = 0; i < totalPlatillos; i++) {

                        if (claves[i].equals(clave)) {
                            posicionPlatillo = i;
                        }
                    }

                    if (posicionPlatillo == -1) {

                        System.out.println("No se encontro el platillo.");

                    } else if (disponibles[posicionPlatillo] == false) {

                        System.out.println("El platillo esta agotado.");

                    } else {

                        System.out.print("Cantidad: ");
                        int cantidad = teclado.nextInt();
                        teclado.nextLine();

                        while (cantidad <= 0) {

                            System.out.print("La cantidad debe ser mayor a cero: ");
                            cantidad = teclado.nextInt();
                            teclado.nextLine();
                        }

                        int posicionProducto = totalProductosMesa[posicionMesa];

                        productosMesa[posicionMesa][posicionProducto] =
                            posicionPlatillo;

                        cantidadesMesa[posicionMesa][posicionProducto] =
                            cantidad;

                        preciosComanda[posicionMesa][posicionProducto] =
                            precios[posicionPlatillo];

                        totalProductosMesa[posicionMesa]++;

                        System.out.println("\nProducto agregado correctamente.");

                        double importe =
                            preciosComanda[posicionMesa][posicionProducto] * cantidad;

                        System.out.println("Importe: $" + importe);

                        System.out.println(
                            "Total de la mesa: $" + calcularTotalMesa(posicionMesa)
                        );
                    }

                    if (totalProductosMesa[posicionMesa] <
                        MAX_PRODUCTOS_COMANDA) {

                        System.out.print("\nDeseas agregar otro producto? (S/N): ");
                        continuar = teclado.nextLine();

                    } else {

                        continuar = "N";
                        System.out.println("Se alcanzo el limite de productos.");
                    }
                }
            }
        }
    }


    // MODULO 5: CALCULAR TOTAL DE MESA
    public static double calcularTotalMesa(int posicionMesa) {

        double total = 0;

        for (int i = 0; i < totalProductosMesa[posicionMesa]; i++) {

            total = total +
                (preciosComanda[posicionMesa][i] *
                cantidadesMesa[posicionMesa][i]);
        }

        return total;
    }


    // MODULO 7: CERRAR CUENTA
    public static void cerrarCuenta() {

        System.out.println("\n===== CIERRE DE CUENTA =====");

        consultarMesas();

        System.out.print("\nSelecciona el numero de mesa: ");
        int numeroMesa = teclado.nextInt();
        teclado.nextLine();

        while (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {

            System.out.print("Mesa no valida. Selecciona del 1 al 6: ");
            numeroMesa = teclado.nextInt();
            teclado.nextLine();
        }

        int posicionMesa = numeroMesa - 1;

        if (mesasOcupadas[posicionMesa] == false) {

            System.out.println("Esta mesa esta libre.");

        } else if (totalProductosMesa[posicionMesa] == 0) {

            System.out.println("Esta mesa no tiene productos registrados.");
            System.out.println("No se puede cerrar la cuenta.");

        } else {

            System.out.println("\n===== TICKET =====");
            System.out.println("Mesa: " + numeroMesa);
            System.out.println("Mesero: " + meseros[posicionMesa]);

            for (int i = 0; i < totalProductosMesa[posicionMesa]; i++) {

                int posicionPlatillo = productosMesa[posicionMesa][i];

                System.out.println(
                    nombres[posicionPlatillo] +
                    " | Cantidad: " + cantidadesMesa[posicionMesa][i] +
                    " | Importe: $" +
                    (preciosComanda[posicionMesa][i] *
                    cantidadesMesa[posicionMesa][i])
                );
            }

            double subtotal = calcularTotalMesa(posicionMesa);
            double iva = subtotal * 0.16;

            System.out.println("\nSubtotal: $" + subtotal);
            System.out.println("IVA (16%): $" + iva);

            double porcentajePropina;

            do {

                System.out.println("\nPropina sugerida: 10%");
                System.out.print("Ingresa el porcentaje de propina (0 a 30): ");

                porcentajePropina = teclado.nextDouble();
                teclado.nextLine();

                if (porcentajePropina < 0 || porcentajePropina > 30) {

                    System.out.println("El porcentaje debe estar entre 0 y 30.");
                }

            } while (porcentajePropina < 0 || porcentajePropina > 30);

            double propina = subtotal * (porcentajePropina / 100);
            double total = subtotal + iva + propina;

            System.out.println("\nPropina: $" + propina);
            System.out.println("--------------------------");
            System.out.println("TOTAL A PAGAR: $" + total);

            System.out.print("\nDesea dividir la cuenta? (S/N): ");
            String dividir = teclado.nextLine();

            if (dividir.equals("S") || dividir.equals("s")) {

                double pagoPersona = total / personasMesa[posicionMesa];

                System.out.println("Personas: " + personasMesa[posicionMesa]);
                System.out.println("Cada persona debe pagar: $" + pagoPersona);
            }

            System.out.println("\n===== CUENTA CERRADA =====");

            // ACTUALIZAR ESTADISTICAS
            cuentasCerradas++;

            ventasTotales = ventasTotales + subtotal + iva;

            propinasTotales = propinasTotales + propina;

            // LIBERAR MESA
            mesasOcupadas[posicionMesa] = false;
            meseros[posicionMesa] = "";
            personasMesa[posicionMesa] = 0;
            totalProductosMesa[posicionMesa] = 0;

            System.out.println("La mesa " + numeroMesa + " ahora esta libre.");
        }
    }

}
