package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Cliente;
import logico.Orange;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ListClientes extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtBuscar;
	private JTable table;
	private DefaultTableModel model;
	private ArrayList<Cliente> clientesMostrados = new ArrayList<>();

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);
	private JButton btnModificar;

	public static void main(String[] args) {
		try {
			ListClientes dialog = new ListClientes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ListClientes() {
		setResizable(false);
		setTitle("Orange - Listado de Clientes");
		setBounds(100, 100, 820, 480);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(820, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Clientes");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Consulta y búsqueda");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(10, 14, 6, 14));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 8));

		JPanel panelBusqueda = new JPanel();
		panelBusqueda.setBackground(Color.WHITE);
		panelBusqueda.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Buscar cliente", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelBusqueda.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 6));
		contentPanel.add(panelBusqueda, BorderLayout.NORTH);

		JLabel lblBuscar = new JLabel("Buscar (código, cédula, nombre o estado):");
		lblBuscar.setFont(new Font("SansSerif", Font.BOLD, 12));
		panelBusqueda.add(lblBuscar);

		txtBuscar = new JTextField(30);
		txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtBuscar.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				cargarClientes();
			}
		});
		panelBusqueda.add(txtBuscar);

		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBackground(oscuroBarra);
		btnLimpiar.setForeground(Color.WHITE);
		btnLimpiar.setFont(new Font("SansSerif", Font.BOLD, 12));
		btnLimpiar.setFocusPainted(false);
		btnLimpiar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtBuscar.setText("");
				cargarClientes();
			}
		});
		panelBusqueda.add(btnLimpiar);

		JPanel panelTabla = new JPanel();
		panelTabla.setBackground(Color.WHITE);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Clientes registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelTabla.setLayout(new BorderLayout());
		contentPanel.add(panelTabla, BorderLayout.CENTER);

		String[] columnas = {"Código", "Cédula", "Nombre", "Apellido", "Contratos", "Estado"};
		model = new DefaultTableModel(columnas, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		table = new JTable(model);
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				btnModificar.setVisible(table.getSelectedRow() != -1);
			}
		});
		table.setFont(new Font("SansSerif", Font.PLAIN, 12));
		table.setRowHeight(24);
		table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
		panelTabla.add(new JScrollPane(table), BorderLayout.CENTER);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(oscuroBarra);
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCerrar.setFocusPainted(false);
		btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		
		btnModificar = new JButton("Modificar");
		btnModificar.setVisible(false);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = table.getSelectedRow();
				if (index != -1) {
					RegCliente rc = new RegCliente(clientesMostrados.get(index));
					rc.setModal(true);
					rc.setVisible(true);
					cargarClientes();
				}
			}
		});
		buttonPane.add(btnModificar);
		buttonPane.add(btnCerrar);

		cargarClientes();
	}

	private void cargarClientes() {
		model.setRowCount(0);
		clientesMostrados.clear();
		String filtro = (txtBuscar != null) ? txtBuscar.getText().trim().toLowerCase(Locale.ROOT) : "";

		for (Cliente cl : Orange.getInstancia().getClientes()) {
			int cantContratos = (cl.getContratos() != null) ? cl.getContratos().size() : 0;
			String estado = cl.isDeudor() ? "DEUDOR" : "AL DÍA";
			String texto = (cl.getCodigo() + " " + cl.getCedula() + " " + cl.getNombre() + " "
					+ cl.getApellido() + " " + cantContratos + " " + estado).toLowerCase(Locale.ROOT);

			if (filtro.isEmpty() || texto.contains(filtro)) {
				clientesMostrados.add(cl);
				model.addRow(new Object[]{
						cl.getCodigo(),
						cl.getCedula(),
						cl.getNombre(),
						cl.getApellido(),
						cantContratos,
						estado
				});
			}
		}
	}
}