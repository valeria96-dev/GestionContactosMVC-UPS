package controlador;

import java.awt.event.*;
import java.io.IOException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import vista.ventana;
import modelo.*;

public class logica_ventana implements ActionListener, ItemListener {
    private ventana delegado;
    private String categoria = "";
    private boolean favorito = false;
    private List<persona> listaContactos;

    public logica_ventana(ventana delegado) {
        this.delegado = delegado;

        actualizarTabla();

        this.delegado.btn_add.addActionListener(this);
        this.delegado.btn_exportar.addActionListener(this);
        this.delegado.cmb_categoria.addItemListener(this);
        this.delegado.chb_favorito.addItemListener(this);

        this.delegado.txt_nombres.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_G) {
                    registrarContacto();
                }
            }
        });

        this.delegado.tbl_contactos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger() || SwingUtilities.isRightMouseButton(e)) {
                    int fila = delegado.tbl_contactos.rowAtPoint(e.getPoint());
                    delegado.tbl_contactos.setRowSelectionInterval(fila, fila);

                    JPopupMenu menu = new JPopupMenu();
                    JMenuItem itemInfo = new JMenuItem("Ver detalles rápidos");
                    itemInfo.addActionListener(ev -> {
                        String nombre = delegado.modeloTabla.getValueAt(fila, 0).toString();
                        JOptionPane.showMessageDialog(delegado, "Contacto seleccionado: " + nombre);
                    });
                    menu.add(itemInfo);
                    menu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });
    }

    private void actualizarTabla() {
        SwingWorker<Void, Integer> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                delegado.progressBar.setValue(0);
                personaDAO dao = new personaDAO();
                listaContactos = dao.leerArchivo();

                for (int i = 0; i <= 100; i += 10) {
                    Thread.sleep(20);
                    publish(i);
                }
                return null;
            }

            @Override
            protected void process(List<Integer> chunks) {
                delegado.progressBar.setValue(chunks.get(chunks.size() - 1));
            }

            @Override
            protected void done() {
                delegado.modeloTabla.setRowCount(0);
                for (persona p : listaContactos) {
                    Object[] fila = {p.getNombre(), p.getTelefono(), p.getEmail(), p.getCategoria(), p.isFavorito() ? "★" : ""};
                    delegado.modeloTabla.addRow(fila);
                }
                delegado.lbl_total.setText("Total Contactos: " + listaContactos.size());

                TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(delegado.modeloTabla);
                delegado.tbl_contactos.setRowSorter(sorter);
            }
        };
        worker.execute();
    }

    private void registrarContacto() {
        String n = delegado.txt_nombres.getText();
        String t = delegado.txt_telefono.getText();
        String em = delegado.txt_email.getText();

        if (!n.isEmpty() && !t.isEmpty() && !categoria.equals("Elija una Categoria")) {
            persona nueva = new persona(n, t, em, categoria, favorito);
            new personaDAO(nueva).escribirArchivo();
            JOptionPane.showMessageDialog(delegado, "¡Contacto guardado con éxito!");
            limpiarCampos();
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(delegado, "Por favor, llene los campos obligatorios.");
        }
    }

    private void limpiarCampos() {
        delegado.txt_nombres.setText("");
        delegado.txt_telefono.setText("");
        delegado.txt_email.setText("");
        delegado.cmb_categoria.setSelectedIndex(0);
        delegado.chb_favorito.setSelected(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == delegado.btn_add) {
            registrarContacto();
        } else if (e.getSource() == delegado.btn_exportar) {
            try {
                new personaDAO().exportarCSV(listaContactos, "Contactos_UPS.csv");
                JOptionPane.showMessageDialog(delegado, "Archivo 'Contactos_UPS.csv' creado en su carpeta de Documentos.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(delegado, "Error al exportar: " + ex.getMessage());
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == delegado.cmb_categoria) {
            categoria = delegado.cmb_categoria.getSelectedItem().toString();
        } else if (e.getSource() == delegado.chb_favorito) {
            favorito = delegado.chb_favorito.isSelected();
        }
    }
}
