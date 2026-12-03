package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import logico.Comercial;
import logico.Empleado;
import logico.Orange;

public class Principal extends JFrame {

	private static final long serialVersionUID = -2338171001859749383L;
	private static Socket sfd = null;
	private static DataInputStream entrada;
	private static DataOutputStream salida;
	private JPanel contentPane;
	private Empleado emp;
	private JMenu mnPersonal;
	private JMenu mnServicios;
	private JLabel lblRespaldo;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal frame = new Principal(null);
					frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Principal(Empleado aux) {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				Orange.getInstancia().guardarArchivo();
			}
		});
		emp = aux;

		setTitle("Orange - Sistema de control");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1140, 720);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 246, 248));
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(25, 25, 25));
		menuBar.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
		setJMenuBar(menuBar);

		Font fontMenu = new Font("SansSerif", Font.BOLD, 14);
		Font fontMenuItem = new Font("SansSerif", Font.PLAIN, 13);

		mnPersonal = new JMenu("Personal");
		mnPersonal.setForeground(Color.WHITE);
		mnPersonal.setFont(fontMenu);
		menuBar.add(mnPersonal);

		JMenuItem mntmRegPersonal = new JMenuItem("Registrar personal");
		mntmRegPersonal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				RegEmpleado ru = new RegEmpleado();
				ru.setModal(true);
				ru.setVisible(true);
			}
		});
		mntmRegPersonal.setFont(fontMenuItem);
		mnPersonal.add(mntmRegPersonal);

		JMenuItem mntmListPersonal = new JMenuItem("Listado de personal");
		mntmListPersonal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ListEmpleados le = new ListEmpleados();
				le.setModal(true);
				le.setVisible(true);
			}
		});
		mntmListPersonal.setFont(fontMenuItem);
		mnPersonal.add(mntmListPersonal);

		JMenu mnClientes = new JMenu("Clientes");
		mnClientes.setForeground(Color.WHITE);
		mnClientes.setFont(fontMenu);
		menuBar.add(mnClientes);

		JMenuItem mntmRegCliente = new JMenuItem("Registrar cliente");
		mntmRegCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegCliente rcl = new RegCliente();
				rcl.setModal(true);
				rcl.setVisible(true);
			}
		});
		mntmRegCliente.setFont(fontMenuItem);
		mnClientes.add(mntmRegCliente);

		JMenuItem mntmListClientes = new JMenuItem("Consultar clientes");
		mntmListClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListClientes lc = new ListClientes();
				lc.setModal(true);
				lc.setVisible(true);
			}
		});
		mntmListClientes.setFont(fontMenuItem);
		mnClientes.add(mntmListClientes);

		mnServicios = new JMenu("Planes y servicios");
		mnServicios.setForeground(Color.WHITE);
		mnServicios.setFont(fontMenu);
		menuBar.add(mnServicios);

		JMenuItem mntmRegServicio = new JMenuItem("Nuevo servicio");
		mntmRegServicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				RegServicio rs = new RegServicio();
				rs.setModal(true);
				rs.setVisible(true);
			}
		});
		mntmRegServicio.setFont(fontMenuItem);
		mnServicios.add(mntmRegServicio);

		JMenuItem mntmListServicios = new JMenuItem("Listado de servicios");
		mntmListServicios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ListServicios ls = new ListServicios();
				ls.setModal(true);
				ls.setVisible(true);
			}
		});
		mntmListServicios.setFont(fontMenuItem);
		mnServicios.add(mntmListServicios);

		JMenuItem mntmRegPlan = new JMenuItem("Crear plan");
		mntmRegPlan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!Orange.getInstancia().getServicios().isEmpty()) {
					RegPlan rp = new RegPlan();
					rp.setModal(true);
					rp.setVisible(true);
				} else {
					JOptionPane.showMessageDialog(null, "Debe crear algún servicio primero", "Faltan los servicios", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		mntmRegPlan.setFont(fontMenuItem);
		mnServicios.add(mntmRegPlan);

		JMenuItem mntmListPlanes = new JMenuItem("Listado de planes");
		mntmListPlanes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListPlanes lp = new ListPlanes();
				lp.setModal(true);
				lp.setVisible(true);
			}
		});
		mntmListPlanes.setFont(fontMenuItem);
		mnServicios.add(mntmListPlanes);

		JMenu mnVentas = new JMenu("Ventas");
		mnVentas.setForeground(Color.WHITE);
		mnVentas.setFont(fontMenu);
		menuBar.add(mnVentas);

		JMenuItem mntmNuevaVenta = new JMenuItem("Realizar venta");
		mntmNuevaVenta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegVenta rg = new RegVenta(emp);
				rg.setModal(true);
				rg.setVisible(true);
			}
		});
		mntmNuevaVenta.setFont(fontMenuItem);
		mnVentas.add(mntmNuevaVenta);

		JMenuItem mntmPagarFactura = new JMenuItem("Pagar facturas");
		mntmPagarFactura.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegPago rpago = new RegPago();
				if (rpago.hayClientesPorPagar()) {
					rpago.setModal(true);
					rpago.setVisible(true);
				} else {
					rpago.dispose();
					JOptionPane.showMessageDialog(null, "No hay clientes con facturas pendientes por pagar", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		mntmPagarFactura.setFont(fontMenuItem);
		mnVentas.add(mntmPagarFactura);

		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setForeground(Color.WHITE);
		mnReportes.setFont(fontMenu);
		menuBar.add(mnReportes);

		JMenuItem mntmGraficas = new JMenuItem("Gráficas y estadísticas");
		mntmGraficas.setFont(fontMenuItem);
		mntmGraficas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Grafico gf = new Grafico();
				gf.setVisible(true);
			}
		});
		mnReportes.add(mntmGraficas);
		
		JMenuItem mntmReporte = new JMenuItem("Reportes ");
		mntmReporte.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Reportes rpt = new Reportes();
				rpt.setModal(true);
				rpt.setVisible(true);
			}
		});
		mntmReporte.setFont(new Font("SansSerif", Font.PLAIN, 13));
		mnReportes.add(mntmReporte);

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(new Color(255, 102, 0));
		panelHeader.setPreferredSize(new Dimension(960, 100));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(16, 32, 16, 32));
		contentPane.add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 34));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSubtitulo = new JLabel("Panel de gesti\u00F3n y ventas");
		lblSubtitulo.setForeground(new Color(255, 235, 215));
		lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 16));
		lblSubtitulo.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSubtitulo, BorderLayout.EAST);

		lblRespaldo = new JLabel("RESPALDAR DATOS");
		lblRespaldo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try {
					sfd = new Socket("127.0.0.1", 8000);
					entrada = new DataInputStream(new FileInputStream(new File("Orange.dat")));
					salida = new DataOutputStream(sfd.getOutputStream());
					int elByte;

					try {
						while ((elByte = entrada.read()) != -1) {
							salida.write(elByte);
							salida.flush();
						}
					} catch (IOException e) {
						System.out.println("Error enviando los datos: " + e.getMessage());
						e.printStackTrace();
					}

					entrada.close();
					salida.close();
					sfd.close();
					JOptionPane.showMessageDialog(null, "Respaldo enviado correctamente al servidor.", "Respaldo exitoso", JOptionPane.INFORMATION_MESSAGE);
				} catch (IOException e) {
					JOptionPane.showMessageDialog(null, "No se pudo conectar con el servidor. Asegúrese de que Server esté encendido.", "Error de respaldo", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		lblRespaldo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblRespaldo.setFont(new Font("SansSerif", Font.BOLD, 19));
		lblRespaldo.setForeground(Color.WHITE);
		lblRespaldo.setHorizontalAlignment(SwingConstants.CENTER);
		panelHeader.add(lblRespaldo, BorderLayout.CENTER);

		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(new Color(245, 246, 248));
		panelCentro.setBorder(new EmptyBorder(32, 56, 32, 56));
		panelCentro.setLayout(new GridLayout(3, 4, 24, 24));
		contentPane.add(panelCentro, BorderLayout.CENTER);

		Color naranja = new Color(255, 102, 0);
		Color oscuro = new Color(35, 35, 35);

		JButton btnPersonal = crearBotonMenu("Personal", "Registrar empleados", naranja);
		JButton btnListarPersonal = crearBotonMenu("Listar personal", "Consultar empleados", oscuro);
		JButton btnCliente = crearBotonMenu("Cliente", "Registrar clientes", naranja);
		JButton btnListarCliente = crearBotonMenu("Listar cliente", "Consultar clientes", oscuro);
		JButton btnServicio = crearBotonMenu("Servicio", "Registrar servicios", naranja);
		JButton btnListarServicio = crearBotonMenu("Listar servicio", "Consultar servicios", oscuro);
		JButton btnPlan = crearBotonMenu("Plan", "Crear planes", naranja);
		JButton btnListarPlan = crearBotonMenu("Listar plan", "Consultar planes", oscuro);
		JButton btnVenta = crearBotonMenu("Venta", "Contratos y facturas", naranja);
		JButton btnPagar = crearBotonMenu("Pagar", "Cobro de cuotas", oscuro);
		JButton btnReporte = crearBotonMenu("Reporte", "Resumen y métricas", naranja);
		JButton btnGraficas = crearBotonMenu("Gráficas", "Estadísticas generales", oscuro);

		panelCentro.add(btnPersonal);
		panelCentro.add(btnListarPersonal);
		panelCentro.add(btnCliente);
		panelCentro.add(btnListarCliente);
		panelCentro.add(btnServicio);
		panelCentro.add(btnListarServicio);
		panelCentro.add(btnPlan);
		panelCentro.add(btnListarPlan);
		panelCentro.add(btnVenta);
		panelCentro.add(btnPagar);
		panelCentro.add(btnReporte);
		panelCentro.add(btnGraficas);

		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(235, 237, 240));
		panelFooter.setPreferredSize(new Dimension(960, 40));
		panelFooter.setBorder(new EmptyBorder(8, 24, 8, 24));
		panelFooter.setLayout(new BorderLayout());
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		JLabel lblEstado = new JLabel("Usuario: -");
		if (emp != null) {
			lblEstado.setText("Usuario: " + emp.getUserName());
		}
		lblEstado.setForeground(new Color(80, 80, 80));
		lblEstado.setFont(new Font("SansSerif", Font.PLAIN, 14));
		panelFooter.add(lblEstado, BorderLayout.WEST);

		JLabel lblVersion = new JLabel("CERRAR SESIÓN");
		lblVersion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblVersion.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				Login l = new Login();
				l.setVisible(true);
				dispose();
			}
		});
		lblVersion.setForeground(new Color(80, 80, 80));
		lblVersion.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblVersion.setHorizontalAlignment(SwingConstants.RIGHT);
		panelFooter.add(lblVersion, BorderLayout.EAST);

		btnPersonal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmRegPersonal.doClick();
			}
		});

		btnListarPersonal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmListPersonal.doClick();
			}
		});

		btnCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmRegCliente.doClick();
			}
		});

		btnListarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmListClientes.doClick();
			}
		});

		btnServicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmRegServicio.doClick();
			}
		});

		btnListarServicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmListServicios.doClick();
			}
		});

		btnPlan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmRegPlan.doClick();
			}
		});

		btnListarPlan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmListPlanes.doClick();
			}
		});

		btnVenta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmNuevaVenta.doClick();
			}
		});

		btnPagar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmPagarFactura.doClick();
			}
		});

		btnReporte.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmReporte.doClick();
			}
		});

		btnGraficas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmGraficas.doClick();
			}
		});

		if (emp instanceof Comercial) {
			mnPersonal.setEnabled(false);
			mnServicios.setEnabled(false);
			btnPersonal.setEnabled(false);
			btnListarPersonal.setEnabled(false);
		}
	}

	private JButton crearBotonMenu(String titulo, String descripcion, Color colorAcento) {
		JButton btn = new JButton("<html><div style='text-align:center;padding:6px;'>"
				+ "<span style='font-size:19px;font-weight:bold;'>" + titulo + "</span><br><br>"
				+ "<span style='font-size:13px;color:#555555;'>" + descripcion + "</span>"
				+ "</div></html>");
		btn.setBackground(Color.WHITE);
		btn.setForeground(new Color(25, 25, 25));
		btn.setFocusPainted(false);
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btn.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 6, 0, 0, colorAcento),
				BorderFactory.createCompoundBorder(
						BorderFactory.createLineBorder(new Color(220, 223, 228), 1),
						new EmptyBorder(18, 20, 18, 20)
				)
		));
		return btn;
	}
}