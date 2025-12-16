package co.edu.sena.semana03;

public class ImproveCliente {
    // Atributos (todos privados)
    private String nombre;
    private String direccion;
    private String email;
    private int identificacion;
    private int edad;
    private int comprasRealizadas;
    private boolean activo;

    // Constructor por defecto (sin parámetros)
    public ImproveCliente() {
        this.nombre = "Desconocido";
        this.direccion = "No especificada";
        this.email = "no-email@example.com";
        this.identificacion = 0;
        this.edad = 18;
        this.comprasRealizadas = 0;
        this.activo = false; // Por defecto el cliente está inactivo
    }

    // Constructor con parámetros básicos
    public ImproveCliente(String nombre, String email, int identificacion) {
        this.nombre = nombre;
        setEmail(email);  // Usamos el setter para validación
        setIdentificacion(identificacion); // Usamos el setter para validación
        this.direccion = "No especificada";  // Valor por defecto
        this.edad = 18;  // Edad por defecto
        this.comprasRealizadas = 0;  // No tiene compras al principio
        this.activo = false;  // Cliente inactivo por defecto
    }

    // Constructor completo (con todos los atributos)
    public ImproveCliente(String nombre, String direccion, String email, int identificacion, int edad, int comprasRealizadas, boolean activo) {
        setNombre(nombre);  // Usamos el setter para validación
        setDireccion(direccion);  // Usamos el setter para validación
        setEmail(email);  // Usamos el setter para validación
        setIdentificacion(identificacion);  // Usamos el setter para validación
        setEdad(edad);  // Usamos el setter para validación
        setComprasRealizadas(comprasRealizadas);  // Usamos el setter para validación
        setActivo(activo);
    }

    // Método void (imprime información)
    public void mostrarInformacion() {
        System.out.println("=== CLIENTE ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Dirección: " + getDireccion());
        System.out.println("Email: " + getEmail());
        System.out.println("Identificación: " + getIdentificacion());
        System.out.println("Edad: " + getEdad());
        System.out.println("Compras realizadas: " + getComprasRealizadas());
        System.out.println("Estado: " + (isActivo() ? "ACTIVO" : "INACTIVO"));
    }

    // Método que retorna valor calculado (Descuento)
    public double calcularDescuentoCompra() {
        return calcularDescuentoCompra(getComprasRealizadas());
    }

    // Método calculador de descuento
    private double calcularDescuentoCompra(int comprasRealizadas) {
        double descuento;
        // Descuento para clientes frecuentes
        if (comprasRealizadas > 4) {
            descuento = 0.15; // 15% de descuento
        } else {
            descuento = 0.05; // 5% de descuento regular
        }
        return descuento;
    }

    // Métodos Getter (tienen acceso público)
    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getEmail() {
        return email;
    }

    public int getIdentificacion() {
        return identificacion;
    }

    public int getEdad() {
        return edad;
    }

    public int getComprasRealizadas() {
        return comprasRealizadas;
    }

    public boolean isActivo() {
        return activo;
    }

    // Métodos Setter con validaciones (tienen acceso público)

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("Error: El nombre no puede ser vacío.");
        }
    }

    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.trim().isEmpty()) {
            this.direccion = direccion;
        } else {
            System.out.println("Error: La dirección no puede ser vacía.");
        }
    }

    public void setEmail(String email) {
        if (email != null && !email.trim().isEmpty() && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Error: El email debe ser válido.");
        }
    }

    public void setIdentificacion(int identificacion) {
        if (identificacion > 0) {
            this.identificacion = identificacion;
        } else {
            System.out.println("Error: La identificación debe ser positiva.");
        }
    }

    public void setEdad(int edad) {
        if (edad >= 18 && edad <= 100) { // Validación de edad entre 18 y 100 años
            this.edad = edad;
        } else {
            System.out.println("Error: La edad debe ser válida (18-100).");
        }
    }

    public void setComprasRealizadas(int comprasRealizadas) {
        if (comprasRealizadas >= 0) { // Validación para evitar números negativos
            this.comprasRealizadas = comprasRealizadas;
        } else {
            System.out.println("Error: El número de compras realizadas no puede ser negativo.");
        }
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Métodos auxiliares privados (pueden ser usados para validaciones internas)
    private boolean esEmailValido(String email) {
        return email != null && email.contains("@");
    }

    private boolean esEdadValida(int edad) {
        return edad >= 18 && edad <= 100;
    }
}