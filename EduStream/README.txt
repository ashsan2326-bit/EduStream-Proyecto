EduStream

Descripción
Sistema de gestión de cursos e inscripciones.

Requisitos
- JDK 25
- Apache Maven
- MySQL Server
- MySQL Workbench
- NetBeans

Instalación de la base de datos
1. Abre MySQL Workbench y conéctate al servidor.
2. Importa database/edustream_db.sql.
3. Verifica que se haya creado la base de datos edustream_db.

Configuración
1. Abre src/main/java/config/Conexion.java.
2. Busca la variable PASS y reemplaza el texto "tu contraseña" por la contraseña de tu usuario local de MySQL.
3. Si tu usuario local de MySQL no es root, cambia también el valor de la variable USER.
4. Guarda los cambios.
5. La aplicación se conecta a localhost:3306/edustream_db.

Ejecución
1. Abre el proyecto en NetBeans seleccionando la carpeta que contiene pom.xml.
	Ve a File > Open Project.
	Busca y selecciona la carpeta EduStream, donde están pom.xml y src.
	Pulsa Open Project.
2. Espera a que Maven descargue las dependencias.
3. Ejecuta el proyecto.
4. Al iniciar, aparecerá la ventana de inicio de sesión.

Cuentas de prueba
Profesores:
profe@edustream.com /contraseña: 123456
profesistemas@edustream.com  /contraseña:123456789
Estudiantes:
juan@correo.com /contraseña 123456
pedro@correo.com /contraseña 123456789

Solución de problemas
- Si falla la conexión, revisa que MySQL esté iniciado y que los datos de conexión sean correctos.
