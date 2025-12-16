Semana 03 - Principios de Encapsulación y Constructores
📝 Descripción
En esta semana se mejoran las clases creadas anteriormente de la Zapatería "Paso Firme", encapsulando datos y creando métodos privados.
🎯 Objetivos Cumplidos

✅ Encapsulación completa (atributos private, getters/setters)
✅ Sobrecarga de constructores (múltiples constructores)
✅ Validaciones en setters y constructores
✅ Modificadores de acceso apropiados
✅ Métodos auxiliares privados

📂 Archivos Entregados

src/ImproveEmpleado.java - Clase de empleados de la Zapatería "Paso Firme"
src/ImproveAreaServicio.java - Clase relacionada con la clase Empleado
src/ImproveServicioZapateria.java - Clase principal de servicios de la Zapatería
src/ImproveCliente.java - Clase de clientes
src/Main.java - Programa de demostración

📊 Contexto del Dominio
Paso Firme es una zapatería que ofrece servicios de venta de calzado, reparación, mantenimiento y personalización de zapatos. Cuenta con 8 empleados y atiende aproximadamente 100 clientes semanales.
🔍 Mejoras Implementadas
Encapsulación

Todos los atributos son private
Acceso controlado mediante getters y setters
Validaciones en todos los métodos setter

Constructores

Constructor por defecto para cada clase
Constructor con parámetros completo
Constructor con parámetros básicos (en Cliente)

Validaciones Implementadas

Empleado:

Nombre no vacío
ID positivo
Horarios válidos (0-24)
Número de servicios no negativo


Cliente:

Email válido (debe contener @)
Edad entre 18-100 años
Identificación positiva
Compras realizadas no negativas


ServicioZapateria:

Capacidad positiva
Duración mayor a 0 horas
Nombre de servicio no vacío


AreaServicio:

ID positivo
Capacidad de calzado positiva
Empleado no nulo
Cantidad de equipamiento no negativa



📝 Conceptos Aplicados

Encapsulación: Protección de datos mediante modificadores de acceso
Validación de datos: Verificación en setters y constructores
Constructores sobrecargados: Flexibilidad en la creación de objetos
Métodos auxiliares privados: Reutilización de lógica de validación
toString() override: Representación textual de objetos

🏷️ Tecnologías

Java
Paradigma Orientado a Objetos
Principios de Encapsulación
Sobrecarga de constructores
