package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logico.Comercial;
import logico.Contrato;
import logico.Empleado;
import logico.Factura;
import logico.Orange;
import logico.Plan;

public class Reportes extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	public static void main(String[] args) {
		try {
			Reportes dialog = new Reportes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Reportes() {
		setResizable(false);
		setTitle("Orange - Reportes y Estadisticas");
		setBounds(100, 100, 720, 480);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(720, 64));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Reportes");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("estadisticas generales");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(12, 16, 8, 16));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 12));

		String planMasVendido = obtenerPlanMasVendido();
		String resumenCobros = obtenerResumenCobros();
		String topVendedor = obtenerEmpleadoMasVentas();

		JPanel panelMetricas = new JPanel();
		panelMetricas.setBackground(fondoClaro);
		panelMetricas.setLayout(new GridLayout(1, 3, 12, 12));
		panelMetricas.setPreferredSize(new Dimension(680, 130));
		contentPanel.add(panelMetricas, BorderLayout.NORTH);

		panelMetricas.add(crearTarjeta("1. Plan mas vendido", planMasVendido, naranjaOrange));
		panelMetricas.add(crearTarjeta("2. Cobros y deudas", resumenCobros, oscuroBarra));
		panelMetricas.add(crearTarjeta("3. Mas ventas", topVendedor, naranjaOrange));

		JPanel panelDetalle = new JPanel();
		panelDetalle.setBackground(Color.WHITE);
		panelDetalle.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "desglose de planes por contratos", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelDetalle.setLayout(new BorderLayout());
		contentPanel.add(panelDetalle, BorderLayout.CENTER);

		DefaultListModel<String> modelo = new DefaultListModel<>();
		cargarDesglosePlanes(modelo);

		JList<String> lista = new JList<>(modelo);
		lista.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panelDetalle.add(new JScrollPane(lista), BorderLayout.CENTER);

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
		buttonPane.add(btnCerrar);
	}

	private String obtenerPlanMasVendido() {
		Map<String, Integer> conteo = new HashMap<>();
		for (Contrato ct : Orange.getInstancia().getContratos()) {
			if (ct.getPlan() != null) {
				String key = ct.getPlan().getCodigo() + " - " + ct.getPlan().getNombre();
				conteo.put(key, conteo.getOrDefault(key, 0) + 1);
			}
		}

		String mejorPlan = "Sin ventas";
		int max = 0;
		for (Map.Entry<String, Integer> entry : conteo.entrySet()) {
			if (entry.getValue() > max) {
				max = entry.getValue();
				mejorPlan = entry.getKey();
			}
		}
		return (max > 0) ? mejorPlan + " (" + max + ")" : mejorPlan;
	}

	private String obtenerResumenCobros() {
		float totalFacturado = 0.0f;
		float totalPendiente = 0.0f;

		for (Contrato ct : Orange.getInstancia().getContratos()) {
			if (ct.getFacturas() != null) {
				for (Factura f : ct.getFacturas()) {
					totalFacturado += f.getTotal();
					if (!f.isPagada()) {
						totalPendiente += f.getTotal();
					}
				}
			}
		}

		return "Pendiente: RD$ " + String.format(java.util.Locale.US, "%.2f", totalPendiente)
				+ " / Total: RD$ " + String.format(java.util.Locale.US, "%.2f", totalFacturado);
	}

	private String obtenerEmpleadoMasVentas() {
		String mejorEmp = "Sin ventas";
		int maxVentas = 0;

		for (Empleado emp : Orange.getInstancia().getEmpleados()) {
			if (emp instanceof Comercial) {
				int v = ((Comercial) emp).getVentas();
				if (v > maxVentas) {
					maxVentas = v;
					mejorEmp = emp.getNombre() + " " + emp.getApellido();
				}
			}
		}

		return (maxVentas > 0) ? mejorEmp + " (" + maxVentas + ")" : mejorEmp;
	}

	private void cargarDesglosePlanes(DefaultListModel<String> modelo) {
		modelo.clear();
		for (Plan p : Orange.getInstancia().getPlanes()) {
			int vendidos = 0;
			for (Contrato ct : Orange.getInstancia().getContratos()) {
				if (ct.getPlan() != null && ct.getPlan().getCodigo().equals(p.getCodigo())) {
					vendidos++;
				}
			}
			modelo.addElement(p.getCodigo() + " - " + p.getNombre()
					+ " | Precio base: RD$ " + String.format(java.util.Locale.US, "%.2f", p.getPrecio())
					+ " | Contratos: " + vendidos);
		}
	}

	private JPanel crearTarjeta(String titulo, String valor, Color acento) {
		JPanel card = new JPanel(new BorderLayout(4, 4));
		card.setBackground(Color.WHITE);
		card.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, acento),
				new EmptyBorder(10, 12, 10, 12)
		));

		JLabel lblT = new JLabel(titulo);
		lblT.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblT.setForeground(new Color(90, 90, 90));

		JLabel lblV = new JLabel("<html>" + valor + "</html>");
		lblV.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblV.setForeground(oscuroBarra);

		card.add(lblT, BorderLayout.NORTH);
		card.add(lblV, BorderLayout.CENTER);
		return card;
	}
}