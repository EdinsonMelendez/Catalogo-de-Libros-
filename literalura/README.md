📚 Literalura
Un sistema en Java para gestionar una base de datos de libros y autores, permitiendo buscar, registrar y consultar información desde la API Gutendex.

*******************************************************************************************************************************************************
🚀 Características
📖 Búsqueda de libros por título.

✍️ Registro de autores asociados a los libros encontrados.

📊 Listado de libros y autores registrados en la base de datos.

🌍 Consulta de autores vivos en un año específico.

🏷️ Filtrado de libros por idioma.

🔄 Integración con API Gutendex para obtener información actualizada.

*********************************************************************************************************************************************************

🛠️ Tecnologías utilizadas
Java 17

Spring Boot

JPA / Hibernate

PostgreSQL

Maven

Gutendex API

*********************************************************************************************************************************************************

📦 Instalación y configuración

1️⃣ Clonar el repositorio
git clone https://github.com/EdinsonMelendez/Catalogo-de-Libros-.git

cd literalura

2️⃣ Configurar la base de datos
En el archivo application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/literalura

spring.datasource.username=literalura_user

spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update


3️⃣ Compilar y ejecutar

mvn clean install
mvn spring-boot:run

*********************************************************************************************************************************************************

📋 Menú principal
Buscar libro por título.

Listar libros registrados.

Listar autores registrados.

Listar autores vivos en un determinado año.

Listar libros por idioma.

Salir.

*********************************************************************************************************************************************************


