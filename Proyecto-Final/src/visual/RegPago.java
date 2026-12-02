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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logico.Cliente;
import logico.Contrato;
import logico.Factura;
import logico.Orange;

public class RegPago extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JComboBox<String> cbxClientes;
	private JList<String> listFacturas;
	private DefaultListModel<String> modeloLista;
	private JLabel lblTotalPendiente;

	private ArrayList<Cliente> clientesDeudores = new ArrayList<>();
	private ArrayList<Factura> facturasPendientesActuales = new ArrayList<>();
	private ArrayList<Contrato> contratosDeFacturasActuales = new ArrayList<>();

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
		setTitle("Orange - Registrar pago");
		setBounds(100, 100, 620, 480);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(620, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Pago de facturas");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Cobro y actualización de estado");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(10, 14, 6, 14));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 8));

		JPanel panelTop = new JPanel();
		panelTop.setBackground(Color.WHITE);
		panelTop.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Cliente con facturas pendientes", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelTop, BorderLayout.NORTH);
		panelTop.setLayout(new GridLayout(1, 2, 10, 0));

		JLabel lblCliente = new JLabel("Seleccione un cliente:");
		lblCliente.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelTop.add(lblCliente);

		cbxClientes = new JComboBox<>();
		cbxClientes.setBackground(Color.WHITE);
		cbxClientes.setFont(new Font("SansSerif", Font.PLAIN, 13));
		cbxClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarFacturasClienteSeleccionado();
			}
		});
		panelTop.add(cbxClientes);

		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(Color.WHITE);
		panelCentro.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Facturas pendientes", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new BorderLayout(0, 6));

		modeloLista = new DefaultListModel<>();
		listFacturas = new JList<>(modeloLista);
		listFacturas.setFont(new Font("SansSerif", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(listFacturas);
		panelCentro.add(scrollPane, BorderLayout.CENTER);

		lblTotalPendiente = new JLabel("Total pendiente: RD$ 0.00");
		lblTotalPendiente.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblTotalPendiente.setForeground(naranjaOrange);
		lblTotalPendiente.setHorizontalAlignment(SwingConstants.RIGHT);
		panelCentro.add(lblTotalPendiente, BorderLayout.SOUTH);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton btnPagar = new JButton("Pagar seleccionada");
		btnPagar.setBackground(naranjaOrange);
		btnPagar.setForeground(Color.WHITE);
		btnPagar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnPagar.setFocusPainted(false);
		btnPagar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnPagar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pagarFacturaSeleccionada();
			}
		});
		btnPagar.setActionCommand("OK");
		buttonPane.add(btnPagar);
		getRootPane().setDefaultButton(btnPagar);

		JButton btnPagarTodo = new JButton("Pagar todo");
		btnPagarTodo.setBackground(new Color(34, 139, 34));
		btnPagarTodo.setForeground(Color.WHITE);
		btnPagarTodo.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnPagarTodo.setFocusPainted(false);
		btnPagarTodo.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnPagarTodo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pagarTodasFacturasCliente();
			}
		});
		buttonPane.add(btnPagarTodo);

		JButton btnCancelar = new JButton("Salir");
		btnCancelar.setBackground(oscuroBarra);
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnCancelar.setActionCommand("Cancel");
		buttonPane.add(btnCancelar);

		cargarClientesDeudores();
	}

	public boolean hayClientesPorPagar() {
		return !clientesDeudores.isEmpty();
	}

	private boolean tieneFacturasPendientes(Cliente c) {
		if (c == null || c.getContratos() == null) {
			return false;
		}
		for (Contrato ct : c.getContratos()) {
			if (ct.getFacturas() != null) {
				for (Factura f : ct.getFacturas()) {
					if (!f.isPagada()) {
						return true;
					}
				}
			}
		}
		return false;
	}

	private void actualizarEstadoCliente(Cliente c) {
		if (c == null) {
			return;
		}
		boolean pendiente = tieneFacturasPendientes(c);
		c.setDeudor(pendiente);
		if (c.getContratos() != null) {
			for (Contrato ct : c.getContratos()) {
				ct.verificarContrato();
			}
		}
	}

	private void cargarClientesDeudores() {
		clientesDeudores.clear();
		ArrayList<String> items = new ArrayList<>();

		for (Cliente c : Orange.getInstancia().getClientes()) {
			actualizarEstadoCliente(c);
			if (tieneFacturasPendientes(c)) {
				clientesDeudores.add(c);
				items.add(c.getCodigo() + " - " + c.getNombre() + " " + c.getApellido() + " (" + c.getCedula() + ")");
			}
		}

		cbxClientes.setModel(new DefaultComboBoxModel<>(items.toArray(new String[0])));
		if (!clientesDeudores.isEmpty()) {
			cbxClientes.setSelectedIndex(0);
			cargarFacturasClienteSeleccionado();
		} else {
			modeloLista.clear();
			facturasPendientesActuales.clear();
			contratosDeFacturasActuales.clear();
			lblTotalPendiente.setText("Total pendiente: RD$ 0.00");
		}
	}

	private void cargarFacturasClienteSeleccionado() {
		modeloLista.clear();
		facturasPendientesActuales.clear();
		contratosDeFacturasActuales.clear();

		int idx = cbxClientes.getSelectedIndex();
		if (idx < 0 || idx >= clientesDeudores.size()) {
			lblTotalPendiente.setText("Total pendiente: RD$ 0.00");
			return;
		}

		Cliente c = clientesDeudores.get(idx);
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate hoy = LocalDate.now();
		float totalPendiente = 0.0f;

		if (c.getContratos() != null) {
			for (Contrato ct : c.getContratos()) {
				if (ct.getFacturas() != null) {
					for (Factura f : ct.getFacturas()) {
						if (!f.isPagada()) {
							facturasPendientesActuales.add(f);
							contratosDeFacturasActuales.add(ct);
							totalPendiente += f.getTotal();

							String estadoVenc = (f.getFecha() != null && f.getFecha().isBefore(hoy)) ? "VENCIDA" : "PENDIENTE";
							String fechaStr = (f.getFecha() != null) ? f.getFecha().format(formato) : "-";
							String planNombre = (ct.getPlan() != null) ? ct.getPlan().getNombre() : "Plan";

							modeloLista.addElement("Factura " + f.getCodigo()
									+ " | Contrato " + ct.getCodigo() + " (" + planNombre + ")"
									+ " | Vence: " + fechaStr
									+ " | " + estadoVenc
									+ " | Total: RD$ " + String.format(java.util.Locale.US, "%.2f", f.getTotal()));
						}
					}
				}
			}
		}

		lblTotalPendiente.setText("Total pendiente: RD$ " + String.format(java.util.Locale.US, "%.2f", totalPendiente));
		if (!modeloLista.isEmpty()) {
			listFacturas.setSelectedIndex(0);
		}
	}

	private void pagarFacturaSeleccionada() {
		int idxCliente = cbxClientes.getSelectedIndex();
		int idxFactura = listFacturas.getSelectedIndex();

		if (idxCliente < 0 || idxCliente >= clientesDeudores.size()) {
			JOptionPane.showMessageDialog(null, "Seleccione un cliente.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (idxFactura < 0 || idxFactura >= facturasPendientesActuales.size()) {
			JOptionPane.showMessageDialog(null, "Seleccione una factura pendiente de la lista.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}

		Cliente c = clientesDeudores.get(idxCliente);
		Factura f = facturasPendientesActuales.get(idxFactura);
		f.setPagada(true);
		actualizarEstadoCliente(c);
		Orange.getInstancia().guardarArchivo();

		JOptionPane.showMessageDialog(null, "Factura " + f.getCodigo() + " pagada correctamente.", "Pago registrado", JOptionPane.INFORMATION_MESSAGE);

		if (tieneFacturasPendientes(c)) {
			cargarFacturasClienteSeleccionado();
		} else {
			cargarClientesDeudores();
			if (!hayClientesPorPagar()) {
				dispose();
			}
		}
	}

	private void pagarTodasFacturasCliente() {
		int idxCliente = cbxClientes.getSelectedIndex();
		if (idxCliente < 0 || idxCliente >= clientesDeudores.size()) {
			JOptionPane.showMessageDialog(null, "Seleccione un cliente.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (facturasPendientesActuales.isEmpty()) {
			JOptionPane.showMessageDialog(null, "El cliente no tiene facturas pendientes.", "Información", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		Cliente c = clientesDeudores.get(idxCliente);
		int resp = JOptionPane.showConfirmDialog(
				null,
				"¿Desea pagar todas las facturas pendientes (" + facturasPendientesActuales.size() + ") de " + c.getNombre() + " " + c.getApellido() + "?",
				"Confirmar pago total",
				JOptionPane.YES_NO_OPTION
		);
		if (resp != JOptionPane.YES_OPTION) {
			return;
		}

		for (Factura f : facturasPendientesActuales) {
			f.setPagada(true);
		}
		actualizarEstadoCliente(c);
		Orange.getInstancia().guardarArchivo();

		JOptionPane.showMessageDialog(null, "Todas las facturas pendientes fueron pagadas correctamente.", "Pago registrado", JOptionPane.INFORMATION_MESSAGE);

		cargarClientesDeudores();
		if (!hayClientesPorPagar()) {
			dispose();
		}
	}
}