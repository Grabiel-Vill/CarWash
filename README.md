# CarWash - Mavenized Java Desktop (Swing) + MySQL

Versión profesional: aplicación de escritorio Java (Swing) conectada a MySQL con migraciones gestionadas por Flyway.

Características importantes añadidas en esta rama:
- Migraciones DB con Flyway (migrations en src/main/resources/db/migration)
- Pool de conexiones HikariCP
- Módulos DAO y servicio con transacciones para operaciones críticas
- UI Swing modernizada con FlatLaf
- Configuración externa: ./config.properties (priorizado). También se puede usar src/main/resources/config.properties
- Contraseñas de usuarios almacenadas con bcrypt
- Empaquetado como JAR sombreado (shaded) para despliegue sencillo

Requisitos
- JDK 17+
- Maven 3.6+
- MySQL (servidor) accesible

Cómo ejecutar (rápido)
1. Clonar y cambiar a la rama:
   git clone https://github.com/Grabiel-Vill/CarWash.git
   cd CarWash
   git checkout feature/mavenize-mysql-db

2. Crear/actualizar base de datos:
   - Con Flyway integrado, la aplicación intentará ejecutar las migraciones al arrancar.
   - Opcionalmente puedes ejecutar las SQLs manualmente:
     mysql -u root -p < src/main/resources/db/migration/V1__init.sql
     mysql -u root -p < src/main/resources/db/migration/V2__seed.sql

3. Configurar conexión (archivo externo recomendado):
   cp src/main/resources/config.example.properties ./config.properties
   Edita ./config.properties con tus valores.

4. Compilar y empaquetar:
   mvn clean package

5. Ejecutar:
   java -jar target/carwash-1.0.0.jar

Credenciales seed (solo pruebas)
- usuario: admin
- contraseña: admin123

Notas de seguridad y producción
- No comites ./config.properties con credenciales reales.
- Considera ejecutar Flyway fuera del JAR en producción o con credenciales de migración limitadas.
- Usa TLS/SSL en conexiones a bases de datos remotas y restringe accesos por IP.

Siguientes mejoras planificadas
- Panel Administrador con CRUD completo
- Reportes y export CSV/PDF
- Tests unitarios y de integración
- Instalador / empaquetado nativo (jpackage) si lo deseas
