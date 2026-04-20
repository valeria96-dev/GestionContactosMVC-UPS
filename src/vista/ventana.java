package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import controlador.logica_ventana;

public class ventana extends JFrame {

	private static final long serialVersionUID = 1L;
	public JPanel contentPane;
	public JTextField txt_nombres, txt_telefono, txt_email;
	public JCheckBox chb_favorito;
	public JComboBox<String> cmb_categoria;
	public JButton btn_add, btn_modificar, btn_eliminar, btn_exportar;
	public JTable tbl_contactos;
	public DefaultTableModel modeloTabla;
	public JProgressBar progressBar;
	public JLabel lbl_total;
	public JTabbedPane pestañas;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ventana frame = new ventana();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ventana() {
		setTitle("GESTIÓN DE CONTACTOS AVANZADA - UPS");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1000, 700);
		setResizable(false);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		pestañas = new JTabbedPane(JTabbedPane.TOP);
		contentPane.add(pestañas, BorderLayout.CENTER);

		JPanel pnl_registro = new JPanel();
		pnl_registro.setLayout(null);
		pestañas.addTab("Registro de Contacto", null, pnl_registro, "Formulario para nuevos contactos");

		JLabel lbl1 = new JLabel("NOMBRES:");
		lbl1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lbl1.setBounds(30, 30, 100, 25);
		pnl_registro.add(lbl1);

		txt_nombres = new JTextField();
		txt_nombres.setBounds(140, 30, 350, 25);
		pnl_registro.add(txt_nombres);

		JLabel lbl2 = new JLabel("TELÉFONO:");
		lbl2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lbl2.setBounds(30, 80, 100, 25);
		pnl_registro.add(lbl2);

		txt_telefono = new JTextField();
		txt_telefono.setBounds(140, 80, 350, 25);
		pnl_registro.add(txt_telefono);

		JLabel lbl3 = new JLabel("EMAIL:");
		lbl3.setFont(new Font("Tahoma", Font.BOLD, 14));
		lbl3.setBounds(30, 130, 100, 25);
		pnl_registro.add(lbl3);

		txt_email = new JTextField();
		txt_email.setBounds(140, 130, 350, 25);
		pnl_registro.add(txt_email);

		cmb_categoria = new JComboBox<>();
		cmb_categoria.setModel(new DefaultComboBoxModel<>(new String[] {"Elija una Categoria", "Familia", "Amigos", "Trabajo"}));
		cmb_categoria.setBounds(140, 180, 200, 25);
		pnl_registro.add(cmb_categoria);

		chb_favorito = new JCheckBox("CONTACTO FAVORITO");
		chb_favorito.setBounds(360, 180, 200, 25);
		pnl_registro.add(chb_favorito);

		btn_add = new JButton("AGREGAR");
		btn_add.setBounds(600, 30, 150, 50);
		pnl_registro.add(btn_add);

		btn_modificar = new JButton("MODIFICAR");
		btn_modificar.setBounds(600, 100, 150, 50);
		pnl_registro.add(btn_modificar);

		btn_eliminar = new JButton("ELIMINAR");
		btn_eliminar.setBounds(600, 170, 150, 50);
		pnl_registro.add(btn_eliminar);

		JPanel pnl_listado = new JPanel();
		pnl_listado.setLayout(new BorderLayout(10, 10));
		pestañas.addTab("Listado y Estadísticas", null, pnl_listado, "Ver tabla y datos");

		String[] columnas = {"Nombre", "Teléfono", "Email", "Categoría", "Favorito"};
		modeloTabla = new DefaultTableModel(columnas, 0);
		tbl_contactos = new JTable(modeloTabla);
		JScrollPane scrollPane = new JScrollPane(tbl_contactos);
		pnl_listado.add(scrollPane, BorderLayout.CENTER);

		JPanel pnl_inferior = new JPanel(new GridLayout(2, 1));

		progressBar = new JProgressBar();
		progressBar.setStringPainted(true);
		pnl_inferior.add(progressBar);

		JPanel pnl_botones_lista = new JPanel();
		btn_exportar = new JButton("Exportar a CSV");
		lbl_total = new JLabel("Total Contactos: 0");
		pnl_botones_lista.add(lbl_total);
		pnl_botones_lista.add(btn_exportar);
		pnl_inferior.add(pnl_botones_lista);

		pnl_listado.add(pnl_inferior, BorderLayout.SOUTH);

		new logica_ventana(this);
	}
}
