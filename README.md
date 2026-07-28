# 📦 Sistema de Gestión de Inventario

¡Bienvenido al **Sistema de Gestión de Inventario**! 🌿  
Esta es una aplicación web desarrollada con **Java** y **Spring Boot**, diseñada de forma clara, modular e intuitiva para facilitar el control de existencias, seguimiento de almacenes, movimientos de mercancía y auditorías de inventario.

---

## 🌟 ¿De qué trata este proyecto?

El objetivo de este sistema es ofrecer una solución práctica y organizada para la administración de inventarios en pequeñas y medianas empresas o depósitos. 

Permite gestionar todo el ciclo de vida del producto: desde su recepción a través de proveedores y su clasificación en categorías, hasta su ubicación física en el almacén y el registro detallado de cada movimiento (entradas, salidas y ajustes).

---

## ✨ Características Principales

- 👤 **Control de Usuarios y Autenticación**: Inicio de sesión seguro y administración de usuarios del sistema.
- 📦 **Gestión de Productos**: Registro completo de artículos, incluyendo códigos, descripciones, stock actual, alertas de stock mínimo y precios.
- 🏷️ **Categorización Organizada**: Clasificación de productos en categorías para una búsqueda rápida y ordenada.
- 🚛 **Directorio de Proveedores**: Mantenimiento de información de contacto y detalles de los proveedores asociados.
- 📍 **Ubicaciones en Almacén**: Organización estratégica del almacén detallando zonas, pasillos y estantes.
- 🔄 **Movimientos de Inventario**: Trazabilidad completa de las operaciones de Entrada, Salida y Ajuste de stock.
- 📋 **Conteos Físicos y Auditoría**: Módulo especializado para realizar inventarios físicos y conciliar diferencias con el stock del sistema.
- 📊 **Reportes e Informes**: Vista panorámica de estados de inventario, rotación de productos y alertas de reposición.

---

## 🛠️ Tecnologías Utilizadas

- **Lenguaje de Programación**: Java 21
- **Framework Principal**: Spring Boot 3 / 4 (Spring MVC, Spring Data JPA, Spring Validation)
- **Motor de Plantillas**: Thymeleaf (interfaz limpia y dinámica)
- **Base de Datos**: MySQL 8.0+
- **Estilos**: HTML5, CSS3, Bootstrap
- **Gestor de Dependencias**: Apache Maven (incluye `mvnw` wrapper)

---

## 🚀 Guía de Instalación y Ejecución

Sigue estos sencillos pasos para poner en marcha la aplicación en tu entorno local.

### 1. Requisitos Previos

Asegúrate de contar con los siguientes elementos instalados en tu equipo:
- [Java Development Kit (JDK) 21](https://www.oracle.com/java/technologies/downloads/#java21) o superior.
- [MySQL Server 8.0](https://dev.mysql.com/downloads/installer/) o equivalente (como MariaDB).
- Git (para clonar el repositorio).

---

### 2. Configuración de la Base de Datos

1. Abre tu cliente de MySQL (MySQL Workbench, DBeaver, o la consola) y crea la base de datos:
   ```sql
   CREATE DATABASE IF NOT EXISTS inventario;
   ```

2. Verifica o ajusta tus credenciales en el archivo `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/inventario?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña
   ```

---

### 3. Ejecutar la Aplicación

Puedes ejecutar el proyecto directamente desde la terminal utilizando el wrapper de Maven sin necesidad de instalar Maven globalmente:

#### En Windows (PowerShell / CMD):
```powershell
.\mvnw.cmd spring-boot:run
```

#### En Linux / macOS:
```bash
./mvnw spring-boot:run
```

---

### 4. Acceder al Sistema

Una vez que la aplicación haya arrancado correctamente (verás el mensaje de Spring Boot en la consola), abre tu navegador e ingresa a:

👉 **`http://localhost:8080`**

---

## 📂 Estructura del Proyecto

El código está estructurado siguiendo las mejores prácticas del patrón **MVC (Modelo - Vista - Controlador)**:

```text
gestion_inventario/
├── src/
│   ├── main/
│   │   ├── java/com/upn/inv/
│   │   │   ├── config/          # Configuraciones globales y de seguridad
│   │   │   ├── controller/      # Controladores Spring MVC (rutas y endpoints)
│   │   │   ├── dto/             # Objetos de Transferencia de Datos
│   │   │   ├── model/           # Entidades JPA (Producto, Categoria, Movimiento, etc.)
│   │   │   ├── repository/     # Interfaces Repositorio (Spring Data JPA)
│   │   │   └── service/        # Lógica de negocio de la aplicación
│   │   └── resources/
│   │       ├── templates/       # Vistas HTML con Thymeleaf
│   │       └── application.properties  # Configuración del entorno
└── pom.xml                      # Archivo de configuración y dependencias de Maven
```

---

## 🤝 Contribuciones y Notas

¡Toda sugerencia o mejora es bienvenida! Si deseas aportar al proyecto:
1. Haz un Fork del repositorio.
2. Crea una rama para tu nueva funcionalidad (`git checkout -b feature/nueva-funcion`).
3. Envía tus cambios mediante un Pull Request.

---

## 📄 Licencia

Este proyecto se distribuye bajo la licencia **MIT**, lo que permite su libre uso, modificación y distribución para fines educativos o personales.
