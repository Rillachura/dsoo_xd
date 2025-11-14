import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class SistemaBancario {
    private Map<String, Cuenta> mapaCuentas;
    private Map<String, Cliente> mapaClientes;
    private Map<String, Empleado> mapaEmpleados;
    private String nombreBanco;
    private Operaciones operaciones;

    private static int contadorClientes = 4;
    private static int contadorCuentas = 4;
    private static int contadorEmpleados = 3;

    public SistemaBancario(String nombreBanco) {
        this.operaciones = Main.getOperaciones();
        this.nombreBanco = nombreBanco;
        this.mapaCuentas = new HashMap<>();
        this.mapaClientes = new HashMap<>();
        this.mapaEmpleados = new HashMap<>();

        //empleados iniciales
        Empleado cajeroPrincipal = new Empleado("Luis", "Gómez", "72846315", "958431276", "luis@mail.com", "Av. Libertad 123", "EMP-001", "Cajero", "lgomez", "Lgomez@2025!");
        Empleado adminSucursal = new Empleado("Ana", "Martínez", "49302784", "994205318", "ana@mail.com", "Calle Central 45", "EMP-002", "Administrador", "amartinez", "Amartinez#2025");
        registrarEmpleado(cajeroPrincipal);
        registrarEmpleado(adminSucursal);

        //clientes iniciales
        Cliente clienteDina = new Cliente("Dina", "Boluarte", "74120589", "977412589", "dina.boluarte@gmail.com", "Av. Perú 100", "CLI-0001", new ArrayList<>(), "dina_bolua", "Dina!2025#");
        Cliente clienteJose = new Cliente("Jose", "Jeri", "61908347", "962190347", "jose.jeri@gmail.com", "Calle Lima 200", "CLI-0002", new ArrayList<>(), "jeri_jose", "Jeri@Dev#98");
        Cliente clientePedro = new Cliente("Pedro", "Castillo", "58320714", "985832714", "pedro.castillo@gmail.com", "Calle Norte 300", "CLI-0003", new ArrayList<>(), "pedro_cast", "Pcastle2025!%");
        registrarCliente(clienteDina);
        registrarCliente(clienteJose);
        registrarCliente(clientePedro);

        //cuentas iniciales
        Cuenta cuentaAhorrosDina = new Cuenta("CTA-000001", "Ahorros", 1500);
        Cuenta cuentaCorrienteJose = new Cuenta("CTA-000002", "Corriente", 800);
        Cuenta cuentaAhorrosPedro = new Cuenta("CTA-000003", "Ahorros", 3000);

        //asignar cuentas a los clientes
        clienteDina.agregarCuenta(cuentaAhorrosDina);
        clienteJose.agregarCuenta(cuentaCorrienteJose);
        clientePedro.agregarCuenta(cuentaAhorrosPedro);

        //establecer titulares
        cuentaAhorrosDina.agregarTitular(clienteDina);
        cuentaCorrienteJose.agregarTitular(clienteJose);
        cuentaAhorrosPedro.agregarTitular(clientePedro);

        //registrar cuentas en el banco
        registrarCuenta(cuentaAhorrosDina);
        registrarCuenta(cuentaCorrienteJose);
        registrarCuenta(cuentaAhorrosPedro);
    }

    // Metodos de Registro
    public void registrarCliente(Cliente cliente) { 
        if (cliente != null && !mapaClientes.containsKey(cliente.getDni())) 
            mapaClientes.put(cliente.getDni(), cliente); 
    }

    public void registrarEmpleado(Empleado empleado) { 
        if (empleado != null && !mapaEmpleados.containsKey(empleado.getDni())) 
            mapaEmpleados.put(empleado.getIdEmpleado(), empleado); 
    }

    public void registrarCuenta(Cuenta cuenta) { 
        if (cuenta != null && !mapaCuentas.containsKey(cuenta.getNumeroCuenta())) 
            mapaCuentas.put(cuenta.getNumeroCuenta(), cuenta); 
    }

    // Metodos de busqueda
    public Cliente buscarClientePorDni(String dniCliente) { 
        return mapaClientes.getOrDefault(dniCliente, null); 
    }

    public Empleado buscarEmpleadoPorId(String idEmpleado) { 
        return mapaEmpleados.getOrDefault(idEmpleado, null); 
    }

    public Cuenta buscarCuenta(String numeroCuenta) { 
        return mapaCuentas.getOrDefault(numeroCuenta, null); 
    }

    // Generadores de IDs
    public String generarIdCliente() {
        String id;
        if (contadorClientes < 10) {
            id = "CLI-000" + contadorClientes; // CLI-0001
        } else if (contadorClientes < 100) {
            id = "CLI-00" + contadorClientes; // CLI-0010
        } else if (contadorClientes < 1000) {
            id = "CLI-0" + contadorClientes; // CLI-0100
        } else {
            id = "CLI-" + contadorClientes; // CLI-1000
        }
        contadorClientes++;
        return id;
    }

    public String generarNumeroCuenta() {
        String id;
        if (contadorCuentas < 10) {
            id = "CTA-00000" + contadorCuentas; // CTA-000001
        } else if (contadorCuentas < 100) {
            id = "CTA-0000" + contadorCuentas; // CTA-000010
        } else if (contadorCuentas < 1000) {
            id = "CTA-000" + contadorCuentas; // CTA-000100
        } else if (contadorCuentas < 10000) {
            id = "CTA-00" + contadorCuentas; // CTA-001000
        } else if (contadorCuentas < 100000) {
            id = "CTA-0" + contadorCuentas; // CTA-010000
        } else {
            id = "CTA-" + contadorCuentas; // CTA-100000
        }
        contadorCuentas++;
        return id;
    }

    public String generarIdEmpleado() {
        String id;
        if (contadorEmpleados < 10) {
            id = "EMP-00" + contadorEmpleados; // EMP-001
        } else if (contadorEmpleados < 100) {
            id = "EMP-0" + contadorEmpleados; // EMP-010
        } else {
            id = "EMP-" + contadorEmpleados; // EMP-100
        }
        contadorEmpleados++;
        return id;
    }

    public ArrayList<Cliente> listarClientes() { return new ArrayList<>(mapaClientes.values()); }
    public ArrayList<Empleado> listarEmpleados() { return new ArrayList<>(mapaEmpleados.values()); }
    public ArrayList<Cuenta> listarCuentas() { return new ArrayList<>(mapaCuentas.values()); }

    public double calcularTotalFondos() {
        double totalFondos = 0;
        for (Cuenta cuenta : mapaCuentas.values()) {
            totalFondos += cuenta.getSaldo();
        }
        return totalFondos;
    }

    public void contratarEmpleado(Empleado empAtiende) {
        Scanner sc = new Scanner(System.in);
        SistemaBancario banco = Main.getBanco(); // Permite trabajar con un solo objeto tipo SistemaBancario

        System.out.println("\n=== ENTREVISTA AL EMPLEADO ===");

        Empleado nuevoEmpleado = new Empleado();

        // Nombre
        String nombre;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Cuál es su nombre? ");
            nombre = sc.nextLine().trim().toUpperCase();
        } while (!nuevoEmpleado.setNombre(nombre));

        // Apellido
        String apellido;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Y su apellido? ");
            apellido = sc.nextLine().trim().toUpperCase();
        } while (!nuevoEmpleado.setApellido(apellido));

        // DNI
        String dni;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Su DNI? ");
            dni = sc.nextLine().trim();

            if (Persona.buscarPersonaPorDni(dni) != null) {
                System.out.println("\nYa existe una persona con ese DNI. Registro cancelado.");
                dni = null;
            }
        } while (dni == null || !nuevoEmpleado.setDni(dni));

        // Telefono
        String telefono;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Su teléfono (9 dígitos)? ");
            telefono = sc.nextLine().trim();
            
            if (Persona.buscarPersonaPorTelefono(telefono) != null) {
                System.out.println("\nYa existe una persona con ese TELEFONO. Registro cancelado.");
                telefono = null;
            }
        } while (telefono == null || !nuevoEmpleado.setTelefono(telefono));

        // Correo
        String correo;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Su correo electrónico? ");
            correo = sc.nextLine().trim();
            
            if (Persona.buscarPersonaPorCorreo(correo) != null) {
                System.out.println("\nYa existe una persona con ese CORREO. Registro cancelado.");
                correo = null;
            }
        } while (correo == null || !nuevoEmpleado.setCorreo(correo));

        // Direccion
        System.out.print(empAtiende.getNombre() + ": ¿Dirección? ");
        String direccion = sc.nextLine().trim();
        nuevoEmpleado.setDireccion(direccion);

        // Cargo
        System.out.println(empAtiende.getNombre() + ": Cargos disponibles: ");

        int opcionEmp;
        do { 
            System.out.println("1. Cajero");
            System.out.print("Seleccione una opcion: ");
            opcionEmp = Integer.parseInt(sc.nextLine().trim());
            switch (opcionEmp) {
                case 1 -> nuevoEmpleado.setCargo("Cajero");
                default -> System.out.println("Opcion invalida");
            }
        } while (opcionEmp != 1);
        
        // Usuario
        String usuario;
        do {
            System.out.print(empAtiende.getNombre() + ": Ingrese un nombre de usuario: ");
            usuario = sc.nextLine().trim();
            if (Persona.buscarPersonaPorUsuario(usuario) != null) {
                System.out.println("Ese nombre de usuario ya está en uso. Intente otro.");
                usuario = null;
            }
        } while (usuario == null || usuario.isEmpty());
        nuevoEmpleado.setUsuario(usuario);

        // Contraseña
        String contrasena;
        do {
            System.out.print(empAtiende.getNombre() + ": Ingrese una contraseña: ");
            contrasena = sc.nextLine().trim();
            if (contrasena.length() < 4) {
                System.out.println("La contraseña debe tener al menos 4 caracteres.");
                contrasena = null;
            }
        } while (contrasena == null);
        nuevoEmpleado.setContrasena(contrasena);

        // Crear ID único para empleado
        String idEmpleado = banco.generarIdEmpleado();
        nuevoEmpleado.setIdEmpleado(idEmpleado);

        // Registrar ambos en el sistema
        banco.registrarEmpleado(nuevoEmpleado);
        Persona.getPersonasRegistradas().add(nuevoEmpleado);

        System.out.println("\nEmpleado registrado con éxito.");
        System.out.println("ID Emplado: " + idEmpleado);
        System.out.println("Cargo Empleado: " + nuevoEmpleado.getCargo());
    }

    public Persona iniciarSesion(String usuario, String contrasena) {
        for (Persona p : Persona.getPersonasRegistradas()) {
            if (p.getUsuario() != null && 
                p.getContrasena() != null &&
                p.getUsuario().equals(usuario) &&
                p.getContrasena().equals(contrasena)) {
                return p;
            }
        }
        return null;
    }

    // ========== MENU CLIENTE ==========
    public void mostrarMenuCliente(Cliente cliente) {
        Scanner sc = new Scanner(System.in);
        
        int opcion;
        do { 
            System.out.println("\n=== MENU DEL CLIENTE ===");
            System.out.println("Bienvenido, " + cliente.getNombre());
            System.out.println("1. Ver mis cuentas");
            System.out.println("2. Ingresar a una cuenta");
            System.out.println("3. Crear cuenta");
            System.out.println("4. Actualizar datos");
            System.out.println("5. Cerrar sesion");
            System.out.print("Seleccione una opcion: ");
            String entrada = sc.nextLine();
            if (!Validador.esSoloNumeros(entrada)){
                System.out.println("Ingrese un NUMERO valido");
                continue;
            }
            opcion = Integer.parseInt(entrada);

            switch (opcion) {
                case 1 -> {
                    System.out.println("\n=== LISTA DE CUENTAS ===");
                    if (cliente.getCuentas().isEmpty()){
                        System.out.println("No tiene cuentas registradas");
                    } else {
                        for (Cuenta c : cliente.getCuentas()) {
                            System.out.println(c);
                        }
                    }
                }
                case 2 -> {
                    if (cliente.getCuentas().isEmpty()){
                        System.out.println("No tiene cuentas registradas");
                        break;
                    }
                    System.out.println("\n=== SELECCIONE UNA CUENTA ===");
                    for (int i = 0; i<cliente.getCuentas().size(); i++){
                        System.out.println((i + 1) + ". " + cliente.getCuentas().get(i).getNumeroCuenta());
                    }
                    System.out.print("Seleccione una cuenta: ");
                    String entradaCuenta = sc.nextLine().trim();

                    if (!Validador.esSoloNumeros(entradaCuenta)){
                        System.out.println("Ingrese un NUMERO valido");
                        break;
                    }

                    int indice = Integer.parseInt(entradaCuenta) - 1;
                    if (indice < 0 || indice >= cliente.getCuentas().size()){
                        System.out.println("Cuenta no valida.");
                        break;
                    }

                    Cuenta cuentaSeleccionada = cliente.getCuentas().get(indice);
                    mostrarMenuCuenta(cliente, cuentaSeleccionada);
                }
                case 3 -> {
                    System.out.println("\n=== CREAR NUEVA CUENTA ===");
                    System.out.print("Ingrese tipo de cuenta (Ahorros / Corriente): ");
                    String tipoCuenta = sc.nextLine().trim().toUpperCase();

                    if (!tipoCuenta.equals("AHORROS") && !tipoCuenta.equals("CORRIENTE")){
                        System.out.println("Tipo de cuenta no valido o dato no valido");
                        break;
                    }

                    String numeroCuenta = generarNumeroCuenta();
                    Cuenta nuevaCuenta = new Cuenta(numeroCuenta, tipoCuenta, 0.0);

                    cliente.agregarCuenta(nuevaCuenta);
                    registrarCuenta(nuevaCuenta);

                    System.out.println("Cuenta creada exitosamente.");
                    System.out.println("Numero de cuenta: " + numeroCuenta);
                    System.out.println("Tipo: " + tipoCuenta);
                }
                case 4 -> {
                    System.out.println("\n=== ACTUALIZAR DATOS ===");
                    System.out.print("Nuevo teléfono: ");
                    cliente.setTelefono(sc.nextLine().trim());
                    System.out.print("Nuevo correo: ");
                    cliente.setCorreo(sc.nextLine().trim());
                    System.out.println("Datos actualizados correctamente.");
                }
                case 5 -> {
                    System.out.println("Cerrando sesion...");
                    return;
                }
                default -> System.out.println("Opcion no valida");
            }
        } while (true);
    }

    public void mostrarMenuCuenta(Cliente cliente, Cuenta cuenta) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do { 
            System.out.println("\n=== MENÚ DE CUENTA ===");
            System.out.println("Cuenta: " + cuenta.getNumeroCuenta() + " | Saldo: S/." + cuenta.getSaldo());
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Ver historial de transacciones");
            System.out.println("4. Regresar al menú del cliente");
            System.out.print("Seleccione una opcion: ");

            String entrada = sc.nextLine().trim();
            if (!Validador.esSoloNumeros(entrada)){
                System.out.println("Ingrese un NUMERO valido");
                continue;
            }

            opcion = Integer.parseInt(entrada);
            switch (opcion) {
                case 1 -> {
                    Main.mostrarEmpleados();
                    Empleado cajero1 = Main.elegirEmpleadoAtencion();
                    System.out.println("\nEl empleado/a " + cajero1.getNombre() + " lo atendera ahora.");

                    System.out.print("Ingrese monto a depositar: ");
                    String montoEntrada1 = sc.nextLine().trim();
                    if (!Validador.esMontoValido(montoEntrada1)) {
                        System.out.println("Ingrese un monto valido");
                        break;
                    }

                    double montoDep = Double.parseDouble(montoEntrada1);
                    Deposito deposito = operaciones.RegistrarDeposito(cliente, cuenta, cajero1, montoDep);

                    if (deposito != null) {
                        System.out.println("Deposito realizado correctamente.");
                    }
                }

                case 2 -> {
                    Main.mostrarEmpleados();
                    Empleado cajero2 = Main.elegirEmpleadoAtencion();
                    System.out.println("\nEl empleado/a " + cajero2.getNombre() + " lo atendera ahora.");

                    System.out.print("Ingrese monto a retirar: ");
                    String montoEntrada2 = sc.nextLine().trim();
                    if (!Validador.esMontoValido(montoEntrada2)) {
                        System.out.println("Ingrese un monto valido");
                        break;
                    }

                    double montoRet = Double.parseDouble(montoEntrada2);
                    Retiro retiro = operaciones.RegistrarRetiro(cliente, cuenta, cajero2, montoRet);

                    if (retiro != null) {
                        System.out.println("Retiro realizado correctamente.");
                    }
                }
                case 3 -> cuenta.imprimirHistorial();
                case 4 -> {
                    System.out.println("Regresando al menu de cliente...");
                    return;
                }
                default -> System.out.println("Opcion no valida");
            }
        } while (true);
    }
    // ==================================

    // ========== MENU CAJERO ==========
    public void mostrarMenuCajero(Empleado cajero){
        Scanner sc = new Scanner(System.in);
        
        int opcion;
        do {
            System.out.println("\n====== MENÚ CAJERO ======");
            System.out.println("1. Buscar cliente por DNI");
            System.out.println("2. Depositar en una cuenta");
            System.out.println("3. Retirar de una cuenta");
            System.out.println("4. Consultar saldo de una cuenta");
            System.out.println("5. Ver historial de transacciones");
            System.out.println("6. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            String entrada = sc.nextLine();
            if (!Validador.esSoloNumeros(entrada)){
                System.out.println("Ingrese un NUMERO valido");
                continue;
            }
            opcion = Integer.parseInt(entrada);

            switch (opcion) {
                case 1 -> buscarClienteCajero();
                case 2 -> depositarComoCajero(cajero);
                case 3 -> retirarComoCajero(cajero);
                case 4 -> consultarSaldoCajero();
                case 5 -> verHistorialCajero();
                case 6 -> { System.out.println("Sesión cerrada."); return; }
                default -> System.out.println("Opción no válida.");
            }

        } while (true);
    }
    
    private void buscarClienteCajero() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese DNI del cliente: ");
        String dni = sc.nextLine().trim();

        if (!Validador.esDniValido(dni)) {
            System.out.println("DNI no valido");
            return;
        }

        Cliente c = mapaClientes.get(dni);

        if (c == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        System.out.println("Cliente encontrado: " + c);
    }
    
    private void depositarComoCajero(Empleado cajero) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero de cuenta: CTA-");
        String numCuenta = sc.nextLine();

        if (!Validador.esSoloNumeros(numCuenta)) {
            System.out.println("Numero de cuenta no valido");
            return;
        }

        String codigo = "CTA-" + numCuenta;
        Cuenta cuenta = mapaCuentas.get(codigo);

        if (cuenta == null) {
            System.out.println("Cuenta no encontrada.");
            return;
        }

        System.out.print("Monto a depositar: ");
        String entradaMonto = sc.nextLine().trim();

        if (!Validador.esMontoValido(entradaMonto)) {
            System.out.println("Ingrese un monto valido");
            return;
        }

        double monto = Double.parseDouble(entradaMonto);

        Cliente titular = cuenta.mostrarTitulares().get(0);
        Transaccion t = cuenta.depositar(monto, cajero, titular);

        if (t != null) {
            System.out.println("Deposito realizado: " + t);
        } else {
            System.out.println("Deposito cancelado.");
        }
    }
    
    private void retirarComoCajero(Empleado cajero) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero de cuenta: CTA-");
        String numCuenta = sc.nextLine();

        if (!Validador.esSoloNumeros(numCuenta)) {
            System.out.println("Numero de cuenta no valido");
            return;
        }

        String codigo = "CTA-" + numCuenta;
        Cuenta cuenta = mapaCuentas.get(codigo);

        if (cuenta == null) {
            System.out.println("Cuenta no encontrada.");
            return;
        }

        System.out.print("Monto a retirar: ");
        String entradaMonto = sc.nextLine().trim();

        if (!Validador.esMontoValido(entradaMonto)) {
            System.out.println("Ingrese un monto valido");
            return;
        }

        double monto = Double.parseDouble(entradaMonto);

        Cliente titular = cuenta.mostrarTitulares().get(0);
        Transaccion t = cuenta.retirar(monto, cajero, titular);

        if (t != null) {
            System.out.println("Retiro realizado: " + t);
        } else {
            System.out.println("Retiro cancelado.");
        }
    }
    
    private void consultarSaldoCajero() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero de cuenta: CTA-");
        String numCuenta = sc.nextLine();
        if (!Validador.esSoloNumeros(numCuenta)) {
            System.out.println("Numero de cuenta no valido");
            return;
        }

        String codigo = "CTA-" + numCuenta;
        Cuenta cuenta = mapaCuentas.get(codigo);

        if (cuenta == null) {
            System.out.println("Cuenta no encontrada.");
            return;
        }

        System.out.println("Saldo actual: " + cuenta.getSaldo());
    }
    
    private void verHistorialCajero() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero de cuenta: CTA-");
        String numCuenta = sc.nextLine();
        if (!Validador.esSoloNumeros(numCuenta)) {
            System.out.println("Numero de cuenta no valido");
            return;
        }

        String codigo = "CTA-" + numCuenta;
        Cuenta cuenta = mapaCuentas.get(codigo);

        if (cuenta == null) {
            System.out.println("Cuenta no encontrada.");
            return;
        }

        System.out.println("=== HISTORIAL DE TRANSACCIONES ===");
        for (Transaccion t : cuenta.mostrarHistorial()) {
            System.out.println(t);
        }
    }
    // ==================================
   
    // ========== MENU ADMIN ==========
    public void mostrarMenuAdministrador(Empleado admin) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n========== MENÚ ADMINISTRADOR ==========");
            System.out.println("Bienvenido, " + admin.getNombre());
            System.out.println("-----------------------------------------");
            System.out.println("1. Registrar empleado");
            System.out.println("2. Registrar cliente");
            System.out.println("3. Registrar cuenta");
            System.out.println("4. Eliminar empleado");
            System.out.println("5. Eliminar cliente");
            System.out.println("6. Eliminar cuenta");
            System.out.println("7. Mostrar todos los empleados");
            System.out.println("8. Mostrar todos los clientes");
            System.out.println("9. Mostrar todas las cuentas");
            System.out.println("10. Cerrar sesión");
            System.out.print("Seleccione una opción: ");

            String entrada = sc.nextLine();
            if (!Validador.esSoloNumeros(entrada)){
                System.out.println("Ingrese un NUMERO valido");
                continue;
            }
            opcion = Integer.parseInt(entrada);

            switch (opcion) {
                case 1 -> {
                    registrarEmpleado();
                }
                case 2 -> {
                    admin.registrarCliente(admin);
                }
                case 3 -> {
                    registrarCuenta();
                }
                case 4 -> {
                    eliminarEmpleado();
                }
                case 5 -> {
                    eliminarCliente();
                }
                case 6 -> {
                    eliminarCuenta();
                }
                case 7 -> {
                    System.out.println("\n=== EMPLEADOS REGISTRADOS ===");
                    for (Empleado e : mapaEmpleados.values()) {
                        System.out.println(e);
                    }
                }
                case 8 -> {
                    System.out.println("\n=== CLIENTES REGISTRADOS ===");
                    for (Cliente c : mapaClientes.values()) {
                        System.out.println(c);
                    }
                }
                case 9 -> {
                    System.out.println("\n=== CUENTAS REGISTRADAS ===");
                    for (Cuenta cta : mapaCuentas.values()) {
                        System.out.println(cta);
                    }
                }
                case 10 -> {
                    System.out.println("Sesión cerrada.");
                    return;
                }

                default -> System.out.println("Opción inválida.");
            }

        } while (true);
    }
    
    public boolean confirmarAccion(Scanner sc, String mensaje) {
        System.out.print(mensaje + " (S/N): ");
        String r = sc.nextLine().trim().toUpperCase();

        while (!r.equals("S") && !r.equals("N")) {
            System.out.print("Ingrese S o N: ");
            r = sc.nextLine().trim().toUpperCase();
        }
        return r.equals("S");
    }
    
    public void registrarCuenta() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== CREAR CUENTA ===");

        System.out.print("DNI del cliente: ");
        String dni = sc.nextLine().trim();

        Cliente cliente = buscarClientePorDni(dni);

        if (cliente == null) {
            System.out.println("No existe cliente con ese DNI.");
            return;
        }

        System.out.print("Ingrese tipo de cuenta (Ahorros / Corriente): ");
        String tipoCuenta = sc.nextLine().trim().toUpperCase();

        if (!tipoCuenta.equals("AHORROS") && !tipoCuenta.equals("CORRIENTE")){
            System.out.println("Tipo de cuenta no valido o dato no valido");
            return;
        }

        System.out.print("Saldo inicial: ");
        String entradaSaldo = sc.nextLine().trim();
        if (!Validador.esMontoValido(entradaSaldo)) {
            System.out.println("Monto no valido");
            return;
        }

        double saldo = Double.parseDouble(entradaSaldo);

        String numeroCuenta = generarNumeroCuenta();

        Cuenta nueva = new Cuenta(numeroCuenta, tipoCuenta, saldo);

        mapaCuentas.put(numeroCuenta, nueva);
        cliente.agregarCuenta(nueva);

        System.out.println("Cuenta creada: " + numeroCuenta);
    }
    
    public void eliminarEmpleado() {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID del empleado: EMP-");
        String id = sc.nextLine().trim();
        if (!Validador.esSoloNumeros(id)) {
            System.out.println("Id no valido");
            return;
        }
        String codigo = "EMP-" + id;
        Empleado e = mapaEmpleados.get(codigo);

        if (e == null) {
            System.out.println("No existe empleado.");
            return;
        }

        if (!confirmarAccion(sc, "¿Eliminar al empleado " + e.getNombre() + "?")) {
            System.out.println("Cancelado.");
            return;
        }

        mapaEmpleados.remove(codigo);
        Persona.getPersonasRegistradas().remove(e);

        System.out.println("Empleado eliminado.");
    }
    
    public void eliminarCliente() {
        Scanner sc = new Scanner(System.in);

        System.out.print("DNI del cliente: ");
        String dni = sc.nextLine().trim();
        if (!Validador.esDniValido(dni)) {
            System.out.println("DNI no valido");
            return;
        }
        Cliente c = buscarClientePorDni(dni);

        if (c == null) {
            System.out.println("El cliente no existe.");
            return;
        }

        if (!confirmarAccion(sc, "¿Eliminar al cliente " + c.getNombre() + "?")) {
            System.out.println("Cancelado.");
            return;
        }

        mapaClientes.remove(c.getDni());
        Persona.getPersonasRegistradas().remove(c);

        System.out.println("Cliente eliminado.");
    }
    
    public void eliminarCuenta() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número de cuenta: CTA-");
        String num = sc.nextLine().trim();

        if (!Validador.esSoloNumeros(num)) {
            System.out.println("Numero de cuenta no valido");
            return;
        }

        String codigo = "CTA-" + num;
        Cuenta c = mapaCuentas.get(codigo);

        if (c == null) {
            System.out.println("No existe esa cuenta.");
            return;
        }

        if (!confirmarAccion(sc, "¿Eliminar la cuenta " + codigo + "?")) {
            System.out.println("Cancelado.");
            return;
        }

        mapaCuentas.remove(codigo);

        System.out.println("Cuenta eliminada.");
    }
    
    public void registrarEmpleado() {
        Scanner sc = new Scanner(System.in);
        SistemaBancario banco = Main.getBanco(); // Permite trabajar con un solo objeto tipo SistemaBancario

        System.out.println("\n=== REGISTRO DE EMPLEADO ===");

        Empleado nuevoEmpleado = new Empleado();

        // Nombre
        String nombre;
        do { 
            System.out.print("Nombre: ");
            nombre = sc.nextLine().trim().toUpperCase();
        } while (!nuevoEmpleado.setNombre(nombre));

        // Apellido
        String apellido;
        do { 
            System.out.print("Apellido: ");
            apellido = sc.nextLine().trim().toUpperCase();
        } while (!nuevoEmpleado.setApellido(apellido));

        // DNI
        String dni;
        do { 
            System.out.print("DNI: ");
            dni = sc.nextLine().trim();

            if (Persona.buscarPersonaPorDni(dni) != null) {
                System.out.println("\nYa existe una persona con ese DNI. Registro cancelado.");
                dni = null;
            }
        } while (dni == null || !nuevoEmpleado.setDni(dni));

        // Telefono
        String telefono;
        do { 
            System.out.print("Telefono: ");
            telefono = sc.nextLine().trim();
            
            if (Persona.buscarPersonaPorTelefono(telefono) != null) {
                System.out.println("\nYa existe una persona con ese TELEFONO. Registro cancelado.");
                telefono = null;
            }
        } while (telefono == null || !nuevoEmpleado.setTelefono(telefono));

        // Correo
        String correo;
        do { 
            System.out.print("Correo: ");
            correo = sc.nextLine().trim();
            
            if (Persona.buscarPersonaPorCorreo(correo) != null) {
                System.out.println("\nYa existe una persona con ese CORREO. Registro cancelado.");
                correo = null;
            }
        } while (correo == null || !nuevoEmpleado.setCorreo(correo));

        // Direccion
        System.out.print("Direccion: ");
        String direccion = sc.nextLine().trim();
        nuevoEmpleado.setDireccion(direccion);
        
        // Usuario
        String usuario;
        do {
            System.out.print("Usuario: ");
            usuario = sc.nextLine().trim();
            if (Persona.buscarPersonaPorUsuario(usuario) != null) {
                System.out.println("Ese nombre de usuario ya está en uso. Intente otro.");
                usuario = null;
            }
        } while (usuario == null || usuario.isEmpty());
        nuevoEmpleado.setUsuario(usuario);

        // Contraseña
        String contrasena;
        do {
            System.out.print("Contraseña: ");
            contrasena = sc.nextLine().trim();
            if (contrasena.length() < 4) {
                System.out.println("La contraseña debe tener al menos 4 caracteres.");
                contrasena = null;
            }
        } while (contrasena == null);
        nuevoEmpleado.setContrasena(contrasena);

        // Cargo
        int opcionEmp;
        do {
            System.out.println("Cargo : ");
            System.out.println("1. Cajero");
            System.out.println("2. Administrador");
            System.out.print("Seleccione un opción: ");

            String entrada = sc.nextLine();

            if (!Validador.esSoloNumeros(entrada)) {
                System.out.println("Ingrese un NUMERO válido.");
                continue;
            }

            opcionEmp = Integer.parseInt(entrada);

            if (opcionEmp == 1) {
                nuevoEmpleado.setCargo("Cajero");
                break;
            } else if (opcionEmp == 2) {
                nuevoEmpleado.setCargo("Administrador");
                break;
            } else {
                System.out.println("Opción inválida.");
            }

        } while (true);

        // Crear ID único para empleado
        String idEmpleado = banco.generarIdEmpleado();
        nuevoEmpleado.setIdEmpleado(idEmpleado);

        // Registrar ambos en el sistema
        banco.registrarEmpleado(nuevoEmpleado);
        Persona.getPersonasRegistradas().add(nuevoEmpleado);

        System.out.println("\nEmpleado registrado con éxito.");
        System.out.println("ID Emplado: " + idEmpleado);
        System.out.println("Cargo Empleado: " + nuevoEmpleado.getCargo());
    }
    // ================================
}