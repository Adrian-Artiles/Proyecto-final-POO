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
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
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

import logico.Cable;
import logico.InternetHogar;
import logico.Orange;
import logico.Servicio;
import logico.Telefono;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ListServicios extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtBuscar;
	private JComboBox<String> cbxTipo;
	private JTable table;
	private DefaultTableModel model;
	private ArrayList<Servicio> serviciosMostrados = new ArrayList<>();

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);
	private JButton btnModificar;

	public static void main(String[] args) {
		try {
			ListServicios dialog = new ListServicios();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ListServicios() {
		setResizable(false);
		setTitle("Orange - Listado de Servicios");
		setBounds(100, 100, 820, 480);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(820, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Servicios");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Catálogo de servicios");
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
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Filtrar servicios", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelBusqueda.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 6));
		contentPanel.add(panelBusqueda, BorderLayout.NORTH);

		JLabel lblTipo = new JLabel("Tipo:");
		lblTipo.setFont(new Font("SansSerif", Font.BOLD, 12));
		panelBusqueda.add(lblTipo);

		cbxTipo = new JComboBox<>();
		cbxTipo.setBackground(Color.WHITE);
		cbxTipo.setFont(new Font("SansSerif", Font.PLAIN, 12));
		cbxTipo.setModel(new DefaultComboBoxModel<String>(new String[] {"Todos", "Teléfono", "Hogar", "Cable"}));
		cbxTipo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarServicios();
			}
		});
		panelBusqueda.add(cbxTipo);

		JLabel lblBuscar = new JLabel("Buscar:");
		lblBuscar.setFont(new Font("SansSerif", Font.BOLD, 12));
		panelBusqueda.add(lblBuscar);

		txtBuscar = new JTextField(24);
		txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtBuscar.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				cargarServicios();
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
				cbxTipo.setSelectedIndex(0);
				cargarServicios();
			}
		});
		panelBusqueda.add(btnLimpiar);

		JPanel panelTabla = new JPanel();
		panelTabla.setBackground(Color.WHITE);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Servicios registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelTabla.setLayout(new BorderLayout());
		contentPanel.add(panelTabla, BorderLayout.CENTER);

		String[] columnas = {"Código", "Tipo", "Precio Base", "Características"};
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
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = table.getSelectedRow();
				if (index != -1) 
				{
					RegServicio rs = new RegServicio(serviciosMostrados.get(index));
					rs.setModal(true);
					rs.setVisible(true);
					cargarServicios();
				}
			}
		});
		btnModificar.setVisible(false);
		buttonPane.add(btnModificar);
		buttonPane.add(btnCerrar);

		cargarServicios();
	}

	private void cargarServicios() {
		model.setRowCount(0);
		serviciosMostrados.clear();

		String filtro = txtBuscar.getText().trim().toLowerCase();
		String tipoFiltro = (cbxTipo != null && cbxTipo.getSelectedItem() != null) ? cbxTipo.getSelectedItem().toString() : "Todos";

		for (Servicio s : Orange.getInstancia().getServicios()) {
			String tipo;
			String caracteristicas;

			if (s instanceof Telefono) {
				Telefono tel = (Telefono) s;
				tipo = "Teléfono";
				caracteristicas = tel.getMinutosLlamada() + " min | " + tel.getDatos() + " GB";
			} else if (s instanceof InternetHogar) {
				InternetHogar hogar = (InternetHogar) s;
				tipo = "Hogar";
				caracteristicas = "Subida: " + hogar.getVelocidadSubida() + " Mbps | Bajada: " + hogar.getVelocidadBajada() + " Mbps";
			} else if (s instanceof Cable) {
				Cable cable = (Cable) s;
				tipo = "Cable";
				caracteristicas = cable.getCantCanales() + " canales" + (cable.isHd() ? " | HD" : " | Estándar");
			} else {
				tipo = "Servicio";
				caracteristicas = s.toString();
			}

			if (!tipoFiltro.equals("Todos") && !tipo.equalsIgnoreCase(tipoFiltro)) {
				continue;
			}

			String precioFmt = "RD$ " + String.format(Locale.US, "%.2f", s.getPrecio());
			String texto = (s.getCodigo() + " " + tipo + " " + precioFmt + " " + caracteristicas).toLowerCase();

			if (filtro.isEmpty() || texto.contains(filtro)) {
				serviciosMostrados.add(s);
				model.addRow(new Object[]{
						s.getCodigo(),
						tipo,
						precioFmt,
						caracteristicas
				});
			}
		}
	}
}