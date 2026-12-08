
import java.util.Scanner;

public class ElCapitan {
    static Scanner teclado = new Scanner(System.in);

    static final String USUARIO = "admin";
    static final String PASSWORD = "1234";

    static final int MAX_PLATILLOS = 50;

    static String[] claves = new String[MAX_PLATILLOS];
    static String[] nombres = new String[MAX_PLATILLOS];
    static String[] tipos = new String[MAX_PLATILLOS];
    static double[] precios = new double[MAX_PLATILLOS];
    static boolean[] disponibles = new boolean[MAX_PLATILLOS];

    static int totalPlatillos = 0;

    static final int TOTAL_MESAS = 6;
    static final int MAX_PERSONAS = 8;

    static boolean[] mesasOcupadas = new boolean[TOTAL_MESAS];
    static String[] meseros = new String[TOTAL_MESAS];
    static int[] personasMesa = new int[TOTAL_MESAS];

    static final int MAX_PRODUCTOS_COMANDA = 20;

    static int[][] productosMesa = new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];
    static int[][] cantidadesMesa = new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];
    static double[][] preciosComanda = new double[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];
    static int[] totalProductosMesa = new int[TOTAL_MESAS];

    static int cuentasCerradas = 0;
    static double ventasTotales = 0;
    static double propinasTotales = 0;

    public static void main(String[] args) {
        int intentos = 0;
        boolean acceso = false;

        while (intentos < 3 && acceso == false) {
            System.out.println("\n===== RESTAURANTE EL CAPITÁN =====");

            System.out.print("Ingresa tu usuario: ");
            String usuario = teclado.nextLine();

            System.out.print("Ingresa tu contraseña: ");
            String password = teclado.nextLine();

            if (usuario.equals(USUARIO) && password.equals(PASSWORD)) {
                acceso = true;
                System.out.println("\nAcceso correcto.");
            } else {
                intentos++;
                System.err.println("Usuario o contraseña incorrectos.");
                System.out.println("Intentos restantes: " + (3 - intentos));
            }
        }

        if (acceso) {
            int opcion;
            do {
                System.out.println("\n===== MENÚ PRINCIPAL =====");
                System.out.println("1. Registrar platillo");
                System.out.println("2. Consultar platillos");
                System.out.println("3. Cambiar disponibilidad");
                System.out.println("4. Consultar menú");
                System.out.println("5. Ocupar mesa");
                System.out.println("6. Consultar mesas y comandas");
                System.out.println("7. Registrar comanda");
                System.out.println("8. Salir del sistema");
                System.out.println("9. Cerrar cuenta");

                System.out.print("\nSelecciona una opción: ");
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
                        System.out.println("¿Estás seguro de que deseas salir? (S/N): ");
                        String salir = teclado.nextLine();

                        if(salir.equals("S") || salir.equals("s")) {
                            opcion = 8;
                        } else {
                            opcion = 0;
                            System.out.println("Regresando al menú principal.");
                        }
                        break;
                    case 9:
                        cerrarCuenta();
                        break;
                    default:
                        System.err.println("Opción no válida.");
                }
            } while (opcion != 8);

            System.out.println("\n===== ESTADÍSTICAS FINALES =====");
            System.out.println("Cuentas cerradas: " + cuentasCerradas);
            System.out.println("Ventas totales: $" + ventasTotales);
            System.out.println("Propinas totales: $" + propinasTotales);
            System.out.println("\n¡Muchas gracias!");
        } else {
            System.err.println("\nAcceso bloqueado. No puedes ingresar al sistema.");
        }
    }

    public static void registrarPlatillo() {
        if (totalPlatillos >= MAX_PLATILLOS) {
            System.err.println("Ya se alcanzó el límite de platillos.");
        } else {
            System.out.println("\n===== REGISTRAR PLATILLO =====");

            System.out.print("Ingresa la clave de 10 caracteres: ");
            String clave = teclado.nextLine();

            if (clave.length() != 10) {
                System.err.println("La clave debe tener exactamente 10 caracteres.");
            } else {
                boolean repetida = false;

                for (int i = 0; i < totalPlatillos; i++) {
                    if (claves[i].equals(clave)) {
                        repetida = true;
                    }
                }

                if (repetida == true) {
                    System.err.println("Esta clave ya esta registrada.");
                } else {
                    String nombre;
                    do {
                        System.out.print("Nombre del platillo: ");
                        nombre = teclado.nextLine();

                        if (nombre.trim() == "") {
                            System.err.println("El nombre no puede estar vacio.");
                        }
                    } while(nombre.trim() == "");

                    System.out.println("\nSelecciona el tipo:");
                    System.out.println("1. Entrada");
                    System.out.println("2. Plato fuerte");
                    System.out.println("3. Bebida");
                    System.out.println("4. Postre");

                    System.out.print("Opción: ");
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
                            System.err.println("Tipo no válido.");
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
                            System.err.println("El precio debe ser mayor a cero.");
                        }
                    }
                }
            }
        }
    }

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
            System.err.println("No se encontró el platillo.");
        } else {
            disponibles[posicion] = !disponibles[posicion];

            if (disponibles[posicion] == true) {
                System.out.println("El platillo ahora está disponible.");
            } else {
                System.out.println("El platillo ahora está agotado.");
            }
        }
    }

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
            System.out.println("No hay platillos registrados en esta categoría.");
        }
    }

    public static void ocuparMesa() {
        System.out.println("\n===== OCUPAR MESA =====");
        consultarMesas();

        System.out.print("\nSelecciona el numero de mesa (1-6): ");
        int numeroMesa = teclado.nextInt();
        teclado.nextLine();

        while (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {
            System.err.print("Mesa no válida. Selecciona del 1 al 6: ");
            numeroMesa = teclado.nextInt();
            teclado.nextLine();
        }

        int posicion = numeroMesa - 1;

        if (mesasOcupadas[posicion] == true) {
            System.out.println("Esta mesa ya está ocupada.");
        } else {
            String mesero;
            do {
                System.out.print("Nombre del mesero: ");
                mesero = teclado.nextLine();

                if(mesero.trim() == "") {
                    System.err.println("El nombre del mesero no puede estar vacío.");
                }
            } while(mesero.trim() == "");

            System.out.print("Número de personas (1-8): ");
            int personas = teclado.nextInt();
            teclado.nextLine();

            while (personas < 1 || personas > MAX_PERSONAS) {
                System.err.print("Cantidad no válida. Ingresa de 1 a 8: ");
                personas = teclado.nextInt();
                teclado.nextLine();
            }

            mesasOcupadas[posicion] = true;
            meseros[posicion] = mesero;
            personasMesa[posicion] = personas;

            System.out.println("\nMesa ocupada correctamente.");
        }
    }

    public static void consultarMesas() {
        System.out.println("\n===== CONSULTA DE MESAS =====");

        for (int i = 0; i < TOTAL_MESAS; i++) {
            System.out.println("\nMesa " + (i + 1));

            if (mesasOcupadas[i] == true) {
                System.out.println("Estado: Ocupada");
                System.out.println("Mesero: " + meseros[i]);
                System.out.println("Personas: " + personasMesa[i]);

                if (totalProductosMesa[i] == 0) {
                    System.out.println("Todavía no hay productos en la comanda.");
                } else {
                    System.out.println("\nProductos solicitados:");

                    for (int j = 0; j < totalProductosMesa[i]; j++) {
                        int posicionPlatillo = productosMesa[i][j];

                        System.out.println(nombres[posicionPlatillo]);
                        System.out.println("Cantidad: " + cantidadesMesa[i][j]);
                        System.out.println("Importe: $" + (preciosComanda[i][j] * cantidadesMesa[i][j]));
                    }

                    System.out.println("Total consumido: $" + calcularTotalMesa(i));
                }
            } else {
                System.out.println("Estado: Libre");
            }
        }
    }

    public static void registrarComanda() {
        System.out.println("\n===== REGISTRAR COMANDA =====");
        consultarMesas();

        System.out.print("\nSelecciona el número de mesa: ");
        int numeroMesa = teclado.nextInt();
        teclado.nextLine();

        while (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {
            System.err.print("Mesa no válida. Selecciona del 1 al 6: ");
            numeroMesa = teclado.nextInt();
            teclado.nextLine();
        }

        int posicionMesa = numeroMesa - 1;

        if (mesasOcupadas[posicionMesa] == false) {
            System.err.println("No puedes registrar una comanda en una mesa libre.");
        } else {
            String continuar = "S";

            while (continuar.equals("S") || continuar.equals("s")) {
                if (totalProductosMesa[posicionMesa] >= MAX_PRODUCTOS_COMANDA) {
                    System.err.println("La comanda alcanzó el límite de productos.");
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
                        System.err.println("No se encontró el platillo.");
                    } else if (disponibles[posicionPlatillo] == false) {
                        System.out.println("El platillo está agotado.");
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
                        productosMesa[posicionMesa][posicionProducto] = posicionPlatillo;
                        cantidadesMesa[posicionMesa][posicionProducto] = cantidad;
                        preciosComanda[posicionMesa][posicionProducto] = precios[posicionPlatillo];
                        totalProductosMesa[posicionMesa]++;

                        System.out.println("\nProducto agregado correctamente.");

                        double importe = preciosComanda[posicionMesa][posicionProducto] * cantidad;
                        System.out.println("Importe: $" + importe);

                        System.out.println("Total de la mesa: $" + calcularTotalMesa(posicionMesa));
                    }

                    if (totalProductosMesa[posicionMesa] < MAX_PRODUCTOS_COMANDA) {
                        System.out.print("\n¿Deseas agregar otro producto? (S/N): ");
                        continuar = teclado.nextLine();
                    } else {
                        continuar = "N";
                        System.err.println("Se alcanzó el límite de productos.");
                    }
                }
            }
        }
    }

    public static double calcularTotalMesa(int posicionMesa) {
        double total = 0;

        for (int i = 0; i < totalProductosMesa[posicionMesa]; i++) {
            total = total + (preciosComanda[posicionMesa][i] * cantidadesMesa[posicionMesa][i]);
        }

        return total;
    }

    public static void cerrarCuenta() {
        System.out.println("\n===== CIERRE DE CUENTA =====");
        consultarMesas();

        System.out.print("\nSelecciona el número de mesa: ");
        int numeroMesa = teclado.nextInt();
        teclado.nextLine();

        while (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {
            System.err.print("Mesa no válida. Selecciona del 1 al 6: ");
            numeroMesa = teclado.nextInt();
            teclado.nextLine();
        }

        int posicionMesa = numeroMesa - 1;

        if (mesasOcupadas[posicionMesa] == false) {
            System.out.println("Esta mesa está libre.");
        } else if (totalProductosMesa[posicionMesa] == 0) {
            System.out.println("Está mesa no tiene productos registrados.");
            System.out.println("No se puede cerrar la cuenta.");
        } else {
            System.out.println("\n===== TICKET =====");
            System.out.println("Mesa: " + numeroMesa);
            System.out.println("Mesero: " + meseros[posicionMesa]);

            for (int i = 0; i < totalProductosMesa[posicionMesa]; i++) {
                int posicionPlatillo = productosMesa[posicionMesa][i];
                System.out.println(nombres[posicionPlatillo]);
                System.out.println(" | Cantidad: " + cantidadesMesa[posicionMesa][i]);
                System.out.println(" | Importe: $" + (preciosComanda[posicionMesa][i] * cantidadesMesa[posicionMesa][i]));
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

            cuentasCerradas++;
            ventasTotales = ventasTotales + subtotal + iva;
            propinasTotales = propinasTotales + propina;

            mesasOcupadas[posicionMesa] = false;
            meseros[posicionMesa] = "";
            personasMesa[posicionMesa] = 0;
            totalProductosMesa[posicionMesa] = 0;

            System.out.println("La mesa " + numeroMesa + " ahora esta libre.");
        }
    }
}
