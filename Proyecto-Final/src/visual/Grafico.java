package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import logico.Administrador;
import logico.Comercial;
import logico.Contrato;
import logico.Empleado;
import logico.Factura;
import logico.Orange;
import logico.Plan;

public class Grafico extends JFrame
{
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					Grafico frame = new Grafico();
					frame.setVisible(true);
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		});
	}

	public Grafico()
	{
		setResizable(false);
		setTitle("Orange - Gráficas y Estadísticas");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 820, 560);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(fondoClaro);
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(820, 64));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		contentPane.add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Gráficas");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Estadísticas visuales");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		JPanel panelCentro = new JPanel(new BorderLayout());
		panelCentro.setBackground(fondoClaro);
		panelCentro.setBorder(new EmptyBorder(12, 16, 8, 16));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		JTabbedPane tabbedPane = new JTabbedPane();
		tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));
		tabbedPane.setBackground(Color.WHITE);
		panelCentro.add(tabbedPane, BorderLayout.CENTER);

		tabbedPane.addTab("Planes más vendidos", crearGraficoPlanes());
		tabbedPane.addTab("Cobros y Pendientes", crearGraficoCobros());
		tabbedPane.addTab("Clientes y Empleados", crearGraficoCantidad());

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		contentPane.add(buttonPane, BorderLayout.SOUTH);

		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(oscuroBarra);
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCerrar.setFocusPainted(false);
		btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCerrar.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				dispose();
			}
		});
		buttonPane.add(btnCerrar);
	}

	private JPanel crearGraficoPlanes()
	{
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();

		for (Plan p : Orange.getInstancia().getPlanes())
		{
			int vendidos = 0;
			for (Contrato ct : Orange.getInstancia().getContratos())
			{
				if (ct.getPlan() != null && ct.getPlan().getCodigo().equals(p.getCodigo()))
				{
					vendidos++;
				}
			}
			dataset.addValue(vendidos, "Contratos", p.getNombre() + " (" + p.getCodigo() + ")");
		}

		JFreeChart chart = ChartFactory.createBarChart(
				"Contratos por Plan",
				"Plan",
				"Cantidad de Contratos",
				dataset,
				PlotOrientation.VERTICAL,
				false, true, false
		);

		estilizarBarras(chart, naranjaOrange);
		return envolverChart(chart);
	}

	private JPanel crearGraficoCobros()
	{
		float totalCobrado = 0.0f;
		float totalPendiente = 0.0f;

		for (Contrato ct : Orange.getInstancia().getContratos())
		{
			if (ct.getFacturas() != null)
			{
				for (Factura f : ct.getFacturas())
				{
					if (f.isPagada())
					{
						totalCobrado += f.getTotal();
					}
					else
					{
						totalPendiente += f.getTotal();
					}
				}
			}
		}

		DefaultPieDataset dataset = new DefaultPieDataset();
		String lblCobrado = "Cobrado (RD$ " + String.format(Locale.US, "%.2f", totalCobrado) + ")";
		String lblPendiente = "Pendiente (RD$ " + String.format(Locale.US, "%.2f", totalPendiente) + ")";

		dataset.setValue(lblCobrado, totalCobrado);
		dataset.setValue(lblPendiente, totalPendiente);

		JFreeChart chart = ChartFactory.createPieChart(
				"Estado Financiero de Facturación",
				dataset,
				true, true, false
		);

		chart.setBackgroundPaint(Color.WHITE);
		PiePlot plot = (PiePlot) chart.getPlot();
		plot.setBackgroundPaint(Color.WHITE);
		plot.setOutlineVisible(false);
		plot.setSectionPaint(lblCobrado, new Color(34, 139, 34));
		plot.setSectionPaint(lblPendiente, naranjaOrange);

		return envolverChart(chart);
	}

	private JPanel crearGraficoCantidad()
	{
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();

		int cantClientes = Orange.getInstancia().getClientes().size();
		int cantComerciales = 0;
		int cantAdmins = 0;

		for (Empleado emp : Orange.getInstancia().getEmpleados())
		{
			if (emp instanceof Comercial)
			{
				cantComerciales++;
			}
			else if (emp instanceof Administrador)
			{
				cantAdmins++;
			}
		}

		dataset.addValue(cantClientes, "Cantidad", "Clientes");
		dataset.addValue(cantComerciales, "Cantidad", "Comerciales");
		dataset.addValue(cantAdmins, "Cantidad", "Administradores");

		JFreeChart chart = ChartFactory.createBarChart(
				"Distribución de Clientes y Personal",
				"Tipo de Usuario",
				"Cantidad Registrada",
				dataset,
				PlotOrientation.VERTICAL,
				false, true, false
		);

		estilizarBarras(chart, oscuroBarra);
		return envolverChart(chart);
	}

	private void estilizarBarras(JFreeChart chart, Color colorBarra)
	{
		chart.setBackgroundPaint(Color.WHITE);
		CategoryPlot plot = chart.getCategoryPlot();
		plot.setBackgroundPaint(Color.WHITE);
		plot.setRangeGridlinePaint(new Color(220, 223, 228));
		plot.setOutlineVisible(false);

		BarRenderer renderer = (BarRenderer) plot.getRenderer();
		renderer.setSeriesPaint(0, colorBarra);
		renderer.setDrawBarOutline(false);
	}

	private JPanel envolverChart(JFreeChart chart)
	{
		JPanel contenedor = new JPanel(new BorderLayout());
		contenedor.setBackground(Color.WHITE);
		contenedor.setBorder(new EmptyBorder(8, 8, 8, 8));
		ChartPanel chartPanel = new ChartPanel(chart);
		chartPanel.setMouseWheelEnabled(true);
		contenedor.add(chartPanel, BorderLayout.CENTER);
		return contenedor;
	}
}