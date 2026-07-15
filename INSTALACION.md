# Guía de instalación y funcionamiento

Guía de cómo descargar, configurar y ejecutar sistema.

---

## Requisitos

Tener instalado

- **Java JDK 17**
- **Apache NetBeans**
- **MySQL Server**
- **MySQL Workbench**

El repositorio ya contiene las bibliotecas utilizadas por el proyecto:

```text
lib/jcommon-1.0.23.jar
lib/jfreechart-1.0.19.jar
src/database/mysql-connector-j-8.0.32.jar
```

---

## Descargar el proyecto

Antes de descargar el proyecto recomiendo crear una carpeta llamada **Concesionaria**, despues puedes descargar el repositorio como ZIP desde GitHub o clonarlo directamente en la carpeta con Git:

```bash
git clone URL_
```

La carpeta que debes importar despues desde NetBeans es:

```text
Concesionaria
```

Dentro de la carpeta, debe contener:

```text
.
..
...
build.xml
nbproject/
src/
lib/
...
..
.
```

---

## Importar la base de datos

El archivo SQL está ubicado en:

```text
src/database/DataBase_Concesionaria.sql
```

Para importarlo:

-  Abre **MySQL Workbench**.
-  Entra a tu conexión local.
-  Selecciona `File`.
-  Selecciona `Open SQL Script`.
-  Abre:

```text
src/database/DataBase_Concesionaria.sql
```

-  Ejecuta todo el script, actualiza y comprueba que exista:

```text
Concesionaria
```

Con esto se crearan las tablas necesarias para utilizar el sistema, también agrega datos de demostración, inventario, ventas y un administrador inicial.

---

## Configurar la conexión con MySQL

El archivo de conexión se encuentra en:

```text
src/database/conexion.java
```

Dentro de esta clase deberas de colocar tus credenciales correctamente

---

## Abrir el proyecto en NetBeans

-  Abre **Apache NetBeans**.
-  Selecciona `File`.
-  Selecciona `Open Project`.
-  Busca la carpeta:

```text
Concesionaria
```

-  Selecciona la carpeta que contiene `build.xml`.
-  Presiona `Open Project`.


---

## Configurar las bibliotecas

### Bibliotecas para gráficas

```text
lib/jcommon-1.0.23.jar
lib/jfreechart-1.0.19.jar
```

### Biblioteca para MySQL

```text
src/database/mysql-connector-j-8.0.32.jar
```

En caso de que Netbeans no reconozca las librerias o esten rotas, ingresalas manualmente:

-  Haz clic derecho sobre el proyecto.
-  Selecciona `Properties`.
-  Entra a `Libraries`.
-  Selecciona `Add JAR/Folder`.
-  Agrega:

```text
lib/jcommon-1.0.23.jar
lib/jfreechart-1.0.19.jar
src/database/mysql-connector-j-8.0.32.jar
```

---

## Clase principal

La clase principal es:

```text
gui.FRM_Login
```

Es la MainClass de todo el sistema, desde ahi se ejecuta el sistema

---

## Iniciar sesión

Usa las credenciales incluidas en la base de datos:

```text
Correo: admin@prueba.com
Contraseña: administrador
```
