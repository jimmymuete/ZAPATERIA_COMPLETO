# Semana 04 - Herencia

## 📝 Descripción
En esta semana se crea la clase Padre Persona que le hereda atributos y métodos a las subclases Empleado y Cliente de la Zapatería "Paso Firme".

## 🎯 Objetivos Cumplidos
✅ Identificar jerarquías "es-un" en el dominio de la zapatería  
✅ Crear clases padre (superclases) - Persona como clase base  
✅ Implementar herencia con extends  
✅ Usar super() para llamar constructores padre  
✅ Sobrescribir métodos con @Override  
✅ Aplicar polimorfismo mediante arrays de tipo Persona

## 📂 Archivos Entregados
* `src/Persona.java` - Clase padre abstracta
* `src/Empleado.java` - Subclase de la clase Persona
* `src/Cliente.java` - Subclase de la clase Persona
* `src/Main.java` - Programa de demostración con polimorfismo
* `docs/JERARQUIA.md` - Documentación de la jerarquía de clases

## 📊 Contexto del Dominio
Paso Firme es una zapatería que ofrece servicios de venta de calzado, reparación, mantenimiento y personalización de zapatos. Cuenta con 8 empleados y atiende aproximadamente 100 clientes semanales.

## 🏗️ Estructura de Herencia

### Jerarquía Implementada
```
                       Persona
                          |
                     +----+----+
                     |         |
                |Empleado| |Cliente|
```

### Relación "es-un"
* Un Empleado ES UNA Persona
* Un Cliente ES UNA Persona

Ambos comparten características comunes (nombre, identificación, edad, dirección, email) pero tienen atributos y comportamientos específicos según su rol en la zapatería.

## 🔍 Conceptos de Herencia Aplicados

### 1. Clase Padre (Persona)
* Clase abstracta que define la estructura base
* Contiene atributos comunes a empleados y clientes
* Define métodos compartidos: `mostrarInformacion()`, `esMayorDeEdad()`
* Declara método abstracto: `inscribirEnServicio()`

### 2. Clases Hijas

#### Empleado
* **Hereda de:** Persona
* **Atributos adicionales:** especialidad, horario
* **Comportamiento específico:** Se asigna para operar servicios
* **Sobrescribe:** `inscribirEnServicio()` para asignación de empleados

#### Cliente
* **Hereda de:** Persona
* **Atributos adicionales:** comprasRealizadas, activo
* **Comportamiento específico:** Se inscribe para recibir servicios, calcula descuentos
* **Sobrescribe:** `inscribirEnServicio()` para inscripción de clientes

## 💡 Características Implementadas

### Uso de super()
```java
public Empleado(String nombre, String direccion, String email, 
                int identificacion, int edad, String especialidad, String horario) {
    super(nombre, direccion, email, identificacion, edad);
    this.especialidad = especialidad;
    this.horario = horario;
}
```

### Sobrescritura de Métodos
```java
@Override
public void inscribirEnServicio(String servicio) {
    System.out.println(nombre + " ha sido inscrito en: " + servicio);
}
```

### Polimorfismo
```java
Persona[] personas = new Persona[3];
personas[0] = new Cliente(...);
personas[1] = new Empleado(...);
personas[2] = new Empleado(...);

for (Persona persona : personas) {
    persona.mostrarInformacion();
    persona.inscribirEnServicio("Limpieza Premium de Calzado");
}
```

## 🎓 Ventajas de la Herencia en Este Dominio
* **Reutilización de código:** Los atributos comunes (nombre, identificación, etc.) se definen una sola vez
* **Mantenibilidad:** Cambios en la información básica de personas se hacen en un solo lugar
* **Polimorfismo:** Permite tratar empleados y clientes de manera uniforme cuando sea necesario
* **Extensibilidad:** Facilita agregar nuevos tipos de personas (ej: Administrador, Proveedor)
* **Organización:** Estructura clara que refleja las relaciones del mundo real

## 🔧 Tecnologías Utilizadas
* Java
* Paradigma Orientado a Objetos
* Herencia
* Polimorfismo
* Clases abstractas

## 📝 Validaciones y Buenas Prácticas
* Uso de modificadores de acceso apropiados (protected para atributos heredados)
* Constructores que utilizan super() correctamente
* Implementación de @Override para claridad
* Uso de instanceof para verificación de tipos en tiempo de ejecución
* Documentación clara de la jerarquía

## 🚀 Posibles Extensiones
* Agregar clase Administrador que herede de Persona
* Implementar clase Proveedor para gestión de insumos y materiales
* Crear interfaces para comportamientos específicos (Pagable, Calificable)
* Agregar más niveles de jerarquía (ej: EmpleadoSenior extends Empleado)