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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import logico.Cliente;
import logico.Contrato;
import logico.Factura;
import logico.Orange;
import logico.Validador;

public class RegPago extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtBuscarCliente;
	private JTextField txtCliente;
	private JComboBox<Object> cbxContrato;
	private Cliente cl = null;
	private Contrato ct = null;
	private DateTimeFormatter formato;
	private JTextField txtTotal;
	private JSpinner spnPagar;
	private JLabel lblCod;
	private JLabel lblEstado;
	private JLabel lblDesde;
	private JLabel lblHasta;
	private JLabel lblPlan;
	private DefaultListModel<String> modeloFacturas;
	private JList<String> listFacturas;
	private JButton btnPagar;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	public static void main(String[] args) {
		try {
			RegPago dialog = new RegPago();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public RegPago() {
		setResizable(false);
		setTitle("Orange - Pagar Facturas");
		setBounds(100, 100, 560, 645);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(560, 64));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Pagar Facturas");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Cobro de cuotas");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(10, 14, 6, 14));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 8));

		JPanel panelSeleccion = new JPanel();
		panelSeleccion.setBackground(Color.WHITE);
		panelSeleccion.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Cliente y contrato", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelSeleccion, BorderLayout.NORTH);
		panelSeleccion.setLayout(new GridLayout(3, 2, 10, 8));

		JLabel lblBuscarCliente = new JLabel("Buscar cliente (cédula o nombre):");
		lblBuscarCliente.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelSeleccion.add(lblBuscarCliente);

		txtBuscarCliente = new JTextField();
		txtBuscarCliente.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtBuscarCliente.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				buscarCliente(txtBuscarCliente.getText());
			}
		});
		panelSeleccion.add(txtBuscarCliente);

		JLabel lblCliente = new JLabel("Cliente seleccionado:");
		lblCliente.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelSeleccion.add(lblCliente);

		txtCliente = new JTextField();
		txtCliente.setEditable(false);
		txtCliente.setBackground(new Color(235, 237, 240));
		txtCliente.setFont(new Font("SansSerif", Font.BOLD, 13));
		txtCliente.setText("-");
		panelSeleccion.add(txtCliente);

		JLabel lblContrato = new JLabel("Contrato:");
		lblContrato.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelSeleccion.add(lblContrato);

		cbxContrato = new JComboBox<>();
		cbxContrato.setBackground(Color.WHITE);
		cbxContrato.setFont(new Font("SansSerif", Font.PLAIN, 13));
		cbxContrato.setEnabled(false);
		cbxContrato.addItem("<<SELECCIONE>>");
		cbxContrato.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (cbxContrato.getSelectedIndex() > 0) {
					ct = (Contrato) cbxContrato.getSelectedItem();
					llenarDatos(ct);
				} else {
					ct = null;
					LimpiarDatos();
				}
			}
		});
		panelSeleccion.add(cbxContrato);

		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(fondoClaro);
		panelCentro.setLayout(new BorderLayout(0, 8));
		contentPanel.add(panelCentro, BorderLayout.CENTER);

		JPanel panelContrato = new JPanel();
		panelContrato.setBackground(Color.WHITE);
		panelContrato.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Detalle del contrato y cobro", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelContrato.setPreferredSize(new Dimension(520, 225));
		panelCentro.add(panelContrato, BorderLayout.NORTH);
		panelContrato.setLayout(null);

		JLabel lblCodigoTitulo = new JLabel("Código:");
		lblCodigoTitulo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCodigoTitulo.setBounds(14, 20, 85, 24);
		panelContrato.add(lblCodigoTitulo);

		lblCod = new JLabel("-");
		lblCod.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblCod.setBounds(105, 20, 120, 24);
		panelContrato.add(lblCod);

		JLabel lblDesdeTitulo = new JLabel("Desde:");
		lblDesdeTitulo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblDesdeTitulo.setBounds(245, 20, 65, 24);
		panelContrato.add(lblDesdeTitulo);

		lblDesde = new JLabel("-");
		lblDesde.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblDesde.setBounds(315, 20, 175, 24);
		panelContrato.add(lblDesde);

		JLabel lblEstadoTitulo = new JLabel("Estado:");
		lblEstadoTitulo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblEstadoTitulo.setBounds(14, 48, 85, 24);
		panelContrato.add(lblEstadoTitulo);

		lblEstado = new JLabel("-");
		lblEstado.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblEstado.setBounds(105, 48, 120, 24);
		panelContrato.add(lblEstado);

		JLabel lblHastaTitulo = new JLabel("Hasta:");
		lblHastaTitulo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblHastaTitulo.setBounds(245, 48, 65, 24);
		panelContrato.add(lblHastaTitulo);

		lblHasta = new JLabel("-");
		lblHasta.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblHasta.setBounds(315, 48, 175, 24);
		panelContrato.add(lblHasta);

		JLabel lblPlanTitulo = new JLabel("Plan:");
		lblPlanTitulo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblPlanTitulo.setBounds(14, 78, 85, 24);
		panelContrato.add(lblPlanTitulo);

		lblPlan = new JLabel("-");
		lblPlan.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblPlan.setBounds(105, 78, 390, 24);
		panelContrato.add(lblPlan);

		JLabel lblFacturasAPagar = new JLabel("Facturas a pagar (meses):");
		lblFacturasAPagar.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblFacturasAPagar.setBounds(14, 114, 195, 28);
		panelContrato.add(lblFacturasAPagar);

		spnPagar = new JSpinner();
		spnPagar.setFont(new Font("SansSerif", Font.PLAIN, 13));
		spnPagar.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent arg0) {
				if (ct != null) {
					actualizarListaYTotal(ct);
				}
			}
		});
		spnPagar.setEnabled(false);
		spnPagar.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), Integer.valueOf(1), Integer.valueOf(1)));
		spnPagar.setBounds(215, 114, 110, 28);
		panelContrato.add(spnPagar);

		JLabel lblTotalAPagar = new JLabel("Total a pagar (RD$):");
		lblTotalAPagar.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblTotalAPagar.setBounds(14, 154, 195, 34);
		panelContrato.add(lblTotalAPagar);

		txtTotal = new JTextField();
		txtTotal.setText("0.00");
		txtTotal.setHorizontalAlignment(SwingConstants.CENTER);
		txtTotal.setForeground(naranjaOrange);
		txtTotal.setFont(new Font("SansSerif", Font.BOLD, 18));
		txtTotal.setEditable(false);
		txtTotal.setColumns(10);
		txtTotal.setBackground(new Color(235, 237, 240));
		txtTotal.setBounds(215, 152, 165, 40);
		panelContrato.add(txtTotal);

		JPanel panelListaFacturas = new JPanel();
		panelListaFacturas.setBackground(Color.WHITE);
		panelListaFacturas.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Facturas pendientes seleccionadas", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelListaFacturas.setLayout(new BorderLayout());
		panelCentro.add(panelListaFacturas, BorderLayout.CENTER);

		modeloFacturas = new DefaultListModel<>();
		listFacturas = new JList<>(modeloFacturas);
		listFacturas.setFont(new Font("SansSerif", Font.PLAIN, 13));
		JScrollPane scrollFacturas = new JScrollPane(listFacturas);
		panelListaFacturas.add(scrollFacturas, BorderLayout.CENTER);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		btnPagar = new JButton("Pagar");
		btnPagar.setBackground(naranjaOrange);
		btnPagar.setForeground(Color.WHITE);
		btnPagar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnPagar.setFocusPainted(false);
		btnPagar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnPagar.setEnabled(false);
		btnPagar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (!validarPago()) {
					return;
				}

				ArrayList<Factura> pendientes = obtenerFacturasPendientes(ct);
				int cantidad = Integer.parseInt(spnPagar.getValue().toString());
				int limite = Math.min(cantidad, pendientes.size());

				for (int i = 0; i < limite; i++) {
					pendientes.get(i).setPagada(true);
				}

				ct.verificarContrato();
				cl.setDeudor(!cl.clientePago());
				Orange.getInstancia().guardarArchivo();

				JOptionPane.showMessageDialog(null, "Pago registrado correctamente (" + limite + " factura(s)).", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);

				if (cl.clientePago()) {
					limpiarSeleccionCliente();
				} else {
					llenarContrato(cl);
				}
			}
		});
		btnPagar.setActionCommand("OK");
		buttonPane.add(btnPagar);
		getRootPane().setDefaultButton(btnPagar);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBackground(oscuroBarra);
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setActionCommand("Cancel");
		buttonPane.add(btnCancelar);
	}

	private void buscarCliente(String filtro) {
		String texto = (filtro == null) ? "" : filtro.trim().toLowerCase();
		Cliente encontrado = null;

		if (!texto.isEmpty()) {
			for (Cliente c : Orange.getInstancia().getClientes()) {
				if (!c.clientePago()) {
					String cedula = (c.getCedula() != null) ? c.getCedula().toLowerCase() : "";
					String nombre = (c.getNombre() != null) ? c.getNombre().toLowerCase() : "";
					String apellido = (c.getApellido() != null) ? c.getApellido().toLowerCase() : "";
					String completo = nombre + " " + apellido;

					if (cedula.equals(texto)) {
						encontrado = c;
						break;
					}
					if (encontrado == null && (cedula.contains(texto) || completo.contains(texto))) {
						encontrado = c;
					}
				}
			}
		}

		if (encontrado != null) {
			if (cl != encontrado) {
				cl = encontrado;
				txtCliente.setText(cl.getCedula() + " - " + cl.getNombre() + " " + cl.getApellido());
				cbxContrato.setEnabled(true);
				llenarContrato(cl);
			}
		} else {
			cl = null;
			ct = null;
			txtCliente.setText(texto.isEmpty() ? "-" : "Sin coincidencias pendientes");
			cbxContrato.setEnabled(false);
			cbxContrato.removeAllItems();
			cbxContrato.addItem("<<SELECCIONE>>");
			LimpiarDatos();
		}
	}

	private boolean validarPago() {
		if (cl == null) {
			JOptionPane.showMessageDialog(null, "Debe buscar y seleccionar un cliente válido", "ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (ct == null || cbxContrato.getSelectedIndex() <= 0) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar un contrato", "ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (!Validador.numeroIntValido(spnPagar.getValue().toString(), "Facturas a pagar")) {
			return false;
		}
		ArrayList<Factura> pendientes = obtenerFacturasPendientes(ct);
		int cantidad = Integer.parseInt(spnPagar.getValue().toString());
		if (pendientes.isEmpty() || cantidad <= 0 || cantidad > pendientes.size()) {
			JOptionPane.showMessageDialog(null, "Cantidad de facturas a pagar no válida", "ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private void limpiarSeleccionCliente() {
		cl = null;
		ct = null;
		txtBuscarCliente.setText("");
		txtCliente.setText("-");
		cbxContrato.setEnabled(false);
		cbxContrato.removeAllItems();
		cbxContrato.addItem("<<SELECCIONE>>");
		LimpiarDatos();
	}

	private ArrayList<Factura> obtenerFacturasPendientes(Contrato contrato) {
		ArrayList<Factura> pendientes = new ArrayList<>();
		if (contrato != null && contrato.getFacturas() != null) {
			for (Factura f : contrato.getFacturas()) {
				if (!f.isPagada()) {
					pendientes.add(f);
				}
			}
		}
		return pendientes;
	}

	protected void actualizarListaYTotal(Contrato contrato) {
		modeloFacturas.clear();
		ArrayList<Factura> pendientes = obtenerFacturasPendientes(contrato);
		int cantidad = Integer.parseInt(spnPagar.getValue().toString());
		if (cantidad > pendientes.size()) {
			cantidad = pendientes.size();
		}

		for (int i = 0; i < cantidad; i++) {
			Factura f = pendientes.get(i);
			String fechaTxt = (f.getFecha() != null) ? f.getFecha().format(formato) : "-";
			String estadoVenc = (f.getFecha() != null && f.getFecha().isBefore(LocalDate.now())) ? " [VENCIDA]" : "";
			modeloFacturas.addElement("Mes " + (i + 1) + " | " + f.getCodigo() + " | Vence: " + fechaTxt + " | RD$ " + String.format(java.util.Locale.US, "%.2f", f.getTotal()) + estadoVenc);
		}

		calcularTotal(contrato);
	}

	protected void calcularTotal(Contrato contrato) 
	{
		float total = 0.0f;
		ArrayList<Factura> pendientes = obtenerFacturasPendientes(contrato);
		int cantidad = Integer.parseInt(spnPagar.getValue().toString());
		int limite = Math.min(cantidad, pendientes.size());

		for (int i = 0; i < limite; i++) {
			total += pendientes.get(i).getTotal();
		}

		txtTotal.setText(String.format(java.util.Locale.US, "%.2f", total));
	}

	protected void llenarDatos(Contrato contrato) 
	{
		lblCod.setText(contrato.getCodigo());
		lblEstado.setText(contrato.isActivo() ? "ACTIVO" : "FINALIZADO");
		lblDesde.setText(contrato.getFechaIng().format(formato).toString());
		lblHasta.setText(contrato.getFechaFin().format(formato).toString());
		lblPlan.setText(contrato.getPlan().toString());

		int pendientes = obtenerFacturasPendientes(contrato).size();
		int maxMeses = Math.max(1, pendientes);
		spnPagar.setModel(new SpinnerNumberModel(1, 1, maxMeses, 1));
		spnPagar.setEnabled(pendientes > 0);
		btnPagar.setEnabled(pendientes > 0);
		actualizarListaYTotal(contrato);
	}

	protected void LimpiarDatos() 
	{
		ct = null;
		lblCod.setText("-");
		lblEstado.setText("-");
		lblDesde.setText("-");
		lblHasta.setText("-");
		lblPlan.setText("-");
		spnPagar.setModel(new SpinnerNumberModel(1, 1, 1, 1));
		spnPagar.setEnabled(false);
		btnPagar.setEnabled(false);
		modeloFacturas.clear();
		txtTotal.setText("0.00");
	}

	protected void llenarContrato(Cliente c) {
		cbxContrato.removeAllItems();
		cbxContrato.addItem("<<SELECCIONE>>");

		for (Contrato contrato : c.getContratos()) {
			if (!contrato.pagoCompleto()) {
				cbxContrato.addItem(contrato);
			}
		}
		LimpiarDatos();
	}

	public boolean hayClientesPorPagar() {
		for (Cliente c : Orange.getInstancia().getClientes()) {
			if (!c.clientePago()) {
				return true;
			}
		}
		return false;
	}
}