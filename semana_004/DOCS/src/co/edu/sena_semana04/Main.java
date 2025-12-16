package co.edu.sena.semana04;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ZAPATERÍA PASO FIRME ===\n");
        
        // Array polimórfico
        Persona[] personas = new Persona[3];
        personas[0] = new Cliente("Ana Mejía", "CL 70 3 25", "amejia@hotmail.com", 1015243012, 33, 3, true);
        personas[1] = new Empleado("Luis Torres", "CR 24 36 20", "ltorres@email.com", 79450123, 28, "Reparación y Mantenimiento", "08:00AM-16:00PM");
        personas[2] = new Empleado("María Aldana", "CL 70B 60 33", "maldana@gmail.com", 37451260, 35, "Limpieza y Personalización", "09:00AM-17:00PM");
        
        // Polimorfismo en acción
        for (Persona persona : personas) {
            persona.mostrarInformacion();
            System.out.println("¿Es mayor de edad?: " + (persona.esMayorDeEdad() ? "Sí" : "No"));
            
            System.out.println("\n--- Inscripción en Servicio ---");
            persona.inscribirEnServicio("Limpieza Premium de Calzado");
            
            // Downcasting para acceder a métodos específicos
            if (persona instanceof Cliente) {
                Cliente cliente = (Cliente) persona;
                System.out.println("Descuento aplicable: " + (cliente.calcularDescuentoCompra() * 100) + "%");
            } else if (persona instanceof Empleado) {
                Empleado empleado = (Empleado) persona;
                System.out.println("Especialidad del empleado: " + empleado.getEspecialidad());
            }
            
            System.out.println("========================================\n");
        }
        
        // Demostración adicional de polimorfismo
        System.out.println("\n=== RESUMEN DE PERSONAL ===");
        int totalClientes = 0;
        int totalEmpleados = 0;
        
        for (Persona persona : personas) {
            if (persona instanceof Cliente) {
                totalClientes++;
            } else if (persona instanceof Empleado) {
                totalEmpleados++;
            }
        }
        
        System.out.println("Total de clientes: " + totalClientes);
        System.out.println("Total de empleados: " + totalEmpleados);
        System.out.println("Total de personas: " + personas.length);
    }
}