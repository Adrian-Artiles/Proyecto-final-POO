package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.NumberFormatter;

import logico.Cliente;
import logico.Comercial;
import logico.Contrato;
import logico.Empleado;
import logico.Factura;
import logico.Orange;
import logico.Plan;

public class RegVenta extends JDialog {

	private static final long serialVersionUID = -8843597517992131703L;
	private final JPanel contentPanel = new JPanel();
	private Empleado emp;
	private JComboBox<Object> cbxPlan;
	private JComboBox<Object> cbxCliente;
	private JSpinner spnMeses;
	private JFormattedTextField ftxtPrecio;
	private JFormattedTextField ftxtItbis;
	private JFormattedTextField ftxtTotal;
	private JTextArea txtDesc;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	public static void main(String[] args) {
		try {
			RegVenta dialog = new RegVenta(null);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public RegVenta(Empleado aux) {
		emp = aux;
		setResizable(false);
		setTitle("Orange - Registrar venta");
		setBounds(100, 100, 620, 495);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(620, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Ventas");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Emisión de contrato y facturas");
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
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Selección de venta", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelTop.setPreferredSize(new Dimension(580, 132));
		contentPanel.add(panelTop, BorderLayout.NORTH);
		panelTop.setLayout(null);

		JLabel lblCliente = new JLabel("Cliente:");
		lblCliente.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCliente.setBounds(16, 26, 85, 24);
		panelTop.add(lblCliente);

		cbxCliente = new JComboBox<>();
		cbxCliente.setBackground(Color.WHITE);
		cbxCliente.setFont(new Font("SansSerif", Font.PLAIN, 13));
		cbxCliente.setBounds(105, 26, 250, 25);
		panelTop.add(cbxCliente);

		JLabel lblPlan = new JLabel("Plan:");
		lblPlan.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblPlan.setBounds(16, 66, 85, 24);
		panelTop.add(lblPlan);

		cbxPlan = new JComboBox<>();
		cbxPlan.setBackground(Color.WHITE);
		cbxPlan.setFont(new Font("SansSerif", Font.PLAIN, 13));
		cbxPlan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarPlanSeleccionado();
			}
		});
		cbxPlan.setBounds(105, 66, 250, 25);
		panelTop.add(cbxPlan);

		JLabel lblMeses = new JLabel("Duración (meses):");
		lblMeses.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblMeses.setBounds(372, 26, 135, 24);
		panelTop.add(lblMeses);

		spnMeses = new JSpinner();
		spnMeses.setFont(new Font("SansSerif", Font.PLAIN, 13));
		spnMeses.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
		spnMeses.setBounds(510, 26, 65, 25);
		panelTop.add(spnMeses);

		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(Color.WHITE);
		panelCentro.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Detalle del plan y montos", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(null);

		txtDesc = new JTextArea();
		txtDesc.setEditable(false);
		txtDesc.setBackground(new Color(250, 250, 252));
		txtDesc.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtDesc.setLineWrap(true);
		txtDesc.setWrapStyleWord(true);
		txtDesc.setBorder(new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Descripción del plan", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 12), oscuroBarra));
		txtDesc.setBounds(14, 22, 330, 185);
		panelCentro.add(txtDesc);

		DecimalFormat formato = new DecimalFormat("#0.00");
		formato.setParseBigDecimal(true);
		NumberFormatter formatear = new NumberFormatter(formato);
		formatear.setValueClass(Float.class);
		formatear.setMinimum(0.0f);
		formatear.setAllowsInvalid(false);

		JLabel lblPrecio = new JLabel("Subtotal (RD$):");
		lblPrecio.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblPrecio.setBounds(362, 28, 115, 22);
		panelCentro.add(lblPrecio);

		ftxtPrecio = new JFormattedTextField(formatear);
		ftxtPrecio.setEditable(false);
		ftxtPrecio.setBackground(new Color(235, 237, 240));
		ftxtPrecio.setFont(new Font("SansSerif", Font.PLAIN, 13));
		ftxtPrecio.setValue(0.0f);
		ftxtPrecio.setBounds(480, 28, 95, 24);
		panelCentro.add(ftxtPrecio);

		JLabel lblItbis = new JLabel("ITBIS (18%):");
		lblItbis.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblItbis.setBounds(362, 66, 115, 22);
		panelCentro.add(lblItbis);

		ftxtItbis = new JFormattedTextField(formatear);
		ftxtItbis.setEditable(false);
		ftxtItbis.setBackground(new Color(235, 237, 240));
		ftxtItbis.setFont(new Font("SansSerif", Font.PLAIN, 13));
		ftxtItbis.setValue(0.0f);
		ftxtItbis.setBounds(480, 66, 95, 24);
		panelCentro.add(ftxtItbis);

		JLabel lblTotal = new JLabel("Total mensual:");
		lblTotal.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblTotal.setForeground(naranjaOrange);
		lblTotal.setBounds(362, 108, 115, 24);
		panelCentro.add(lblTotal);

		ftxtTotal = new JFormattedTextField(formatear);
		ftxtTotal.setEditable(false);
		ftxtTotal.setBackground(new Color(235, 237, 240));
		ftxtTotal.setForeground(naranjaOrange);
		ftxtTotal.setFont(new Font("SansSerif", Font.BOLD, 14));
		ftxtTotal.setValue(0.0f);
		ftxtTotal.setBounds(480, 108, 95, 26);
		panelCentro.add(ftxtTotal);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton btnConfirmar = new JButton("Confirmar venta");
		btnConfirmar.setBackground(naranjaOrange);
		btnConfirmar.setForeground(Color.WHITE);
		btnConfirmar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnConfirmar.setFocusPainted(false);
		btnConfirmar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnConfirmar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				realizarVenta();
			}
		});
		btnConfirmar.setActionCommand("OK");
		buttonPane.add(btnConfirmar);
		getRootPane().setDefaultButton(btnConfirmar);

		JButton btnCancelar = new JButton("Cancelar");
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

		cargarCombos();
	}

	private void cargarCombos() {
		ArrayList<Object> clientesItems = new ArrayList<>();
		clientesItems.add("<<SELECCIONE>>");
		for (Cliente c : Orange.getInstancia().getClientes()) {
			clientesItems.add(c);
		}
		cbxCliente.setModel(new DefaultComboBoxModel<>(clientesItems.toArray()));

		ArrayList<Object> planesItems = new ArrayList<>();
		planesItems.add("<<SELECCIONE>>");
		for (Plan p : Orange.getInstancia().getPlanes()) {
			planesItems.add(p);
		}
		cbxPlan.setModel(new DefaultComboBoxModel<>(planesItems.toArray()));
	}

	private void actualizarPlanSeleccionado() {
		if (cbxPlan.getSelectedIndex() > 0 && cbxPlan.getSelectedItem() instanceof Plan) {
			Plan p = (Plan) cbxPlan.getSelectedItem();
			txtDesc.setText(p.getDescripcion());
			float precio = p.getPrecio();
			float itbis = precio * Orange.ITBIS;
			float total = precio + itbis;
			ftxtPrecio.setValue(precio);
			ftxtItbis.setValue(itbis);
			ftxtTotal.setValue(total);
		} else {
			txtDesc.setText("");
			ftxtPrecio.setValue(0.0f);
			ftxtItbis.setValue(0.0f);
			ftxtTotal.setValue(0.0f);
		}
	}

	private void realizarVenta() {
		if (cbxCliente.getSelectedIndex() <= 0 || !(cbxCliente.getSelectedItem() instanceof Cliente)) {
			JOptionPane.showMessageDialog(null, "Seleccione un cliente.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if (cbxPlan.getSelectedIndex() <= 0 || !(cbxPlan.getSelectedItem() instanceof Plan)) {
			JOptionPane.showMessageDialog(null, "Seleccione un plan.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		Cliente cliente = (Cliente) cbxCliente.getSelectedItem();
		Plan plan = (Plan) cbxPlan.getSelectedItem();
		int meses = Integer.parseInt(spnMeses.getValue().toString());
		LocalDate hoy = LocalDate.now();
		LocalDate fin = hoy.plusMonths(meses);

		String codContrato = "CT-" + (Orange.generarCodCont < 10 ? "00" : Orange.generarCodCont < 100 ? "0" : "") + Orange.generarCodCont;
		ArrayList<Factura> facturasContrato = new ArrayList<>();

		for (int i = 0; i < meses; i++) {
			String codFact = "F-" + (Orange.generarCodFact < 10 ? "00" : Orange.generarCodFact < 100 ? "0" : "") + Orange.generarCodFact;
			Factura f = new Factura(codFact, plan, hoy.plusMonths(i), plan.getPrecio());
			facturasContrato.add(f);
			Orange.getInstancia().regFactura(f);
		}

		float totalMensual = plan.getPrecio() * (1.0f + Orange.ITBIS);
		Contrato ct = new Contrato(codContrato, cliente, hoy, fin, totalMensual, plan, facturasContrato);
		Orange.getInstancia().regContrato(ct);
		cliente.agregarContrato(ct);

		if (emp instanceof Comercial) {
			Comercial com = (Comercial) emp;
			com.setVentas(com.getVentas() + 1);
		}

		Orange.getInstancia().guardarArchivo();
		JOptionPane.showMessageDialog(null, "Venta registrada. Contrato " + codContrato + " generado con " + meses + " factura(s).", "Información", JOptionPane.INFORMATION_MESSAGE);
		dispose();
	}
}