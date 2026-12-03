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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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

import logico.Administrador;
import logico.Comercial;
import logico.Empleado;
import logico.Orange;

public class ListEmpleados extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtBuscar;
	private JTable table;
	private DefaultTableModel model;
	private ArrayList<Empleado> empleadosMostrados = new ArrayList<>();
	private JButton btnModificar;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	public static void main(String[] args) {
		try {
			ListEmpleados dialog = new ListEmpleados();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ListEmpleados() {
		setResizable(false);
		setTitle("Orange - Listado de Personal");
		setBounds(100, 100, 860, 480);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(860, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Personal");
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
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Buscar empleado", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelBusqueda.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 6));
		contentPanel.add(panelBusqueda, BorderLayout.NORTH);

		JLabel lblBuscar = new JLabel("Buscar (código, cédula, nombre o rol):");
		lblBuscar.setFont(new Font("SansSerif", Font.BOLD, 12));
		panelBusqueda.add(lblBuscar);

		txtBuscar = new JTextField(32);
		txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtBuscar.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				cargarEmpleados();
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
				cargarEmpleados();
			}
		});
		panelBusqueda.add(btnLimpiar);

		JPanel panelTabla = new JPanel();
		panelTabla.setBackground(Color.WHITE);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Empleados registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelTabla.setLayout(new BorderLayout());
		contentPanel.add(panelTabla, BorderLayout.CENTER);

		String[] columnas = {"Código", "Cédula", "Nombre", "Apellido", "Rol", "Salario Total", "Detalle"};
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

		btnModificar = new JButton("Modificar");
		btnModificar.setBackground(naranjaOrange);
		btnModificar.setForeground(Color.WHITE);
		btnModificar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnModificar.setFocusPainted(false);
		btnModificar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnModificar.setVisible(false);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = table.getSelectedRow();
				if (index != -1) {
					RegEmpleado re = new RegEmpleado(empleadosMostrados.get(index));
					re.setModal(true);
					re.setVisible(true);
					cargarEmpleados();
				}
			}
		});
		buttonPane.add(btnModificar);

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
		buttonPane.add(btnCerrar);

		cargarEmpleados();
	}

	private void cargarEmpleados() {
		model.setRowCount(0);
		empleadosMostrados.clear();
		if (btnModificar != null) {
			btnModificar.setVisible(false);
		}
		String filtro = (txtBuscar != null) ? txtBuscar.getText().trim().toLowerCase() : "";

		for (Empleado emp : Orange.getInstancia().getEmpleados()) {
			String rol = (emp instanceof Administrador) ? "Administrador" : "Comercial";
			String detalle;
			if (emp instanceof Administrador) {
				Administrador adm = (Administrador) emp;
				detalle = "Depto: " + adm.getDepartamento();
			} else if (emp instanceof Comercial) {
				Comercial com = (Comercial) emp;
				detalle = "Comisión: RD$ " + String.format(Locale.US, "%.2f", com.getComision()) + " | Ventas: " + com.getVentas();
			} else {
				detalle = emp.toString();
			}

			String salarioFormateado = "RD$ " + String.format(Locale.US, "%.2f", emp.calcularSalario());
			String texto = (emp.getCodigo() + " " + emp.getCedula() + " " + emp.getNombre() + " "
					+ emp.getApellido() + " " + rol + " " + detalle).toLowerCase();

			if (filtro.isEmpty() || texto.contains(filtro)) {
				empleadosMostrados.add(emp);
				model.addRow(new Object[]{
						emp.getCodigo(),
						emp.getCedula(),
						emp.getNombre(),
						emp.getApellido(),
						rol,
						salarioFormateado,
						detalle
				});
			}
		}
	}
}