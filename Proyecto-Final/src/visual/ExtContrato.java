package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import logico.Cable;
import logico.Contrato;
import logico.InternetHogar;
import logico.Orange;
import logico.Servicio;
import logico.Telefono;

public class ExtContrato extends JDialog {

	private static final long serialVersionUID = 1153336315188609157L;
	private final JPanel contentPanel = new JPanel();
	private Contrato ct = null;
	private JLabel lblContrato;
	private JLabel lblPlan;
	private JLabel lblTel;
	private JLabel lblHogar;
	private JLabel lblCable;
	private JLabel lblEstado;
	private JLabel lblIng;
	private JLabel lblFinal;
	private JLabel lblNueva;
	private DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private JSpinner spnCambio;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	public static void main(String[] args) {
		try {
			ExtContrato dialog = new ExtContrato(null);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ExtContrato(Contrato aux) {
		ct = aux;
		setResizable(false);
		setTitle("Orange - Extender Contrato");
		setBounds(100, 100, 590, 445);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(590, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Extender Contrato");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("ampliacion de plazo");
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
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "contrato seleccionado", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelTop, BorderLayout.NORTH);

		JLabel lblNewLabel = new JLabel("Contrato:");
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelTop.add(lblNewLabel);

		lblContrato = new JLabel("-");
		lblContrato.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblContrato.setForeground(naranjaOrange);
		panelTop.add(lblContrato);

		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "detalles y extension", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("Plan:");
		lblNewLabel_1.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblNewLabel_1.setBounds(14, 16, 85, 24);
		panel.add(lblNewLabel_1);

		JLabel lblServicioDeTelefono = new JLabel("Servicio de Telefono:");
		lblServicioDeTelefono.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblServicioDeTelefono.setBounds(14, 48, 145, 24);
		panel.add(lblServicioDeTelefono);

		JLabel lblServicioDeHogar = new JLabel("Servicio de Hogar:");
		lblServicioDeHogar.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblServicioDeHogar.setBounds(14, 80, 145, 24);
		panel.add(lblServicioDeHogar);

		JLabel lblServicioDeCable = new JLabel("Servicio de Cable:");
		lblServicioDeCable.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblServicioDeCable.setBounds(14, 112, 145, 24);
		panel.add(lblServicioDeCable);

		JLabel lblFechaDeIngreso = new JLabel("Fecha de Ingreso:");
		lblFechaDeIngreso.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblFechaDeIngreso.setBounds(14, 148, 130, 24);
		panel.add(lblFechaDeIngreso);

		JLabel lblNuevaFecha = new JLabel("Nueva Fecha:");
		lblNuevaFecha.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblNuevaFecha.setBounds(14, 184, 100, 24);
		panel.add(lblNuevaFecha);

		lblPlan = new JLabel("-");
		lblPlan.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblPlan.setBounds(105, 16, 175, 24);
		panel.add(lblPlan);

		lblTel = new JLabel("-");
		lblTel.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblTel.setBounds(162, 48, 365, 24);
		panel.add(lblTel);

		lblHogar = new JLabel("-");
		lblHogar.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblHogar.setBounds(162, 80, 365, 24);
		panel.add(lblHogar);

		lblCable = new JLabel("-");
		lblCable.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblCable.setBounds(162, 112, 365, 24);
		panel.add(lblCable);

		lblIng = new JLabel("-");
		lblIng.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblIng.setBounds(148, 148, 105, 24);
		panel.add(lblIng);

		JLabel lblFechaDeFinalizacion = new JLabel("Fecha de Finalizacion:");
		lblFechaDeFinalizacion.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblFechaDeFinalizacion.setBounds(265, 148, 140, 24);
		panel.add(lblFechaDeFinalizacion);

		JLabel label_3 = new JLabel("Estado:");
		label_3.setFont(new Font("SansSerif", Font.BOLD, 12));
		label_3.setBounds(295, 16, 65, 24);
		panel.add(label_3);

		lblEstado = new JLabel("-");
		lblEstado.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblEstado.setBounds(365, 16, 120, 24);
		panel.add(lblEstado);

		lblFinal = new JLabel("-");
		lblFinal.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblFinal.setBounds(410, 148, 115, 24);
		panel.add(lblFinal);

		lblNueva = new JLabel("-");
		lblNueva.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblNueva.setForeground(naranjaOrange);
		lblNueva.setBounds(118, 184, 125, 24);
		panel.add(lblNueva);

		JLabel lblMesesExt = new JLabel("Meses a extender:");
		lblMesesExt.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblMesesExt.setBounds(265, 184, 120, 24);
		panel.add(lblMesesExt);

		spnCambio = new JSpinner();
		spnCambio.setFont(new Font("SansSerif", Font.PLAIN, 12));
		spnCambio.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				actualizarNuevaFecha();
			}
		});
		spnCambio.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
		spnCambio.setBounds(390, 185, 90, 24);
		panel.add(spnCambio);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton btnExt = new JButton("Extender");
		btnExt.setBackground(naranjaOrange);
		btnExt.setForeground(Color.WHITE);
		btnExt.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnExt.setFocusPainted(false);
		btnExt.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnExt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (ct == null) {
					dispose();
					return;
				}
				int meses = Integer.parseInt(spnCambio.getValue().toString());
				ct.setFechaFin(ct.getFechaFin().plusMonths(meses));
				Orange.getInstancia().guardarArchivo();
				JOptionPane.showMessageDialog(null, "Contrato extendido correctamente.", "INFORMACION", JOptionPane.INFORMATION_MESSAGE);
				dispose();
			}
		});
		btnExt.setActionCommand("OK");
		buttonPane.add(btnExt);
		getRootPane().setDefaultButton(btnExt);

		JButton btnSalir = new JButton("Salir");
		btnSalir.setBackground(oscuroBarra);
		btnSalir.setForeground(Color.WHITE);
		btnSalir.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnSalir.setFocusPainted(false);
		btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnSalir.setActionCommand("Cancel");
		buttonPane.add(btnSalir);

		llenarDatos();
	}

	private void actualizarNuevaFecha() {
		if (ct != null && ct.getFechaFin() != null && spnCambio != null && lblNueva != null) {
			int meses = Integer.parseInt(spnCambio.getValue().toString());
			lblNueva.setText(ct.getFechaFin().plusMonths(meses).format(formato));
		}
	}

	private void llenarDatos() {
		if (ct == null) {
			return;
		}
		
		lblContrato.setText(ct.getCodigo());
		if (ct.getPlan() != null) {
			lblPlan.setText(ct.getPlan().toString());
			if (ct.getPlan().getServicios() != null) {
				for (Servicio s : ct.getPlan().getServicios()) {
					if (s instanceof Telefono) {
						lblTel.setText(s.toString());
					} else if (s instanceof InternetHogar) {
						lblHogar.setText(s.toString());
					} else if (s instanceof Cable) {
						lblCable.setText(s.toString());
					}
				}
			}
		}
		lblEstado.setText(ct.verificarContrato() ? "ACTIVO" : "INACTIVO");
		if (ct.getFechaIng() != null) {
			lblIng.setText(ct.getFechaIng().format(formato));
		}
		if (ct.getFechaFin() != null) {
			lblFinal.setText(ct.getFechaFin().format(formato));
		}
		actualizarNuevaFecha();
	}
}