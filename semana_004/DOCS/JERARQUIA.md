# Jerarquía de Clases - Semana 04

## Diagrama

```
                       Persona
                          |
                     +----+----+
                     |         |
                |Empleado| |Cliente|

```

## Justificación
Esta jerarquía representa a algunas de las personas que están involucradas en la Zapatería "Paso Firme". Tanto los empleados como los clientes comparten características comunes como persona (nombre, identificación, edad), pero cada uno tiene atributos y comportamientos específicos según su rol en la zapatería.

## Atributos Heredados
* nombre (String)
* identificacion (int)
* direccion (String)
* email (String)
* edad (int)

## Métodos Heredados
* `mostrarInformacion()`: Muestra la información básica de la persona
* `esMayorDeEdad()`: Verifica si la persona es mayor de edad

## Métodos Sobrescritos
`inscribirEnServicio()`: Con este método se pueden inscribir tanto a empleados como a clientes a cualquier servicio ofrecido por la zapatería.
* **Empleados:** Se registran para operar servicios específicos (reparación, limpieza, personalización, mantenimiento)
* **Clientes:** Se inscriben para recibir servicios de zapatería

## 📂 Archivos Entregados
* `src/Persona.java` - Clase base abstracta
* `src/Empleado.java` - Clase derivada para empleados
* `src/Cliente.java` - Clase derivada para clientes
* `src/Main.java` - Programa de demostración con polimorfismo

## 🎯 Conceptos Aplicados
1. ✅ Herencia: Empleado y Cliente heredan de Persona
2. ✅ Polimorfismo: Array de tipo Persona conteniendo objetos de diferentes clases
3. ✅ Sobrescritura de métodos: Implementación específica de inscribirEnServicio()
4. ✅ Clase abstracta: Persona como clase base
5. ✅ super: Uso del constructor y métodos de la clase padre

## 📊 Contexto del Dominio
Paso Firme es una zapatería que ofrece servicios de venta de calzado, reparación, mantenimiento y personalización de zapatos. Cuenta con 8 empleados y atiende aproximadamente 100 clientes semanales.