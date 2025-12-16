package co.edu.sena.semana01;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Juan Pérez", "CL 70 31 60", "juan@email.com", 1_010_450_320, 22, 5, true);
        Cliente cliente2 = new Cliente("Pedro Castro", "CL 80 45 23", "pcastro@gmail.com", 1_033_256_400, 35, 0, false);
        
        ServicioZapateria servicio1 = new ServicioZapateria("Reparación de Tacones", "Jorge Veloza", 20, 3, true);
        ServicioZapateria servicio2 = new ServicioZapateria("Limpieza de Calzado", "Daniela Ardila", 10, 4, true);
        
        System.out.println("--- CLIENTES ---");
        cliente1.mostrarInformacion();
        System.out.println();
        cliente2.mostrarInformacion();
        
        System.out.println("\n--- SERVICIOS ---");
        servicio1.showInfo();
        System.out.println("\nCosto total: $" + servicio1.calcularCostoTotal());
        System.out.println();
        servicio2.showInfo();
        servicio2.setActivo(false);
        
        System.out.println("\n--- Después de desactivar ---");
        servicio2.showInfo();
        
        // calcular descuento del cliente
        System.out.println("\nDescuento del cliente: " + (cliente1.calcularDescuentoCompra(5) * 100) + "%");
    }
}