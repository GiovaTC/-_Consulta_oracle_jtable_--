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

    private void consultarRegistros() {
    }
}