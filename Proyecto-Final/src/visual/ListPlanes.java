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

import logico.Contrato;
import logico.Orange;
import logico.Plan;
import logico.Servicio;

public class ListPlanes extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtBuscar;
	private JTable table;
	private DefaultTableModel model;
	private ArrayList<Plan> planesMostrados = new ArrayList<>();

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);
	private JButton btnModificar;

	public static void main(String[] args) {
		try {
			ListPlanes dialog = new ListPlanes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ListPlanes() {
		setResizable(false);
		setTitle("Orange - Listado de Planes");
		setBounds(100, 100, 880, 480);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(880, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Planes");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Ofertas y servicios incluidos");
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
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Buscar plan", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelBusqueda.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 6));
		contentPanel.add(panelBusqueda, BorderLayout.NORTH);

		JLabel lblBuscar = new JLabel("Buscar (código, nombre o servicio):");
		lblBuscar.setFont(new Font("SansSerif", Font.BOLD, 12));
		panelBusqueda.add(lblBuscar);

		txtBuscar = new JTextField(32);
		txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtBuscar.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				cargarPlanes();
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
				cargarPlanes();
			}
		});
		panelBusqueda.add(btnLimpiar);

		JPanel panelTabla = new JPanel();
		panelTabla.setBackground(Color.WHITE);
		panelTabla.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Planes registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelTabla.setLayout(new BorderLayout());
		contentPanel.add(panelTabla, BorderLayout.CENTER);

		String[] columnas = {"Código", "Nombre", "Precio Base", "Con ITBIS", "Contratos", "Servicios"};
		model = new DefaultTableModel(columnas, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		table = new JTable(model);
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
				if(index != -1) 
				{
					RegPlan rp = new RegPlan(planesMostrados.get(index));
					rp.setModal(true);
					rp.setVisible(true);
					cargarPlanes();
				}
			}
		});
		btnModificar.setVisible(false);
		buttonPane.add(btnModificar);
		buttonPane.add(btnCerrar);

		cargarPlanes();
	}

	private void cargarPlanes() {
		model.setRowCount(0);
		planesMostrados.clear();
		String filtro = (txtBuscar != null) ? txtBuscar.getText().trim().toLowerCase() : "";

		for (Plan p : Orange.getInstancia().getPlanes()) {
			float base = p.getPrecio();
			float totalItbis = base * (1.0f + Orange.ITBIS);

			int cantContratos = 0;
			for (Contrato ct : Orange.getInstancia().getContratos()) {
				if (ct.getPlan() != null && ct.getPlan().getCodigo().equals(p.getCodigo())) {
					cantContratos++;
				}
			}

			StringBuilder sbServicios = new StringBuilder();
			if (p.getServicios() != null && !p.getServicios().isEmpty()) {
				for (int i = 0; i < p.getServicios().size(); i++) 
				{
					Servicio s = p.getServicios().get(i);
					if (i > 0) 
					{
						sbServicios.append(" | ");
					}
					sbServicios.append(s.getCodigo());
				}
			} 
			else 
			{
				sbServicios.append("Sin servicios");
			}

			String baseFmt = "RD$ " + String.format(Locale.US, "%.2f", base);
			String itbisFmt = "RD$ " + String.format(Locale.US, "%.2f", totalItbis);
			String serviciosTxt = sbServicios.toString();

			String texto = (p.getCodigo() + " " + p.getNombre() + " " + baseFmt + " " + itbisFmt + " " + serviciosTxt).toLowerCase();
			if (filtro.isEmpty() || texto.contains(filtro)) {
				planesMostrados.add(p);
				model.addRow(new Object[]{
						p.getCodigo(),
						p.getNombre(),
						baseFmt,
						itbisFmt,
						cantContratos,
						serviciosTxt
				});
			}
		}
	}
}