# CarWash - Mavenized Java Desktop (Swing) + MySQL

Primera versión mínima: aplicación de escritorio Java (Swing) conectada a MySQL.

Requisitos
- JDK 17+
- Maven 3.6+
- MySQL (servidor) accesible

Pasos rápidos
1. Clonar el repositorio y cambiar a la rama feature/mavenize-mysql-db
2. Copiar src/main/resources/config.example.properties -> src/main/resources/config.properties y editar las credenciales / URL de MySQL.
3. Crear la base de datos y tablas con los scripts en db/schema.sql y db/seed.sql:
   mysql -u root -p < db/schema.sql
   mysql -u root -p < db/seed.sql

   (si prefieres crear el usuario y la BD manualmente, edita config.properties en consecuencia)

4. Compilar y empaquetar:
   mvn clean package

5. Ejecutar JAR:
   java -jar target/carwash-1.0.0.jar

Archivos importantes
- pom.xml: dependencias (MySQL, HikariCP, FlatLaf, jBCrypt)
- src/main/java/com/carwash: clases principales (Database, AppMain, DAO, UI)
- db/schema.sql: esquema inicial de la base de datos (crear BD y tablas)
- db/seed.sql: datos de ejemplo (usuario admin)

Seguridad
- No dejes config.properties con credenciales en el repo público. Usa config.example.properties como plantilla.
- Las contraseñas de usuarios se almacenan hasheadas con bcrypt.

Siguientes pasos que implementaré tras esta base
- Implementar panel del cajero, administrador y reportes.
- Migrar vistas del ZIP original dentro de src/main/java si quieres que preserve interfaces existentes.
- Añadir tests unitarios y empaquetado / instalador.
