package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import logico.Cliente;
import logico.Comercial;
import logico.Contrato;
import logico.Empleado;
import logico.Factura;
import logico.Orange;
import logico.Plan;
import logico.Validador;

public class RegVenta extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtCod;
	private JTextField txtFInicio;
	private JTextField txtFFinal;
	private JTextField txtMensual;
	private JTextField txtTotal;
	private JSpinner spnPlazo;
	private Empleado emp = null;
	private Cliente cl = null;
	private Plan pl = null;
	private DateTimeFormatter formato;
	private JButton btnGen;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);
	private JButton btnContrato;
	private JTextField txtCed;
	private JTextField txtPCod;
	private JLabel lblCliente;
	private JButton btnBuscar1;
	private JLabel lblPlan;
	private JButton btnBuscar2;
	private JTextArea txtDesc;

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
		setForeground(SystemColor.desktop);
		emp = aux;
		setResizable(false);
		setTitle("Orange - Contratar un Plan");
		setBounds(100, 100, 671, 630);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(660, 64));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Realizar Venta");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Contratos y facturas");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(10, 14, 6, 14));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 10));

		JPanel panelSeleccion = new JPanel();
		panelSeleccion.setBackground(Color.WHITE);
		panelSeleccion.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Cliente y plan", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelSeleccion, BorderLayout.NORTH);
		panelSeleccion.setLayout(new GridLayout(4, 3, 10, 8));

		JLabel lblBuscar1 = new JLabel("Buscar Cliente (Cédula):");
		lblBuscar1.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelSeleccion.add(lblBuscar1);

		txtCed = new JTextField();
		panelSeleccion.add(txtCed);
		txtCed.setColumns(10);

		btnBuscar1 = new JButton("Buscar");
		btnBuscar1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String ced = txtCed.getText().trim();

				if (ced.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Digite una cédula para buscar, por favor", "ERROR", JOptionPane.ERROR_MESSAGE);
					return;
				}

				if ((cl = Orange.getInstancia().buscarClienteByCedula(ced)) != null) {
					lblCliente.setText(cl.toString());
					btnContrato.setEnabled(true);
					txtPCod.setEnabled(true);
					btnBuscar2.setEnabled(true);
					pl = null;
					lblPlan.setText("-");
					txtDesc.setText("");
					resetearContrato();
				} else {
					lblCliente.setText("-");
					btnContrato.setEnabled(false);
					txtPCod.setEnabled(false);
					btnBuscar2.setEnabled(false);
					pl = null;
					lblPlan.setText("-");
					txtDesc.setText("");
					resetearContrato();
					JOptionPane.showMessageDialog(null, "No se encontró ningún cliente con esa cédula", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		panelSeleccion.add(btnBuscar1);

		JLabel lblNewLabel = new JLabel("Cliente:");
		panelSeleccion.add(lblNewLabel);

		lblCliente = new JLabel("-");
		panelSeleccion.add(lblCliente);

		JLabel noexiste = new JLabel("");
		panelSeleccion.add(noexiste);

		JLabel lblBuscar2 = new JLabel("Buscar Plan (Código):");
		lblBuscar2.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelSeleccion.add(lblBuscar2);

		txtPCod = new JTextField();
		txtPCod.setEnabled(false);
		panelSeleccion.add(txtPCod);
		txtPCod.setColumns(10);

		btnBuscar2 = new JButton("Buscar");
		btnBuscar2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String cod = txtPCod.getText().trim();
				if (cod.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Digite un código de plan para buscar", "ERROR", JOptionPane.ERROR_MESSAGE);
					return;
				}

				if ((pl = Orange.getInstancia().buscarPlanByCodigo(cod)) == null) {
					lblPlan.setText("-");
					txtDesc.setText("");
					resetearContrato();
					JOptionPane.showMessageDialog(null, "No existe un Plan con ese código", "ERROR", JOptionPane.ERROR_MESSAGE);
					return;
				} else if (cl.planContratado(pl)) {
					pl = null;
					lblPlan.setText("-");
					txtDesc.setText("");
					resetearContrato();
					JOptionPane.showMessageDialog(null, "El cliente ya cuenta con este plan contratado", "ERROR", JOptionPane.ERROR_MESSAGE);
					return;
				}

				txtDesc.setText(pl.getDescripcion());
				lblPlan.setText(pl.getNombre());
				spnPlazo.setEnabled(true);
				btnGen.setEnabled(true);
				calcularPrecio();
			}
		});
		btnBuscar2.setEnabled(false);
		panelSeleccion.add(btnBuscar2);

		JLabel lblNewLabel_2 = new JLabel("Plan:");
		panelSeleccion.add(lblNewLabel_2);

		lblPlan = new JLabel("-");
		panelSeleccion.add(lblPlan);

		JPanel panelContrato = new JPanel();
		panelContrato.setBackground(Color.WHITE);
		panelContrato.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Datos del contrato", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelContrato, BorderLayout.CENTER);
		panelContrato.setLayout(null);

		JLabel lblCodigo = new JLabel("Código:");
		lblCodigo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCodigo.setBounds(17, 25, 130, 28);
		panelContrato.add(lblCodigo);

		JLabel lblPlazo = new JLabel("Plazo (meses):");
		lblPlazo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblPlazo.setBounds(17, 67, 130, 28);
		panelContrato.add(lblPlazo);

		JLabel lblDesde = new JLabel("Desde:");
		lblDesde.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblDesde.setBounds(281, 67, 55, 28);
		panelContrato.add(lblDesde);

		JLabel lblHasta = new JLabel("Hasta:");
		lblHasta.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblHasta.setBounds(456, 67, 50, 28);
		panelContrato.add(lblHasta);

		JLabel lblCuotaMensual = new JLabel("Factura mensual:");
		lblCuotaMensual.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCuotaMensual.setBounds(17, 111, 130, 28);
		panelContrato.add(lblCuotaMensual);

		txtCod = new JTextField();
		txtCod.setText("CT-" + (Orange.generarCodCont < 10 ? "00" : Orange.generarCodCont < 100 ? "0" : "") + Orange.generarCodCont);
		txtCod.setEditable(false);
		txtCod.setBackground(new Color(235, 237, 240));
		txtCod.setFont(new Font("SansSerif", Font.BOLD, 13));
		txtCod.setBounds(151, 25, 116, 28);
		panelContrato.add(txtCod);
		txtCod.setColumns(10);

		spnPlazo = new JSpinner();
		spnPlazo.setFont(new Font("SansSerif", Font.PLAIN, 13));
		spnPlazo.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent arg0) {
				calcularPrecio();
			}
		});
		spnPlazo.setEnabled(false);
		spnPlazo.setModel(new SpinnerNumberModel(1, 1, null, 1));
		spnPlazo.setBounds(151, 67, 116, 28);
		panelContrato.add(spnPlazo);

		txtFInicio = new JTextField();
		txtFInicio.setEditable(false);
		txtFInicio.setBackground(new Color(235, 237, 240));
		txtFInicio.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtFInicio.setBounds(336, 67, 108, 28);
		panelContrato.add(txtFInicio);
		txtFInicio.setColumns(10);

		txtFFinal = new JTextField();
		txtFFinal.setEditable(false);
		txtFFinal.setBackground(new Color(235, 237, 240));
		txtFFinal.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtFFinal.setBounds(506, 67, 108, 28);
		panelContrato.add(txtFFinal);
		txtFFinal.setColumns(10);

		JLabel lblPrecioTotal = new JLabel("Precio total (RD$):");
		lblPrecioTotal.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblPrecioTotal.setBounds(17, 155, 130, 28);
		panelContrato.add(lblPrecioTotal);

		txtMensual = new JTextField();
		txtMensual.setText("0.00");
		txtMensual.setEditable(false);
		txtMensual.setBackground(new Color(235, 237, 240));
		txtMensual.setFont(new Font("SansSerif", Font.BOLD, 13));
		txtMensual.setColumns(10);
		txtMensual.setBounds(151, 111, 116, 28);
		panelContrato.add(txtMensual);

		txtTotal = new JTextField();
		txtTotal.setEditable(false);
		txtTotal.setText("0.00");
		txtTotal.setBackground(new Color(235, 237, 240));
		txtTotal.setForeground(naranjaOrange);
		txtTotal.setFont(new Font("SansSerif", Font.BOLD, 15));
		txtTotal.setColumns(10);
		txtTotal.setBounds(151, 155, 116, 32);
		panelContrato.add(txtTotal);

		JLabel lblDescripcin = new JLabel("Descripción:");
		lblDescripcin.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblDescripcin.setBounds(17, 196, 130, 28);
		panelContrato.add(lblDescripcin);

		txtDesc = new JTextArea();
		txtDesc.setForeground(Color.BLACK);
		txtDesc.setBackground(UIManager.getColor("Button.background"));
		txtDesc.setRows(3);
		txtDesc.setEditable(false);
		txtDesc.setLineWrap(true);
		txtDesc.setWrapStyleWord(true);
		txtDesc.setBounds(17, 231, 597, 58);
		panelContrato.add(txtDesc);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		btnGen = new JButton("Generar contrato y facturas");
		btnGen.setBackground(naranjaOrange);
		btnGen.setForeground(Color.WHITE);
		btnGen.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnGen.setFocusPainted(false);
		btnGen.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnGen.setEnabled(false);
		btnGen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					spnPlazo.commitEdit();
				} catch (ParseException ex) {
					// Si el texto no es válido, Validador lo manejará
				}
				calcularPrecio();

				if (!validarVenta()) {
					return;
				}

				LocalDate fechaInicio = LocalDate.parse(txtFInicio.getText(), formato);
				LocalDate fechaFin = LocalDate.parse(txtFFinal.getText(), formato);
				float cuotaMensual = Float.parseFloat(txtMensual.getText());

				Contrato nuevo = new Contrato(txtCod.getText(), cl, fechaInicio, fechaFin, cuotaMensual, pl, genFact());

				cl.agregarContrato(nuevo);
				cl.setDeudor(!cl.clientePago());

				if (emp instanceof Comercial) {
					((Comercial) emp).setVentas(((Comercial) emp).getVentas() + 1);
				}

				Orange.getInstancia().regContrato(nuevo);

				JOptionPane.showMessageDialog(null, "Contrato y facturas generados con éxito.", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
				limpiarCampos();
			}
		});

		btnContrato = new JButton("Listar Contratos");
		btnContrato.setEnabled(false);
		btnContrato.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (cl != null) {
					ListContratos lc = new ListContratos(cl, emp);
					lc.setModal(true);
					lc.setVisible(true);
				}
			}
		});
		buttonPane.add(btnContrato);
		btnGen.setActionCommand("OK");
		buttonPane.add(btnGen);
		getRootPane().setDefaultButton(btnGen);

		JButton cancelButton = new JButton("Cancelar");
		cancelButton.setBackground(oscuroBarra);
		cancelButton.setForeground(Color.WHITE);
		cancelButton.setFont(new Font("SansSerif", Font.BOLD, 13));
		cancelButton.setFocusPainted(false);
		cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		cancelButton.setActionCommand("Cancel");
		buttonPane.add(cancelButton);

		llenarCampos();
	}

	private boolean validarVenta() {
		if (cl == null) {
			JOptionPane.showMessageDialog(null, "Debes buscar un cliente primero", "ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (pl == null) {
			JOptionPane.showMessageDialog(null, "Debe buscar un plan primero", "ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (!Validador.numeroIntValido(spnPlazo.getValue().toString(), "Plazo")) {
			return false;
		}
		int meses = Integer.parseInt(spnPlazo.getValue().toString());
		if (meses <= 0) {
			JOptionPane.showMessageDialog(null, "El plazo debe ser al menos de 1 mes", "ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private void resetearContrato() {
		spnPlazo.setEnabled(false);
		spnPlazo.setValue(1);
		btnGen.setEnabled(false);
		txtMensual.setText("0.00");
		txtTotal.setText("0.00");
		txtFFinal.setText(LocalDate.now().plusMonths(1).format(formato));
	}

	protected void limpiarCampos() {
		cl = null;
		pl = null;
		lblCliente.setText("-");
		lblPlan.setText("-");
		txtCed.setText("");
		txtPCod.setText("");
		txtPCod.setEnabled(false);
		btnBuscar2.setEnabled(false);
		btnContrato.setEnabled(false);
		spnPlazo.setValue(1);
		spnPlazo.setEnabled(false);
		btnGen.setEnabled(false);
		txtFInicio.setText(LocalDate.now().format(formato));
		txtFFinal.setText(LocalDate.now().plusMonths(1).format(formato));
		txtMensual.setText("0.00");
		txtTotal.setText("0.00");
		txtDesc.setText("");
		txtCod.setText("CT-" + (Orange.generarCodCont < 10 ? "00" : Orange.generarCodCont < 100 ? "0" : "") + Orange.generarCodCont);
	}

	protected ArrayList<Factura> genFact() {
		ArrayList<Factura> f = new ArrayList<>();
		int lim = Integer.parseInt(spnPlazo.getValue().toString());
		LocalDate base = LocalDate.parse(txtFInicio.getText(), formato);

		for (int i = 0; i < lim; i++) {
			Factura nueva = new Factura(
					"FT-" + (Orange.generarCodFact < 10 ? "00" : Orange.generarCodFact < 100 ? "0" : "") + Orange.generarCodFact,
					pl,
					base.plusMonths(i + 1),
					pl.getPrecio()
			);

			f.add(nueva);
			Orange.getInstancia().regFactura(nueva);
		}

		return f;
	}

	protected void calcularPrecio() {
		if (pl == null) {
			return;
		}

		float precio = pl.getPrecio();
		float impuesto = precio * Orange.ITBIS;
		int meses = Integer.parseInt(spnPlazo.getValue().toString());
		LocalDate base = LocalDate.parse(txtFInicio.getText(), formato);

		txtMensual.setText(String.format(Locale.US, "%.2f", precio + impuesto));
		txtTotal.setText(String.format(Locale.US, "%.2f", (precio + impuesto) * meses));
		txtFFinal.setText(base.plusMonths(meses).format(formato));
	}

	private void llenarCampos() {
		LocalDate hoy = LocalDate.now();
		txtFInicio.setText(hoy.format(formato));
		txtFFinal.setText(hoy.plusMonths(Integer.parseInt(spnPlazo.getValue().toString())).format(formato));
	}
}