ConsultaOracleJTable:

<img width="1254" height="1254" alt="image" src="https://github.com/user-attachments/assets/795b899a-db60-41b2-baf9-69e7ab0d44c8" />

<img width="2557" height="1079" alt="image" src="https://github.com/user-attachments/assets/f5d249ab-5512-46b4-a48f-a63dbcd5e405" />
  
```

Aplicación de escritorio desarrollada en Java 21, Swing,
JDBC y Oracle Database 19c. Permite consultar hasta 10 registros
de la tabla PERSONAS y mostrarlos en un componente JTable .

1. Características
- Interfaz gráfica Java Swing.
- Conexión a Oracle 19c mediante JDBC.
- Consulta de hasta 10 registros.
- Visualización en JTable.
- Tabla de solo lectura.
- Consulta en segundo plano con SwingWorker para evitar congelar la
  interfaz.
- Mensaje con la cantidad de registros encontrados.
  
2. Requisitos
- JDK 21.
- IntelliJ IDEA.
- Maven 3.8 o superior (o el Maven integrado de IntelliJ).
- Oracle Database 19c.
- Oracle JDBC ojdbc11 .
  
3. Estructura del proyecto
ConsultaOracleJTable/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── com/
                └── oracle/
                    └── consulta/
                        ├── ConexionOracle.java
                        └── ConsultaOracleGUI.java
4. Configuración de Maven: pom.xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>com.oracle</groupId>
    <artifactId>ConsultaOracleJTable</artifactId>
    <version>1.0.0</version>

    <properties>
        <maven.compiler.source>21</maven.compiler.source>
        <maven.compiler.target>21</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.oracle.database.jdbc</groupId>
            <artifactId>ojdbc11</artifactId>
            <version>23.6.0.24.10</version>
        </dependency>
    </dependencies>

</project>
Después de guardar el archivo, IntelliJ IDEA debe detectar Maven y
descargar la dependencia ojdbc11 .

5. Base de datos Oracle 19c
Conéctate a tu esquema de Oracle desde SQL Developer y ejecuta el
siguiente script. Si la tabla ya existe, no ejecutes nuevamente el
CREATE TABLE.
CREATE TABLE PERSONAS (
    ID NUMBER PRIMARY KEY,
    NOMBRE VARCHAR2(100),
    CORREO VARCHAR2(150)
);

INSERT INTO PERSONAS VALUES (1, 'Juan Perez', 'juan@gmail.com');
INSERT INTO PERSONAS VALUES (2, 'Maria Lopez', 'maria@gmail.com');
INSERT INTO PERSONAS VALUES (3, 'Carlos Ruiz', 'carlos@gmail.com');
INSERT INTO PERSONAS VALUES (4, 'Ana Torres', 'ana@gmail.com');
INSERT INTO PERSONAS VALUES (5, 'Pedro Gomez', 'pedro@gmail.com');
INSERT INTO PERSONAS VALUES (6, 'Laura Castro', 'laura@gmail.com');
INSERT INTO PERSONAS VALUES (7, 'Andres Rojas', 'andres@gmail.com');
INSERT INTO PERSONAS VALUES (8, 'Diana Moreno', 'diana@gmail.com');
INSERT INTO PERSONAS VALUES (9, 'Santiago Diaz', 'santiago@gmail.com');
INSERT INTO PERSONAS VALUES (10, 'Camila Vargas', 'camila@gmail.com');

COMMIT;

-- Verificar los datos
SELECT ID, NOMBRE, CORREO
FROM PERSONAS
ORDER BY ID;

Ejecuta el script en el mismo esquema que utilizará la aplicación. El
usuario configurado en Java debe tener permiso SELECT sobre
PERSONAS.

6. Código fuente completo
6.1 ConexionOracle.java
Ruta: src/main/java/com/oracle/consulta/ConexionOracle.java

Esta clase centraliza los parámetros de conexión. Cambia el usuario y la
contraseña por los de tu instalación. El ejemplo utiliza el servicio
orcl en localhost:1521.
package com.oracle.consulta;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionOracle {

    private static final String URL =
            "jdbc:oracle:thin:@localhost:1521/orcl";

    private static final String USER = "SYSTEM";

    // Reemplazar por la contraseña de Oracle.
    private static final String PASSWORD = "TU_PASSWORD";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}

Importante: SYSTEM se usa aquí solamente como ejemplo. Para una
aplicación real, es preferible crear un usuario de base de datos
dedicado y concederle únicamente los permisos necesarios. No publiques
contraseñas en repositorios Git .

6.2 ConsultaOracleGUI.java
Ruta: src/main/java/com/oracle/consulta/ConsultaOracleGUI.java
package com.oracle.consulta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsultaOracleGUI extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnConsultar;
    private JLabel lblEstado;

    public ConsultaOracleGUI() {
        setTitle("Consulta de registros - Oracle 19c");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarComponentes();
    }

    private void inicializarComponentes() {

        JPanel panelPrincipal =
                new JPanel(new BorderLayout(10, 10));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Título
        JLabel titulo = new JLabel(
                "CONSULTA DE REGISTROS ORACLE",
                SwingConstants.CENTER
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Modelo de la tabla
        modelo = new DefaultTableModel(
                new String[]{"ID", "NOMBRE", "CORREO"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(28);

        tabla.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane scroll = new JScrollPane(tabla);

        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior =
                new JPanel(new FlowLayout());

        btnConsultar = new JButton("Consultar registros");

        btnConsultar.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        btnConsultar.setPreferredSize(
                new Dimension(200, 40)
        );

        btnConsultar.addActionListener(
                e -> consultarRegistros()
        );

        lblEstado = new JLabel("Esperando consulta...");

        panelInferior.add(btnConsultar);
        panelInferior.add(lblEstado);

        panelPrincipal.add(
                panelInferior,
                BorderLayout.SOUTH
        );

        add(panelPrincipal);
    }

    private void consultarRegistros() {

        btnConsultar.setEnabled(false);
        lblEstado.setText("Consultando Oracle...");

        modelo.setRowCount(0);

        SwingWorker<Integer, Object[]> worker =
                new SwingWorker<>() {

            @Override
            protected Integer doInBackground() throws Exception {

                String sql = """
                        SELECT ID, NOMBRE, CORREO
                        FROM PERSONAS
                        ORDER BY ID
                        FETCH FIRST 10 ROWS ONLY
                        """;

                int contador = 0;

                try (
                        Connection conexion =
                                ConexionOracle.conectar();

                        PreparedStatement ps =
                                conexion.prepareStatement(sql);

                        ResultSet rs = ps.executeQuery()
                ) {

                    while (rs.next()) {

                        Object[] fila = {
                                rs.getInt("ID"),
                                rs.getString("NOMBRE"),
                                rs.getString("CORREO")
                        };

                        publish(fila);
                        contador++;
                    }
                }

                return contador;
            }

            @Override
            protected void process(
                    java.util.List<Object[]> filas) {

                for (Object[] fila : filas) {
                    modelo.addRow(fila);
                }
            }

            @Override
            protected void done() {

                try {

                    int total = get();

                    lblEstado.setText(
                            "Registros encontrados: " + total
                    );

                    if (total == 0) {
                        JOptionPane.showMessageDialog(
                                ConsultaOracleGUI.this,
                                "No existen registros en la tabla."
                        );
                    }

                } catch (Exception ex) {

                    Throwable causa = ex.getCause();

                    String mensaje = causa != null
                            ? causa.getMessage()
                            : ex.getMessage();

                    lblEstado.setText("Error en la consulta");

                    JOptionPane.showMessageDialog(
                            ConsultaOracleGUI.this,
                            "Error al consultar Oracle:\n" + mensaje,
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                } finally {
                    btnConsultar.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ConsultaOracleGUI ventana =
                    new ConsultaOracleGUI();

            ventana.setVisible(true);
        });
    }
}

7. Configuración de conexión
Antes de ejecutar, revisa estos parámetros en ConexionOracle.java:

Parámetro    Valor de ejemplo
Host         localhost
Puerto       1521
Servicio     orcl
Usuario      SYSTEM
Contraseña   TU_PASSWORD

La URL JDBC utilizada es:
jdbc:oracle:thin:@localhost:1521/orcl
Si tu base de datos utiliza otro servicio, reemplaza orcl por el
nombre correcto. Por ejemplo, para un servicio XEPDB1:
jdbc:oracle:thin:@localhost:1521/XEPDB1

8. Ejecución desde IntelliJ IDEA
  1. Abre IntelliJ IDEA.
  2. Selecciona File → Open y abre la carpeta ConsultaOracleJTable.
  3. Configura el JDK del proyecto en 21.
  4. Espera a que Maven descargue las dependencias.
  5. Ejecuta el script SQL en Oracle SQL Developer.
  6. Configura usuario, contraseña y URL en ConexionOracle.java.
  7. Abre ConsultaOracleGUI.java.
  8. Haz clic derecho sobre el archivo y selecciona Run
   'ConsultaOracleGUI.main()'.
  9. En la ventana, pulsa Consultar registros.

9. Funcionamiento
  1. El usuario pulsa el botón Consultar registros.
  2. La aplicación deshabilita temporalmente el botón y muestra el estado
   de consulta.
  3. SwingWorker ejecuta la consulta en un hilo de trabajo, sin
   bloquear la interfaz.
  4. JDBC se conecta a Oracle y ejecuta el SELECT.
  5. Los resultados se publican y se agregan al JTable.
  6. Al finalizar, se muestra el total de registros encontrados y se
   habilita nuevamente el botón.

La consulta SQL utilizada es:
SELECT ID, NOMBRE, CORREO
FROM PERSONAS
ORDER BY ID
FETCH FIRST 10 ROWS ONLY;

10. Solución de problemas frecuentes
ORA-01017: invalid username/password
Verifica el usuario y la contraseña configurados en
ConexionOracle.java.
ORA-12514 o error de conexión
Verifica que Oracle esté iniciado, que el puerto sea correcto y que el
servicio indicado en la URL JDBC exista.
ORA-00942: table or view does not exist
Comprueba que PERSONAS exista en el esquema del usuario configurado.
Si está en otro esquema, utiliza ESQUEMA.PERSONAS en el SQL y concede
el permiso SELECT correspondiente.
No aparecen registros
Ejecuta en SQL Developer:
SELECT COUNT(*) FROM PERSONAS;
SELECT * FROM PERSONAS ORDER BY ID;
Verifica que los datos estén confirmados con COMMIT y que estés
conectado al mismo esquema.
Maven no descarga ojdbc11
En IntelliJ IDEA, abre la ventana Maven y selecciona Reload All Maven
Projects. Verifica también que el equipo tenga acceso al repositorio
Maven Central.

11. Resultado esperado
Al iniciar la aplicación se muestra una ventana con el título CONSULTA
DE REGISTROS ORACLE, una tabla con las columnas ID, NOMBRE y
CORREO, un botón Consultar registros y una etiqueta de estado.

Al pulsar el botón, se cargan como máximo 10 filas desde Oracle 19c.

12. Tecnologías utilizadas
Tecnología      Uso
Java 21         Lenguaje de programación
IntelliJ IDEA   Entorno de desarrollo
Swing           Interfaz gráfica
JTable          Visualización de registros
JDBC            Conexión a base de datos
ojdbc11         Driver JDBC de Oracle
Oracle 19c      Base de datos
Maven           Gestión de dependencias
Proyecto: ConsultaOracleJTable
Versión: 1.0.0
Tipo: Aplicación de escritorio
Arquitectura: Java Swing + JDBC + Oracle 19c
:. . / .
