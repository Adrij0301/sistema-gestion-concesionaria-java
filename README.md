# Sistema de Gestion para una Concesionaria de Automóviles

Aplicación desarrollada en **Java Swing** para gestionar operaciones dentro de una concesionaria.
El sistema permite gestionar autos, inventario, clientes, direcciones, tarjetas, ventas y registros de actividad, mediante una base de datos MySQL.

---

## Vista previa

### Inicio de sesión y menú principal

Una vez ejecutada la aplicación, el sistema cuenta con un formulario de inicio de sesión para administradores. Una vez logeado, el usuario accede al menú principal, donde recibe un mensaje de bienvenida y puede entrar a los diferentes submenús del sistema.

<table>
<tr>

<td align="center" width="50%">
<img src= "src/img/git/AppLogin.png" alt= "Inicio de sesión" width= "100%">
<br>
<strong> Inicio de sesión </strong>
</td>

<td align= "center" widt= "50%">
<img src= "src/img/git/AppMenu.png" alt= "Menú principal" width= "100%">
<br>
<strong> Menú principal </strong>
</td>

</tr>
</table>


### Submenús disponibles

Cada apartado del Menú cuenta con submenús para el acceso de diferentes áreas, por ejemplo, **Ventas, clientes, tarjetas, direcciones, automóviles, reportes y cuenta**.

<table>
  <tr>
    <td align="center" width="50%">
      <img src="src/img/git/AppMenuVentas.png" alt="Submenú de ventas" width="100%">
      <br>
      <strong>Ventas</strong>
    </td>
    <td align="center" width="50%">
      <img src="src/img/git/AppMenuClientes.png" alt="Submenú de clientes" width="100%">
      <br>
      <strong>Clientes</strong>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="src/img/git/AppMenuTarjetas.png" alt="Submenú de tarjetas" width="100%">
      <br>
      <strong>Tarjetas</strong>
    </td>
    <td align="center" width="50%">
      <img src="src/img/git/AppMenuDireccion.png" alt="Submenú de direcciones" width="100%">
      <br>
      <strong>Direcciones</strong>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="src/img/git/AppMenuAutos.png" alt="Submenú de automóviles" width="100%">
      <br>
      <strong>Automóviles</strong>
    </td>
    <td align="center" width="50%">
      <img src="src/img/git/AppMenuReportes.png" alt="Submenú de reportes" width="100%">
      <br>
      <strong>Reportes</strong>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="src/img/git/AppMenuCuenta.png" alt="Submenú de cuenta" width="100%">
      <br>
      <strong>Cuenta</strong>
    </td>
    <td align="center" width="50%">
      <br><br>
      <strong>Acceso organizado por módulos</strong>
      <br><br>
      Cada sección muestra únicamente las operaciones disponibles para el administrador.
    </td>
  </tr>
</table>

### Ejemplos de operaciones CRUD

A continuación se muestran algunos ejemplos de formularios utilizados para crear registros dentro de los distintos submemús del sistema.

<table>
  <tr>
    <td align="center" width="50%">
      <img src="src/img/git/CrearCliente.png" alt="Crear cliente" width="100%">
      <br>
      <strong>Crear cliente</strong>
    </td>
    <td align="center" width="50%">
      <img src="src/img/git/CrearDireccion.png" alt="Crear dirección" width="100%">
      <br>
      <strong>Crear dirección</strong>
    </td>
  </tr>
  <tr>
    <td align="center" width="50%">
      <img src="src/img/git/CrearTarjeta.png" alt="Crear tarjeta" width="100%">
      <br>
      <strong>Crear tarjeta</strong>
    </td>
    <td align="center" width="50%">
      <img src="src/img/git/CrearAuto.png" alt="Crear automóvil" width="100%">
      <br>
      <strong>Crear automóvil</strong>
    </td>
  </tr>
</table>

El formulario de venta reúne la información del automóvil, el cliente, su dirección, su tarjeta y la cantidad deseada, antes de confirmar la operación, el sistema valida que exista inventario suficiente.

<p align="center">
  <img src="src/img/git/CrearVenta.png" alt="Crear venta" width="85%">
  <br>
  <strong>Registro de una nueva venta</strong>
</p>

---

## Funcionalidades

### Inicio de sesión

- Autenticación mediante correo y contraseña.
- Validación del formato del correo electrónico.

### Gestión de autos

- Registro de nuevos autos.
- Consulta del catálogo disponible.
- Actualización de marca, modelo, precio y stock.
- Eliminación de autos.
- Validación de que los precios sean mayores que cero.
- Validación para no permitir que haya stock negativo.

### Gestión de clientes

- Registro de clientes.
- Consulta de clientes existentes.
- Actualización de nombre y apellido.
- Eliminación de clientes.

### Gestión de direcciones

- Registro de varias direcciones por cliente.
- Consulta y actualización de direcciones.
- Eliminación de direcciones.

### Gestión de tarjetas

- Registro de tarjetas asociadas a clientes.
- Consulta, actualización y eliminación.
- Validación de números de tarjeta de 16 dígitos.
- Prevención de tarjetas duplicadas para el mismo cliente.
- Ocultar número de la tarjeta para visualizar solamente los últimos cuatro dígitos.

### Ventas e inventario

- Selección de automóvil, cliente, dirección y tarjeta.
- Comprobación del inventario directamente con la base de datos.
- Cálculo automático del subtotal.
- Descuento automático del stock.
- Registro automático de la actividad realizada.

### Reportes y registro de actividad

- Consulta de ventas registradas.
- Visualización del administrador que realizó cada acción.
- Consulta del automóvil y cliente relacionados.
- Visualización del ID de venta y fecha.

### Cuenta del administrador

- Actualización de datos del administrador.
- Cierre de sesión.
- Regreso al formulario de inicio de sesión.

---

## Tecnologías utilizadas

- **Java 17**
- **Apache NetBeans**
- **MySQL**
- **MySQL Workbench**
- **MySQL Connector/J 8.0.32**
- **JFreeChart 1.0.19**
- **JCommon 1.0.23**

---


---

## Instalación y ejecución

La configuración completa de MySQL, NetBeans y las bibliotecas se encuentra en:

[Consultar la guía de instalación](INSTALACION.md)

---

## Credenciales de Inicio de Sesión

```text
Correo: admin@prueba.com
Contraseña: administrador
```
