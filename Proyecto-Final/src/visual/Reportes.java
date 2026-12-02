package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logico.Cliente;
import logico.Contrato;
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
		setTitle("Orange - Reportes y gráficas");
		setBounds(100, 100, 920, 620);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(920, 64));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Reportes estadísticos");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Indicadores de cartera, facturación y planes");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(12, 16, 8, 16));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 12));

		ArrayList<Cliente> clientes = Orange.getInstancia().getClientes();
		ArrayList<Contrato> contratos = Orange.getInstancia().getContratos();
		ArrayList<Factura> ventas = Orange.getInstancia().getVentas();
		ArrayList<Plan> planes = Orange.getInstancia().getPlanes();

		int totalClientes = clientes.size();
		int clientesDeudores = 0;
		for (Cliente c : clientes) {
			boolean tienePendiente = false;
			if (c.getContratos() != null) {
				for (Contrato ct : c.getContratos()) {
					if (ct.getFacturas() != null) {
						for (Factura f : ct.getFacturas()) {
							if (!f.isPagada()) {
								tienePendiente = true;
								break;
							}
						}
					}
					if (tienePendiente) {
						break;
					}
				}
			}
			c.setDeudor(tienePendiente);
			if (tienePendiente) {
				clientesDeudores++;
			}
		}
		int clientesAlDia = Math.max(0, totalClientes - clientesDeudores);

		int contratosActivos = 0;
		int contratosInactivos = 0;
		for (Contrato ct : contratos) {
			if (ct.verificarContrato()) {
				contratosActivos++;
			} else {
				contratosInactivos++;
			}
		}

		float montoFacturado = 0.0f;
		float montoCobrado = 0.0f;
		float montoPendiente = 0.0f;
		int facturasPagadas = 0;
		int facturasPendientes = 0;
		for (Factura f : ventas) {
			montoFacturado += f.getTotal();
			if (f.isPagada()) {
				montoCobrado += f.getTotal();
				facturasPagadas++;
			} else {
				montoPendiente += f.getTotal();
				facturasPendientes++;
			}
		}

		JPanel panelKpis = new JPanel();
		panelKpis.setBackground(fondoClaro);
		panelKpis.setLayout(new GridLayout(1, 4, 12, 0));
		panelKpis.setPreferredSize(new Dimension(880, 96));
		contentPanel.add(panelKpis, BorderLayout.NORTH);

		panelKpis.add(crearTarjetaKpi("Clientes", String.valueOf(totalClientes), "Al día: " + clientesAlDia + " | Deudores: " + clientesDeudores, naranjaOrange));
		panelKpis.add(crearTarjetaKpi("Contratos", String.valueOf(contratos.size()), "Activos: " + contratosActivos + " | Inactivos: " + contratosInactivos, oscuroBarra));
		panelKpis.add(crearTarjetaKpi("Ingresos cobrados", "RD$ " + String.format(java.util.Locale.US, "%.2f", montoCobrado), "Facturas pagadas: " + facturasPagadas, new Color(34, 139, 34)));
		panelKpis.add(crearTarjetaKpi("Por cobrar", "RD$ " + String.format(java.util.Locale.US, "%.2f", montoPendiente), "Pendientes: " + facturasPendientes + " | Total: RD$ " + String.format(java.util.Locale.US, "%.2f", montoFacturado), new Color(190, 40, 40)));

		JPanel panelGraficas = new JPanel();
		panelGraficas.setBackground(fondoClaro);
		panelGraficas.setLayout(new GridLayout(1, 2, 14, 0));
		contentPanel.add(panelGraficas, BorderLayout.CENTER);

		Map<String, Integer> datosEstado = new LinkedHashMap<>();
		datosEstado.put("Clientes al día", clientesAlDia);
		datosEstado.put("Clientes deudores", clientesDeudores);
		datosEstado.put("Contratos activos", contratosActivos);
		datosEstado.put("Contratos inactivos", contratosInactivos);

		JPanel panelBarrasEstado = new JPanel(new BorderLayout());
		panelBarrasEstado.setBackground(Color.WHITE);
		panelBarrasEstado.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Estado de clientes y contratos", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelBarrasEstado.add(new PanelGraficaBarras(datosEstado, new Color[] {
				new Color(34, 139, 34),
				new Color(190, 40, 40),
				naranjaOrange,
				new Color(120, 125, 135)
		}), BorderLayout.CENTER);
		panelGraficas.add(panelBarrasEstado);

		Map<String, Integer> datosPlanes = new LinkedHashMap<>();
		for (Plan p : planes) {
			datosPlanes.put(p.getCodigo(), 0);
		}
		for (Contrato ct : contratos) {
			if (ct.getPlan() != null) {
				String cod = ct.getPlan().getCodigo();
				datosPlanes.put(cod, datosPlanes.getOrDefault(cod, 0) + 1);
			}
		}
		if (datosPlanes.isEmpty()) {
			datosPlanes.put("Sin planes", 0);
		}

		JPanel panelBarrasPlanes = new JPanel(new BorderLayout());
		panelBarrasPlanes.setBackground(Color.WHITE);
		panelBarrasPlanes.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Contratos por plan", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelBarrasPlanes.add(new PanelGraficaBarras(datosPlanes, new Color[] {
				oscuroBarra,
				naranjaOrange,
				new Color(55, 125, 195),
				new Color(145, 85, 185)
		}), BorderLayout.CENTER);
		panelGraficas.add(panelBarrasPlanes);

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

	private JPanel crearTarjetaKpi(String titulo, String valor, String detalle, Color acento) {
		JPanel card = new JPanel(new BorderLayout(0, 4));
		card.setBackground(Color.WHITE);
		card.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, acento),
				BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(new Color(220, 223, 228)),
						new EmptyBorder(10, 12, 10, 12)
				)
		));

		JLabel lblT = new JLabel(titulo);
		lblT.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblT.setForeground(new Color(95, 100, 110));
		card.add(lblT, BorderLayout.NORTH);

		JLabel lblV = new JLabel(valor);
		lblV.setFont(new Font("SansSerif", Font.BOLD, 18));
		lblV.setForeground(oscuroBarra);
		card.add(lblV, BorderLayout.CENTER);

		JLabel lblD = new JLabel(detalle);
		lblD.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblD.setForeground(new Color(110, 115, 125));
		card.add(lblD, BorderLayout.SOUTH);

		return card;
	}

	private static class PanelGraficaBarras extends JPanel {
		private static final long serialVersionUID = 1L;
		private final Map<String, Integer> datos;
		private final Color[] paleta;

		public PanelGraficaBarras(Map<String, Integer> datos, Color[] paleta) {
			this.datos = datos;
			this.paleta = paleta;
			setBackground(Color.WHITE);
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

			int w = getWidth();
			int h = getHeight();
			int margenIzq = 24;
			int margenDer = 24;
			int margenSup = 28;
			int margenInf = 48;

			int anchoUtil = Math.max(100, w - margenIzq - margenDer);
			int altoUtil = Math.max(80, h - margenSup - margenInf);

			g2.setColor(new Color(215, 220, 228));
			g2.drawLine(margenIzq, margenSup + altoUtil, w - margenDer, margenSup + altoUtil);

			int maxVal = 1;
			for (int val : datos.values()) {
				if (val > maxVal) {
					maxVal = val;
				}
			}

			int n = Math.max(1, datos.size());
			int espacioTotal = anchoUtil / n;
			int anchoBarra = Math.max(24, Math.min(72, (int) (espacioTotal * 0.55)));

			int idx = 0;
			g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
			for (Map.Entry<String, Integer> entry : datos.entrySet()) {
				int val = entry.getValue();
				int altoBarra = (int) Math.round(((double) val / maxVal) * (altoUtil - 18));
				int x = margenIzq + idx * espacioTotal + (espacioTotal - anchoBarra) / 2;
				int y = margenSup + altoUtil - altoBarra;

				Color colorBarra = paleta[idx % paleta.length];
				g2.setColor(colorBarra);
				g2.fillRoundRect(x, y, anchoBarra, altoBarra, 6, 6);

				g2.setColor(new Color(35, 35, 35));
				g2.setFont(new Font("SansSerif", Font.BOLD, 12));
				String valStr = String.valueOf(val);
				int valW = g2.getFontMetrics().stringWidth(valStr);
				g2.drawString(valStr, x + (anchoBarra - valW) / 2, Math.max(margenSup + 10, y - 5));

				g2.setColor(new Color(75, 80, 90));
				g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
				String etiqueta = entry.getKey();
				int etqW = g2.getFontMetrics().stringWidth(etiqueta);
				g2.drawString(etiqueta, x + (anchoBarra - etqW) / 2, margenSup + altoUtil + 18);

				idx++;
			}

			g2.dispose();
		}
	}
}