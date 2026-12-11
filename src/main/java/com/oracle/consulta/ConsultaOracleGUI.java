package com.oracle.consulta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsultaOracleGUI extends JFrame
{
    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnConsultar;
    private JLabel lblEstado;

    public ConsultaOracleGUI()
    {
        setTitle("Consulta de registros - Oracle 19c");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarComponentes();   
    }

    private void inicializarComponentes() 
    {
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

    private void consultarRegistros()
    {
        btnConsultar.setEnabled(false);
        lblEstado.setText("CONSULTANDO oracle! ..");

        modelo.setRowCount(0);

        SwingWorker<Integer, Object[]> worker = new SwingWorker<>()
        {
            @Override
            protected  Integer doInBackground() throws Exception
            {
                String sql = """
                        SELECT ID, NOMBRE, CORREO FROM PERSONAS ORDER BY ID FETCH FIRST 10 ROWS ONLY
                        """;

                int contador = 0;

                try (
                        Connection conexion = ConexionOracle.conectar();

                        PreparedStatement ps = conexion.prepareStatement(sql);

                        ResultSet rs = ps.executeQuery()

                ) {
                    while (rs.next())
                    {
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
            protected void process(java.util.List<Object[]> filas)
            {
                for (Object[] fila : filas)
                {
                    modelo.addRow(fila);
                }
            }

            @Override
            protected void done()
            {
                try {
                    int total = get();
                    lblEstado.setText("registros ENCONTRADOS: " + total);

                    if (total == 0)
                    {
                        JOptionPane.showMessageDialog(ConsultaOracleGUI.this, "NO existen registros en la tabla!");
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

    public static void main(String[] args) // principal .
    {
        SwingUtilities.invokeLater(() -> {
            ConsultaOracleGUI ventana = new ConsultaOracleGUI();

            ventana.setVisible(true);
        });
    }
}