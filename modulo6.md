
import java.util.Scanner;

public class ElCapitan {

    static Scanner sc = new Scanner(System.in);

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

    // ==========================================
    // DATOS DE LAS COMANDAS
    // ==========================================

    static final int MAX_PRODUCTOS_COMANDA = 20;

    static int[][] productosMesa = new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];
    static int[][] cantidadesMesa = new int[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];
    static double[][] preciosComanda = new double[TOTAL_MESAS][MAX_PRODUCTOS_COMANDA];

    static int[] totalProductosMesa = new int[TOTAL_MESAS];

    public static void main(String[] args) {

        String usuario;
        String password;

        int intentos = 0;
        boolean acceso = false;

        // MODULO 1: INICIO DE SESION

        System.out.println("================================");
        System.out.println("       RESTAURANTE EL CAPITAN");
        System.out.println("================================");

        while (intentos < 3 && acceso == false) {

            System.out.print("\nIngrese su usuario: ");
            usuario = sc.nextLine();

            System.out.print("Ingrese su contraseña: ");
            password = sc.nextLine();

            if (usuario.equals(USUARIO) && password.equals(PASSWORD)) {

                acceso = true;

                System.out.println("\n¡Inicio de sesion exitoso!");

            } else {

                intentos++;

                System.out.println("\nUsuario o contraseña incorrectos.");
                System.out.println("Intentos restantes: " + (3 - intentos));
            }
        }

        if (acceso == false) {

            System.out.println("\nAcceso bloqueado.");
            System.out.println("Se agotaron los 3 intentos.");

        } else {

            // MENU PRINCIPAL

            int opcion = 0;
            boolean salir = false;

            while (salir == false) {

                System.out.println("\n================================");
                System.out.println("       RESTAURANTE EL CAPITAN");
                System.out.println("================================");
                System.out.println("1. Registrar platillo");
                System.out.println("2. Consultar platillos");
                System.out.println("3. Cambiar disponibilidad");
                System.out.println("4. Consultar menu");
                System.out.println("5. Ocupar mesa");
                System.out.println("6. Consultar mesas");
                System.out.println("7. Registrar comanda");
                System.out.println("8. Cerrar sistema");

                System.out.print("Seleccione una opcion: ");

                opcion = sc.nextInt();
                sc.nextLine();

                if (opcion == 1) {

                    registrarPlatillo();

                } else if (opcion == 2) {

                    consultarPlatillos();

                } else if (opcion == 3) {

                    cambiarDisponibilidad();

                } else if (opcion == 4) {

                    consultarMenu();

                } else if (opcion == 5) {

                    ocuparMesa();

                } else if (opcion == 6) {

                    consultarMesas();

                } else if (opcion == 7) {

                    registrarComanda();

                } else if (opcion == 8) {

                    salir = true;
                    System.out.println("\nCerrando sistema...");

                } else {

                    System.out.println("\nOpcion no valida.");
                }
            }
        }

        sc.close();
    }

    // ==========================================
    // MODULO 2: GESTION DE PLATILLOS
    // ==========================================

    public static void registrarPlatillo() {

        if (totalPlatillos == MAX_PLATILLOS) {

            System.out.println("\nYa no hay espacio para registrar mas platillos.");

        } else {

            String clave;
            String nombre;
            int tipo;
            double precio;
            boolean repetida = false;

            System.out.println("\n--- REGISTRAR PLATILLO ---");

            // VALIDAR CLAVE

            do {

                System.out.print("Ingrese la clave (10 caracteres): ");
                clave = sc.nextLine();

                if (clave.length() != 10) {

                    System.out.println("La clave debe tener exactamente 10 caracteres.");
                }

            } while (clave.length() != 10);

            // VERIFICAR CLAVE REPETIDA

            for (int i = 0; i < totalPlatillos; i++) {

                if (claves[i].equals(clave)) {

                    repetida = true;
                }
            }

            if (repetida == true) {

                System.out.println("\nEsa clave ya esta registrada.");

            } else {

                // REGISTRAR NOMBRE

                do {

                    System.out.print("Ingrese el nombre del platillo: ");
                    nombre = sc.nextLine();

                    if (nombre.equals("")) {

                        System.out.println("El nombre no puede estar vacio.");
                    }

                } while (nombre.equals(""));

                // SELECCIONAR TIPO

                System.out.println("\nSeleccione el tipo:");
                System.out.println("1. Entrada");
                System.out.println("2. Plato fuerte");
                System.out.println("3. Bebida");
                System.out.println("4. Postre");

                do {

                    System.out.print("Opcion: ");
                    tipo = sc.nextInt();

                    if (tipo < 1 || tipo > 4) {

                        System.out.println("Tipo no valido.");
                    }

                } while (tipo < 1 || tipo > 4);

                sc.nextLine();

                if (tipo == 1) {

                    tipos[totalPlatillos] = "Entrada";

                } else if (tipo == 2) {

                    tipos[totalPlatillos] = "Plato fuerte";

                } else if (tipo == 3) {

                    tipos[totalPlatillos] = "Bebida";

                } else {

                    tipos[totalPlatillos] = "Postre";
                }

                // REGISTRAR PRECIO

                do {

                    System.out.print("Ingrese el precio: $");
                    precio = sc.nextDouble();

                    if (precio <= 0) {

                        System.out.println("El precio debe ser mayor a cero.");
                    }

                } while (precio <= 0);

                sc.nextLine();

                // GUARDAR DATOS EN LOS ARREGLOS

                claves[totalPlatillos] = clave;
                nombres[totalPlatillos] = nombre;
                precios[totalPlatillos] = precio;
                disponibles[totalPlatillos] = true;

                totalPlatillos++;

                System.out.println("\n¡Platillo registrado correctamente!");
            }
        }
    }

    public static void consultarPlatillos() {

        System.out.println("\n--- PLATILLOS REGISTRADOS ---");

        if (totalPlatillos == 0) {

            System.out.println("Todavia no hay platillos registrados.");

        } else {

            for (int i = 0; i < totalPlatillos; i++) {

                System.out.println("\nPlatillo " + (i + 1));
                System.out.println("Clave: " + claves[i]);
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

        String clave;
        int posicion = -1;

        System.out.println("\n--- CAMBIAR DISPONIBILIDAD ---");

        if (totalPlatillos == 0) {

            System.out.println("No hay platillos registrados.");

        } else {

            System.out.print("Ingrese la clave del platillo: ");
            clave = sc.nextLine();

            // BUSCAR PLATILLO

            for (int i = 0; i < totalPlatillos; i++) {

                if (claves[i].equals(clave)) {

                    posicion = i;
                }
            }

            if (posicion == -1) {

                System.out.println("\nNo se encontro un platillo con esa clave.");

            } else {

                System.out.println("\nPlatillo: " + nombres[posicion]);

                if (disponibles[posicion] == true) {

                    System.out.println("Estado actual: Disponible");
                    System.out.println("1. Marcar como agotado");
                    System.out.println("2. Cancelar");

                } else {

                    System.out.println("Estado actual: Agotado");
                    System.out.println("1. Marcar como disponible");
                    System.out.println("2. Cancelar");
                }

                System.out.print("Seleccione una opcion: ");

                int opcion = sc.nextInt();
                sc.nextLine();

                if (opcion == 1) {

                    disponibles[posicion] = !disponibles[posicion];

                    System.out.println("\nDisponibilidad actualizada.");

                } else {

                    System.out.println("\nOperacion cancelada.");
                }
            }
        }
    }

    // ==========================================
    // MODULO 3: CONSULTA DEL MENU
    // ==========================================

    public static void consultarMenu() {

        System.out.println("\n================================");
        System.out.println("          MENU EL CAPITAN");
        System.out.println("================================");

        System.out.println("\n----------- ENTRADAS -----------");
        mostrarCategoria("Entrada");

        System.out.println("\n-------- PLATOS FUERTES --------");
        mostrarCategoria("Plato fuerte");

        System.out.println("\n------------ BEBIDAS -----------");
        mostrarCategoria("Bebida");

        System.out.println("\n------------ POSTRES -----------");
        mostrarCategoria("Postre");

        System.out.println("\n================================");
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

            System.out.println("No hay platillos registrados en esta categoria.");
        }
    }

    // ==========================================
    // MODULO 4: GESTION DE MESAS
    // ==========================================

    public static void ocuparMesa() {

        int numeroMesa;
        int personas;
        String mesero;

        System.out.println("\n--- OCUPAR MESA ---");

        consultarMesas();

        System.out.print("\nSeleccione el numero de mesa: ");
        numeroMesa = sc.nextInt();
        sc.nextLine();

        if (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {

            System.out.println("\nNumero de mesa no valido.");

        } else {

            int posicion = numeroMesa - 1;

            if (mesasOcupadas[posicion] == true) {

                System.out.println("\nEsta mesa ya esta ocupada.");

            } else {

                do {

                    System.out.print("Ingrese el nombre del mesero: ");
                    mesero = sc.nextLine();

                    if (mesero.equals("")) {

                        System.out.println("El nombre del mesero no puede estar vacio.");
                    }

                } while (mesero.equals(""));

                do {

                    System.out.print("Ingrese el numero de personas (1 a 8): ");
                    personas = sc.nextInt();

                    if (personas < 1 || personas > MAX_PERSONAS) {

                        System.out.println("La mesa admite de 1 a 8 personas.");
                    }

                } while (personas < 1 || personas > MAX_PERSONAS);

                sc.nextLine();

                mesasOcupadas[posicion] = true;
                meseros[posicion] = mesero;
                personasMesa[posicion] = personas;

                System.out.println("\n¡Mesa ocupada correctamente!");
            }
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

    // ==========================================
    // MODULO 5: REGISTRO DE COMANDAS
    // ==========================================

    public static void registrarComanda() {

        int numeroMesa;
        int posicionMesa;
        String clave;
        int posicionPlatillo;
        int cantidad;
        String continuar = "S";

        System.out.println("\n--- REGISTRO DE COMANDA ---");

        consultarMesas();

        System.out.print("\nSeleccione el numero de mesa: ");
        numeroMesa = sc.nextInt();
        sc.nextLine();

        if (numeroMesa < 1 || numeroMesa > TOTAL_MESAS) {

            System.out.println("\nNumero de mesa no valido.");

        } else {

            posicionMesa = numeroMesa - 1;

            if (mesasOcupadas[posicionMesa] == false) {

                System.out.println("\nLa mesa seleccionada esta libre.");
                System.out.println("Primero debe ocupar la mesa.");

            } else {

                while (continuar.equals("S") || continuar.equals("s")) {

                    if (totalProductosMesa[posicionMesa] == MAX_PRODUCTOS_COMANDA) {

                        System.out.println("\nLa comanda ya alcanzo su limite de productos.");
                        continuar = "N";

                    } else {

                        System.out.println("\n--- MENU DISPONIBLE ---");

                        consultarMenu();

                        System.out.print("\nIngrese la clave del platillo: ");
                        clave = sc.nextLine();

                        posicionPlatillo = -1;

                        // BUSCAR EL PLATILLO

                        for (int i = 0; i < totalPlatillos; i++) {

                            if (claves[i].equals(clave)) {

                                posicionPlatillo = i;
                            }
                        }

                        if (posicionPlatillo == -1) {

                            System.out.println("\nNo existe un platillo con esa clave.");

                        } else if (disponibles[posicionPlatillo] == false) {

                            System.out.println("\nEl platillo esta agotado.");
                            System.out.println("No se puede agregar a la comanda.");

                        } else {

                            System.out.println("\nPlatillo: " + nombres[posicionPlatillo]);
                            System.out.println("Precio: $" + precios[posicionPlatillo]);

                            do {

                                System.out.print("Ingrese la cantidad: ");
                                cantidad = sc.nextInt();

                                if (cantidad <= 0) {

                                    System.out.println("La cantidad debe ser mayor a cero.");
                                }

                            } while (cantidad <= 0);

                            sc.nextLine();

                            // GUARDAR PRODUCTO EN LA COMANDA

                            int posicionProducto = totalProductosMesa[posicionMesa];

                            productosMesa[posicionMesa][posicionProducto] = posicionPlatillo;

                            cantidadesMesa[posicionMesa][posicionProducto] = cantidad;

                            preciosComanda[posicionMesa][posicionProducto] = precios[posicionPlatillo];

                            totalProductosMesa[posicionMesa]++;

                            System.out.println("\nProducto agregado correctamente.");

                            System.out.println("Importe: $" +
                                (preciosComanda[posicionMesa][posicionProducto] * cantidad));

                            System.out.println("Total de la mesa: $" +
                                calcularTotalMesa(posicionMesa));
                        }

                        System.out.print("\n¿Desea agregar otro producto? (S/N): ");
                        continuar = sc.nextLine();
                    }
                }

                System.out.println("\nRegistro de comanda finalizado.");
            }
        }
    }

    // CALCULAR TOTAL DE UNA MESA

    public static double calcularTotalMesa(int posicionMesa) {

        double total = 0;

        for (int i = 0; i < totalProductosMesa[posicionMesa]; i++) {

            total = total +
                (preciosComanda[posicionMesa][i] * cantidadesMesa[posicionMesa][i]);
        }

        return total;
    }
}
