# Corporate Talent Hub - MVC + JDBC (Java 17+)

## Descripción
Sistema completo de gestión de empleados con **patrón MVC**, **persistencia JDBC** (PreparedStatement seguro), **Records inmutables** y **try-with-resources** moderno. Cumple h5.txt: CRUD, legacy/modern comments, reporte con text blocks.

## Estructura
```
src/main/java/com/riwi.talent/
├── model/     # Entidades/DAO
│   ├── EmpleadoRecord.java
│   ├── DatabaseUtil.java
│   ├── EmpleadoDAO.java
│   └── EmpleadoDAOImpl.java
├── controller/ # Lógica
│   └── TalentController.java
├── view/      # UI consola
│   └── TalentView.java
└── Main.java  # Entry point
src/main/resources/
└── database.properties  # Config DB
```

## Requisitos
- **Java 17+**
- **Maven** (`sudo apt install maven`)
- **PostgreSQL** (o H2 fallback para tests)
- **PostgreSQL JDBC driver** (pom.xml)

## Configuración DB (Postgres)
1. Crea DB `talentdb` en Postgres.
2. **Esquema** (auto-creado por app, pero verifica):
   ```sql
   CREATE TABLE empleado (
       id SERIAL PRIMARY KEY,
       nombre VARCHAR(100) NOT NULL,
       salario DOUBLE PRECISION NOT NULL,
       edad INTEGER,
       departamento VARCHAR(50)
   );
   ```
3. Edita `src/main/resources/database.properties`:
   ```
   db.url=jdbc:postgresql://localhost:5432/talentdb
   db.user=tu_usuario
   db.pass=tu_password
   ```
   *(Fallback H2: `db.url=jdbc:h2:mem:talentdb;DB_CLOSE_DELAY=-1`, user=sa, pass=``)*

## Dependencias Maven (pom.xml)
Agrega si falta:
```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.3</version>
</dependency>
```

## Ejecución
```bash
mvn clean compile exec:java -Dexec.mainClass="com.riwi.talent.Main"
```

**Menú:**
- 1: Crear empleado
- 2: Listar
- 3: Actualizar (por ID)
- 4: Eliminar (por ID)
- 5: Reporte (text block)
- 0: Salir

Datos persisten en DB. Prueba con H2 primero.

## Notas Técnicas
- **MVC**: View solo Scanner, Controller media, Model DAO.
- **Seguridad**: Solo PreparedStatement (anti-SQL injection).
- **Moderno**: try-with-resources (no leaks), Records (inmutables).
- **VSCode Warning**: Ignora package mismatch (marca src/main/java como Sources Root).
- **Legacy Comment**: En DatabaseUtil.java.

¡Listo para producción!
