# Proyecto: Sistema de Gestión Académica (MVC + DAO)

Este proyecto implementa un sistema de gestión académica utilizando el patrón de diseño **MVC (Modelo-Vista-Controlador)** y el patrón **DAO (Data Access Object)** para la persistencia de datos en una base de datos MySQL.

## Estructura del Proyecto

- `src/`: Código fuente del proyecto (Modelos, DAOs, Conexión).
- `sql/`: Archivo `script_instituto.sql` con la estructura necesaria para crear la base de datos.
- `config.properties`: Archivo de configuración para las credenciales de conexión (excluido del control de versiones).

## Instrucciones de Instalación y Configuración

### 1. Configuración de la Base de Datos

1. Ejecute el motor de base de datos MySQL.
2. Localice el archivo `sql/script_instituto.sql` en la raíz del proyecto.
3. Ejecute el contenido de este script en su gestor de bases de datos (por ejemplo, MySQL Workbench) para crear las tablas requeridas.

### 2. Configuración de Acceso (Credenciales)

> **Seguridad:** Las credenciales de acceso no se incluyen en el repositorio. Debe crear el archivo localmente.

Cree un archivo llamado `config.properties` en la raíz de su proyecto con el siguiente formato:

```properties
db.url=jdbc:mysql://localhost:3306/nombre_de_tu_db
db.user=tu_usuario
db.password=tu_password