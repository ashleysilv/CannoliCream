
package com.cannolicream.cannolicream.vista;

import com.cannolicream.cannolicream.controlador.ProductoDAO;
import com.cannolicream.cannolicream.modelo.Producto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GestionProductos extends JFrame {

    private final JTextField txtNombre;
    private final JTextField txtPrecio;
    private final JTextField txtDescripcion;
    private final JTable tablaProductos;
    private final DefaultTableModel modelo;
    private final ProductoDAO productoDAO;

    public GestionProductos() {
        productoDAO = new ProductoDAO();

        setTitle("Cannoli Cream - Gestión de Productos");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel(
            "GESTIÓN DE PRODUCTOS - CANNOLI CREAM",
            SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
panel.add(titulo);
panel.add(Box.createVerticalStrut(20));

       // Formulario de productos
JPanel formulario = new JPanel(new GridLayout(3, 2, 10, 8));
formulario.setMaximumSize(new Dimension(550, 120));

formulario.add(new JLabel("Nombre:"));
txtNombre = new JTextField();
formulario.add(txtNombre);

formulario.add(new JLabel("Precio:"));
txtPrecio = new JTextField();
formulario.add(txtPrecio);

formulario.add(new JLabel("Descripción:"));
txtDescripcion = new JTextField();
formulario.add(txtDescripcion);

// Panel independiente para los botones
JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

JButton btnRegistrar = new JButton("Registrar");
JButton btnActualizar = new JButton("Actualizar");
JButton btnEliminar = new JButton("Eliminar");
JButton btnConsultar = new JButton("Consultar");

panelBotones.add(btnRegistrar);
panelBotones.add(btnActualizar);
panelBotones.add(btnEliminar);
panelBotones.add(btnConsultar);

       formulario.setMaximumSize(new Dimension(820, 180));
formulario.setPreferredSize(new Dimension(820, 180));
panel.add(formulario);
panel.add(Box.createVerticalStrut(10));
panel.add(panelBotones);
panel.add(Box.createVerticalStrut(15));
panel.add(Box.createVerticalStrut(20));

modelo = new DefaultTableModel(
    new String[]{"ID", "Nombre", "Precio", "Descripción"}, 0
);

tablaProductos = new JTable(modelo);

JPanel panelTabla = new JPanel(new BorderLayout());
panelTabla.add(new JScrollPane(tablaProductos), BorderLayout.CENTER);

panelTabla.setPreferredSize(new Dimension(820, 300));
panelTabla.setMinimumSize(new Dimension(820, 250));
panelTabla.setMaximumSize(new Dimension(820, 350));

panel.add(panelTabla);
        add(panel);

        btnRegistrar.addActionListener(e -> registrar());
        btnConsultar.addActionListener(e -> consultar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());

        tablaProductos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccion();
            }
        });

        consultar();
    }

    private void registrar() {
        try {
            Producto producto = new Producto(
                0,
                txtNombre.getText(),
                Double.parseDouble(txtPrecio.getText()),
                txtDescripcion.getText()
            );

            if (productoDAO.registrar(producto)) {
                JOptionPane.showMessageDialog(this, "Producto registrado.");
                limpiar();
                consultar();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio inválido.");
        }
    }

    private void consultar() {
        modelo.setRowCount(0);

        for (Producto p : productoDAO.consultar()) {
            modelo.addRow(new Object[]{
                p.getId(), p.getNombre(),
                p.getPrecio(), p.getDescripcion()
            });
        }
    }

    private void actualizar() {
        int fila = tablaProductos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto.");
            return;
        }

        try {
            int id = (int) modelo.getValueAt(fila, 0);

            Producto producto = new Producto(
                id,
                txtNombre.getText(),
                Double.parseDouble(txtPrecio.getText()),
                txtDescripcion.getText()
            );

            if (productoDAO.actualizar(producto)) {
                JOptionPane.showMessageDialog(this, "Producto actualizado.");
                limpiar();
                consultar();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio inválido.");
        }
    }

    private void eliminar() {
        int fila = tablaProductos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto.");
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);

        if (JOptionPane.showConfirmDialog(
            this, "¿Eliminar este producto?",
            "Confirmar", JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION) {

            if (productoDAO.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Producto eliminado.");
                limpiar();
                consultar();
            }
        }
    }

    private void cargarSeleccion() {
        int fila = tablaProductos.getSelectedRow();

        if (fila >= 0) {
            txtNombre.setText(modelo.getValueAt(fila, 1).toString());
            txtPrecio.setText(modelo.getValueAt(fila, 2).toString());
            txtDescripcion.setText(modelo.getValueAt(fila, 3).toString());
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtPrecio.setText("");
        txtDescripcion.setText("");
        tablaProductos.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new GestionProductos().setVisible(true)
        );
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

}