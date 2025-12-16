package co.edu.sena.semana04;

public abstract class Persona {
    protected String nombre;
    protected String direccion;
    protected String email;
    protected int identificacion;
    protected int edad;
    
    public Persona(String nombre, String direccion, String email, int identificacion, int edad) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.email = email;
        this.identificacion = identificacion;
        this.edad = edad;
    }
    
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Email: " + email);
        System.out.println("Identificación: " + identificacion);
        System.out.println("Edad: " + edad);
    }
    
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }
    
    // Método abstracto que será implementado por las clases hijas
    public abstract void inscribirEnServicio(String servicio);
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public int getEdad() {
        return edad;
    }
}