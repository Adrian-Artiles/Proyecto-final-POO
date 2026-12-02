package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logico.Cliente;
import logico.Contrato;
import logico.Factura;
import logico.Orange;
import logico.Plan;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

public class PCliente extends JFrame
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1071969930967330157L;
	private JPanel contentPane;
	private Cliente cl = null;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					PCliente frame = new PCliente(null);
					frame.setVisible(true);
				} catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public PCliente(Cliente aux)
	{
		cl = aux;
		setTitle("Orange - Cliente");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 663, 460);
		setLocationRelativeTo(null);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(oscuroBarra);
		menuBar.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));
		setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("Planes Disponibles");
		mnNewMenu.setForeground(Color.WHITE);
		mnNewMenu.setFont(new Font("SansSerif", Font.PLAIN, 13));
		menuBar.add(mnNewMenu);

		JMenuItem mntmNewMenuItem_1 = new JMenuItem("entrar");
		mntmNewMenuItem_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(!Orange.getInstancia().getPlanes().isEmpty()) 
				{
					mostrarPlanesDisponibles();
				}
				else 
				{
					JOptionPane.showMessageDialog(null, "No hay Planes disponibles", "No hay Planes", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		mnNewMenu.add(mntmNewMenuItem_1);

		JMenu mnNewMenu_1 = new JMenu("Mis Contratos");
		mnNewMenu_1.setForeground(Color.WHITE);
		mnNewMenu_1.setFont(new Font("SansSerif", Font.PLAIN, 13));
		menuBar.add(mnNewMenu_1);

		JMenuItem mntmNewMenuItem = new JMenuItem("Entrar");
		mntmNewMenuItem.setFont(new Font("SansSerif", Font.PLAIN, 12));
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(cl != null && !cl.getContratos().isEmpty()) 
				{
					ListContratos lc = new ListContratos(cl, null);
					lc.setModal(true);
					lc.setVisible(true);
				}
				else 
				{
					JOptionPane.showMessageDialog(null, "No tienes contratos todavía", "No tiene contrato", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem);

		JMenu mnNewMenu_2 = new JMenu("Deudas");
		mnNewMenu_2.setForeground(Color.WHITE);
		mnNewMenu_2.setFont(new Font("SansSerif", Font.PLAIN, 13));
		menuBar.add(mnNewMenu_2);

		JMenuItem mntmVerDeudas = new JMenuItem("consultar");
		mntmVerDeudas.setFont(new Font("SansSerif", Font.PLAIN, 12));
		mntmVerDeudas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarDeudas();
			}
		});
		mnNewMenu_2.add(mntmVerDeudas);

		contentPane = new JPanel();
		contentPane.setBackground(fondoClaro);
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(663, 68));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		contentPane.add(panelHeader, BorderLayout.NORTH);

		String nombreCl = (cl != null) ? (cl.getNombre() + " " + cl.getApellido()).trim() : "Cliente";
		JLabel lblTitulo = new JLabel("Orange - " + nombreCl);
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("portal del cliente");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		JPanel panel = new JPanel();
		panel.setBackground(fondoClaro);
		contentPane.add(panel, BorderLayout.CENTER);
		panel.setLayout(null);

		int cantContratos = (cl != null && cl.getContratos() != null) ? cl.getContratos().size() : 0;
		float totalDeuda = calcularDeuda();

		JPanel panelInfo = new JPanel();
		panelInfo.setBackground(Color.WHITE);
		panelInfo.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "resumen de cuenta", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelInfo.setBounds(18, 16, 610, 105);
		panelInfo.setLayout(null);
		panel.add(panelInfo);

		JLabel lblContratosTxt = new JLabel("contratos: " + cantContratos);
		lblContratosTxt.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblContratosTxt.setForeground(oscuroBarra);
		lblContratosTxt.setBounds(18, 34, 175, 26);
		panelInfo.add(lblContratosTxt);

		JLabel lblEstadoTxt = new JLabel("estado: " + ((cl != null && cl.isDeudor()) ? "DEUDOR" : "AL DIA"));
		lblEstadoTxt.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblEstadoTxt.setForeground((cl != null && cl.isDeudor()) ? new Color(190, 40, 40) : new Color(34, 139, 34));
		lblEstadoTxt.setBounds(200, 34, 175, 26);
		panelInfo.add(lblEstadoTxt);

		JLabel lblDeudaTxt = new JLabel("deuda: RD$ " + String.format(java.util.Locale.US, "%.2f", totalDeuda));
		lblDeudaTxt.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblDeudaTxt.setForeground(naranjaOrange);
		lblDeudaTxt.setBounds(380, 34, 215, 26);
		panelInfo.add(lblDeudaTxt);

		JButton btnPlanes = new JButton("Planes Disponibles");
		btnPlanes.setBackground(naranjaOrange);
		btnPlanes.setForeground(Color.WHITE);
		btnPlanes.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnPlanes.setFocusPainted(false);
		btnPlanes.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnPlanes.setBounds(18, 145, 192, 52);
		btnPlanes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmNewMenuItem_1.doClick();
			}
		});
		panel.add(btnPlanes);

		JButton btnContratos = new JButton("Mis Contratos");
		btnContratos.setBackground(oscuroBarra);
		btnContratos.setForeground(Color.WHITE);
		btnContratos.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnContratos.setFocusPainted(false);
		btnContratos.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnContratos.setBounds(226, 145, 192, 52);
		btnContratos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmNewMenuItem.doClick();
			}
		});
		panel.add(btnContratos);

		JButton btnDeudas = new JButton("Deudas");
		btnDeudas.setBackground(naranjaOrange);
		btnDeudas.setForeground(Color.WHITE);
		btnDeudas.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnDeudas.setFocusPainted(false);
		btnDeudas.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnDeudas.setBounds(434, 145, 194, 52);
		btnDeudas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mntmVerDeudas.doClick();
			}
		});
		panel.add(btnDeudas);

		JPanel panelFooter = new JPanel();
		panelFooter.setBackground(new Color(235, 237, 240));
		panelFooter.setPreferredSize(new Dimension(663, 32));
		panelFooter.setBorder(new EmptyBorder(6, 16, 6, 16));
		panelFooter.setLayout(new BorderLayout());
		contentPane.add(panelFooter, BorderLayout.SOUTH);

		JLabel lblUser = new JLabel("Usuario: " + ((cl != null) ? cl.getUserName() : "-"));
		lblUser.setForeground(new Color(90, 90, 90));
		lblUser.setFont(new Font("SansSerif", Font.PLAIN, 12));
		panelFooter.add(lblUser, BorderLayout.WEST);

		JLabel lblSalir = new JLabel("CERRAR SESION");
		lblSalir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		lblSalir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Login l = new Login();
				l.setVisible(true);
				dispose();
			}
		});
		lblSalir.setForeground(new Color(90, 90, 90));
		lblSalir.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblSalir.setHorizontalAlignment(SwingConstants.RIGHT);
		panelFooter.add(lblSalir, BorderLayout.EAST);
	}

	private float calcularDeuda()
	{
		float suma = 0.0f;
		if(cl != null && cl.getContratos() != null) 
		{
			for(Contrato ct : cl.getContratos()) 
			{
				if(ct.getFacturas() != null) 
				{
					for(Factura f : ct.getFacturas()) 
					{
						if(!f.isPagada()) 
						{
							suma += f.getTotal();
						}
					}
				}
			}
		}
		return suma;
	}

	private void mostrarPlanesDisponibles()
	{
		ArrayList<Plan> planes = Orange.getInstancia().getPlanes();
		DefaultListModel<String> modelo = new DefaultListModel<>();
		for(Plan p : planes) 
		{
			float conItbis = p.getPrecio() * (1.0f + Orange.ITBIS);
			boolean yaTiene = (cl != null) && cl.planContratado(p);
			modelo.addElement(p.getCodigo() + " - " + p.getNombre() + " | RD$ " + String.format(java.util.Locale.US, "%.2f", conItbis) + (yaTiene ? " [Contratado]" : ""));
		}
		abrirLista("Planes Disponibles", modelo);
	}

	private void mostrarDeudas()
	{
		DefaultListModel<String> modelo = new DefaultListModel<>();
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		float total = 0.0f;

		if(cl != null && cl.getContratos() != null) 
		{
			for(Contrato ct : cl.getContratos()) 
			{
				if(ct.getFacturas() != null) 
				{
					for(Factura f : ct.getFacturas()) 
					{
						if(!f.isPagada()) 
						{
							total += f.getTotal();
							String fTxt = (f.getFecha() != null) ? f.getFecha().format(fmt) : "-";
							modelo.addElement("Contrato " + ct.getCodigo() + " | Factura " + f.getCodigo() + " | Vence: " + fTxt + " | RD$ " + String.format(java.util.Locale.US, "%.2f", f.getTotal()));
						}
					}
				}
			}
		}

		if(modelo.isEmpty()) 
		{
			JOptionPane.showMessageDialog(null, "No tienes deudas pendientes", "Deudas", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		modelo.addElement("TOTAL PENDIENTE: RD$ " + String.format(java.util.Locale.US, "%.2f", total));
		abrirLista("Deudas Pendientes", modelo);
	}

	private void abrirLista(String titulo, DefaultListModel<String> modelo)
	{
		JDialog dlg = new JDialog(this, titulo, true);
		dlg.setSize(600, 320);
		dlg.setLocationRelativeTo(this);
		dlg.getContentPane().setLayout(new BorderLayout(6, 6));

		JList<String> lista = new JList<>(modelo);
		lista.setFont(new Font("SansSerif", Font.PLAIN, 13));
		dlg.getContentPane().add(new JScrollPane(lista), BorderLayout.CENTER);

		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setBackground(oscuroBarra);
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFocusPainted(false);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlg.dispose();
			}
		});

		JPanel sur = new JPanel();
		sur.setBackground(new Color(235, 237, 240));
		sur.add(btnCerrar);
		dlg.getContentPane().add(sur, BorderLayout.SOUTH);

		dlg.setVisible(true);
	}
}