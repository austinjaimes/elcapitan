Proyecto: Sistema de comandas – Restaurante El Capitán

Módulo 1. Inicio de sesión
El sistema debe llevar:
- Inicio de sesión con usuario y contraseña.
- Un usuario y contraseña compartidos para todos los empleados.
- Máximo 3 intentos para ingresar.
- Si los datos son incorrectos después de los 3 intentos, no permitir el acceso.
  
Módulo 2. Gestión de platillos
El sistema debe llevar:
- Registro de nuevos platillos.
- Cada platillo debe tener una clave alfanumérica de exactamente 10 caracteres.
- Las claves no se pueden repetir.
- Registro del nombre del platillo.
- Registro del precio.
- Clasificación por categorías:
  - Entradas.
  - Platos fuertes.
  - Bebidas.
  - Postres.
- Consultar todos los platillos registrados.
- Cambiar el estado de un platillo entre disponible y agotado.
- Si un platillo está agotado, debe aparecer indicado en el menú.
- No se deben poder modificar ni eliminar platillos que ya hayan sido pedidos.
  
Módulo 3. Consulta del menú
El sistema debe llevar:
- Mostrar todos los platillos registrados.
- Organizar los platillos por categorías.
- Mostrar nombre, clave y precio.
- Indicar cuáles están disponibles y cuáles agotados.
- No permitir agregar productos agotados a una comanda.
  
Módulo 4. Gestión de mesas
El sistema debe llevar:
- Administración de 6 mesas.
- Cada mesa debe permitir un máximo de 8 personas.
- Identificar si una mesa está libre u ocupada.
- Registrar el nombre del mesero que atiende cada mesa.
- Registrar la cantidad de personas.
- Consultar qué productos ha pedido cada mesa.
- Consultar el total acumulado de cada mesa.
  
Módulo 5. Registro de comandas
El sistema debe llevar:
- Seleccionar una mesa para registrar una comanda.
- Registrar el nombre del mesero cuando se ocupa una mesa.
- Registrar la cantidad de personas.
- Agregar uno o varios productos a la comanda.
- Registrar la cantidad de cada producto solicitado.
- Calcular automáticamente el importe de cada producto.
- Actualizar el total de la cuenta cada vez que se agregue un producto.
- Permitir agregar más productos a una cuenta existente.
- No permitir agregar productos agotados.
- No permitir modificar ni eliminar productos que ya fueron agregados a la cuenta.
  
Módulo 6. Consulta de mesas y comandas
El sistema debe llevar:
- Mostrar las 6 mesas.
- Indicar si cada mesa está libre u ocupada.
- Mostrar el nombre del mesero.
- Mostrar la cantidad de personas.
- Mostrar los productos solicitados y sus cantidades.
- Mostrar el total acumulado de cada cuenta.
  
Módulo 7. Cierre de cuenta y ticket
El sistema debe llevar:
- Seleccionar la mesa que desea pagar.
- Mostrar todos los productos consumidos.
- Mostrar el subtotal.
- Calcular y mostrar el IVA del 16%.
- Sugerir una propina del 10%.
- Permitir elegir una propina desde 0% hasta 30%.
- Calcular el total incluyendo IVA y propina.
- Mostrar el ticket de compra.
- Preguntar si se desea confirmar el cierre de cuenta.
- Si se confirma, liberar la mesa.
- Si no se confirma, conservar la cuenta abierta.
  
Módulo 8. División de cuenta
El sistema debe llevar:
- Permitir dividir la cuenta en partes iguales.
- Utilizar la cantidad de personas registradas en la mesa.
- Mostrar cuánto debe pagar cada persona.
- La división se realiza cuando el cliente lo solicita.
  
Módulo 9. Estadísticas y salida del sistema
El sistema debe llevar:
- Preguntar si realmente se desea salir.
- Si se cancela la salida, regresar al menú principal.
- Si se confirma la salida, mostrar:
  - Número de cuentas cerradas.
  - Total de ventas realizadas.
  - Total de propinas recibidas.
- Mostrar un mensaje de despedida.
