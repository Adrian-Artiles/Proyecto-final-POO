package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.NumberFormatter;

import logico.Cable;
import logico.InternetHogar;
import logico.Orange;
import logico.Plan;
import logico.Servicio;
import logico.Telefono;
import logico.Validador;

public class RegServicio extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField txtCod;
	private JRadioButton rdbtnTel;
	private JRadioButton rdbtnHogar;
	private JRadioButton rdbtnCable;
	private JFormattedTextField ftxtPrecio;
	private JSpinner spinner1;
	private JSpinner spinner2;
	private JLabel lblExtra1;
	private JLabel lblExtra2;
	private JRadioButton rdbtnHD;
	private DefaultListModel<String> modeloLista;
	private JList<String> listServicios;
	private Servicio serv = null;
	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);
	private JButton btnDetallar;
	private JButton btnEliminar;
	private JButton btnCrear;
	private JButton btnCancelar;

	public static void main(String[] args) {
		try {
			RegServicio dialog = new RegServicio();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public RegServicio() {
		setResizable(false);
		setTitle("Orange - Registrar servicio");
		setBounds(100, 100, 560, 520);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(560, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Servicios");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Registro y consulta");
		lblSub.setForeground(new Color(255, 235, 215));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblSub, BorderLayout.EAST);
		contentPanel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				listServicios.clearSelection();
				btnDetallar.setEnabled(false);
			}
		});

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(10, 14, 6, 14));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 8));

		JPanel panelSuperior = new JPanel();
		panelSuperior.setBackground(fondoClaro);
		panelSuperior.setLayout(new BorderLayout(0, 8));
		panelSuperior.setPreferredSize(new Dimension(520, 255));
		contentPanel.add(panelSuperior, BorderLayout.NORTH);

		JPanel panelTipo = new JPanel();
		panelTipo.setBackground(Color.WHITE);
		panelTipo.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Tipo de servicio", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelSuperior.add(panelTipo, BorderLayout.NORTH);

		rdbtnTel = new JRadioButton("Teléfono");
		rdbtnTel.setBackground(Color.WHITE);
		rdbtnTel.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnTel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarDatos();
			}
		});
		rdbtnTel.setSelected(true);
		buttonGroup.add(rdbtnTel);
		panelTipo.add(rdbtnTel);

		rdbtnHogar = new JRadioButton("Hogar");
		rdbtnHogar.setBackground(Color.WHITE);
		rdbtnHogar.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnHogar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarDatos();
			}
		});
		buttonGroup.add(rdbtnHogar);
		panelTipo.add(rdbtnHogar);

		rdbtnCable = new JRadioButton("Cable");
		rdbtnCable.setBackground(Color.WHITE);
		rdbtnCable.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnCable.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarDatos();
			}
		});
		buttonGroup.add(rdbtnCable);
		panelTipo.add(rdbtnCable);

		JPanel panelDatos = new JPanel();
		panelDatos.setBackground(Color.WHITE);
		panelDatos.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Datos del servicio", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelSuperior.add(panelDatos, BorderLayout.CENTER);
		panelDatos.setLayout(null);

		JLabel lblCodigo = new JLabel("Código:");
		lblCodigo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCodigo.setBounds(16, 16, 203, 25);
		panelDatos.add(lblCodigo);

		JLabel lblPrecio = new JLabel("Precio (RD$):");
		lblPrecio.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblPrecio.setBounds(16, 48, 203, 25);
		panelDatos.add(lblPrecio);

		lblExtra1 = new JLabel("Minutos de llamada:");
		lblExtra1.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblExtra1.setBounds(16, 80, 203, 25);
		panelDatos.add(lblExtra1);

		lblExtra2 = new JLabel("Datos (en GB):");
		lblExtra2.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblExtra2.setBounds(16, 112, 203, 25);
		panelDatos.add(lblExtra2);

		txtCod = new JTextField();
		txtCod.setEditable(false);
		txtCod.setBackground(new Color(235, 237, 240));
		txtCod.setFont(new Font("SansSerif", Font.BOLD, 13));
		txtCod.setBounds(231, 16, 240, 25);
		panelDatos.add(txtCod);
		txtCod.setColumns(10);

		DecimalFormat formato = new DecimalFormat("#0.00");
		formato.setParseBigDecimal(true);

		NumberFormatter formatear = new NumberFormatter(formato);
		formatear.setValueClass(Float.class);
		formatear.setMinimum(0.0f);
		formatear.setAllowsInvalid(false);

		ftxtPrecio = new JFormattedTextField(formatear);
		ftxtPrecio.setFont(new Font("SansSerif", Font.PLAIN, 13));
		ftxtPrecio.setValue(0.0f);
		ftxtPrecio.setBounds(231, 48, 240, 25);
		panelDatos.add(ftxtPrecio);

		spinner1 = new JSpinner();
		spinner1.setFont(new Font("SansSerif", Font.PLAIN, 13));
		spinner1.setModel(new SpinnerNumberModel(0, 0, null, 1));
		spinner1.setBounds(231, 80, 240, 25);
		panelDatos.add(spinner1);

		spinner2 = new JSpinner();
		spinner2.setFont(new Font("SansSerif", Font.PLAIN, 13));
		spinner2.setModel(new SpinnerNumberModel(0, 0, null, 1));
		spinner2.setBounds(231, 112, 240, 25);
		panelDatos.add(spinner2);

		rdbtnHD = new JRadioButton("Incluir HD");
		rdbtnHD.setBackground(Color.WHITE);
		rdbtnHD.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnHD.setVisible(false);
		rdbtnHD.setBounds(231, 112, 150, 25);
		panelDatos.add(rdbtnHD);

		JPanel panelLista = new JPanel();
		panelLista.setBackground(Color.WHITE);
		panelLista.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Servicios registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelLista.setLayout(new BorderLayout());
		contentPanel.add(panelLista, BorderLayout.CENTER);

		modeloLista = new DefaultListModel<>();
		listServicios = new JList<>(modeloLista);
		listServicios.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index = listServicios.getSelectedIndex();
				btnDetallar.setEnabled(index > -1);
			}
		});
		listServicios.setFont(new Font("SansSerif", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(listServicios);
		panelLista.add(scrollPane, BorderLayout.CENTER);

		btnDetallar = new JButton("Detallar servicio");
		btnDetallar.setBackground(oscuroBarra);
		btnDetallar.setForeground(Color.WHITE);
		btnDetallar.setFont(new Font("SansSerif", Font.BOLD, 12));
		btnDetallar.setFocusPainted(false);
		btnDetallar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnDetallar.setEnabled(false);
		btnDetallar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int idx = listServicios.getSelectedIndex();
				if (idx >= 0 && idx < Orange.getInstancia().getServicios().size()) {
					serv = Orange.getInstancia().getServicios().get(idx);
					btnCancelar.setText("Cancelar");
					btnCrear.setText("Guardar cambios");
					btnEliminar.setVisible(true);
					modificarDatos(serv);
				}
			}
		});
		panelLista.add(btnDetallar, BorderLayout.SOUTH);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		btnCrear = new JButton("Crear");
		btnCrear.setBackground(naranjaOrange);
		btnCrear.setForeground(Color.WHITE);
		btnCrear.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCrear.setFocusPainted(false);
		btnCrear.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (!Validador.numeroFloatValido(ftxtPrecio.getValue().toString(), "Precio")) {
					return;
				}
				if (!Validador.numeroIntValido(spinner1.getValue().toString(), lblExtra1.getText().replace(":", ""))) {
					return;
				}
				if (!rdbtnCable.isSelected() && !Validador.numeroIntValido(spinner2.getValue().toString(), lblExtra2.getText().replace(":", ""))) {
					return;
				}

				float precio = Float.parseFloat(ftxtPrecio.getValue().toString());
				int val1 = Integer.parseInt(spinner1.getValue().toString());
				int val2 = Integer.parseInt(spinner2.getValue().toString());

				if (serv == null) {
					Servicio s = null;
					if (rdbtnTel.isSelected()) {
						s = new Telefono(txtCod.getText(), precio, val1, val2);
					} else if (rdbtnHogar.isSelected()) {
						s = new InternetHogar(txtCod.getText(), precio, val1, val2);
					} else {
						s = new Cable(txtCod.getText(), precio, val1, rdbtnHD.isSelected());
					}

					Orange.getInstancia().regServicio(s);
					JOptionPane.showMessageDialog(null, "Servicio registrado correctamente.", "Información", JOptionPane.INFORMATION_MESSAGE);
					actualizarCodigo();
				} else {
					serv.setPrecio(precio);
					if (serv instanceof Telefono) {
						((Telefono) serv).setMinutosLlamada(val1);
						((Telefono) serv).setDatos(val2);
					} else if (serv instanceof InternetHogar) {
						((InternetHogar) serv).setVelocidadSubida(val1);
						((InternetHogar) serv).setVelocidadBajada(val2);
					} else {
						((Cable) serv).setCantCanales(val1);
						((Cable) serv).setHd(rdbtnHD.isSelected());
					}

					Orange.getInstancia().guardarArchivo();
					JOptionPane.showMessageDialog(null, "Servicio modificado correctamente.", "Información", JOptionPane.INFORMATION_MESSAGE);
				}

				cargarListaServicios();
				limpiarCampos();
			}
		});

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBackground(new Color(180, 35, 35));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnEliminar.setFocusPainted(false);
		btnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (serv != null) {
					boolean enUso = false;
					for (Plan p : Orange.getInstancia().getPlanes()) {
						if (p.getServicios() != null) {
							for (Servicio s : p.getServicios()) {
								if (s.getCodigo().equals(serv.getCodigo())) {
									enUso = true;
									break;
								}
							}
						}
						if (enUso) {
							break;
						}
					}

					if (enUso) {
						JOptionPane.showMessageDialog(null, "No se puede eliminar un servicio asignado a un plan.", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}

					int resp = JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar el servicio " + serv.getCodigo() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
					if (resp == JOptionPane.YES_OPTION) {
						Orange.getInstancia().getServicios().remove(serv);
						Orange.getInstancia().guardarArchivo();
						JOptionPane.showMessageDialog(null, "Servicio eliminado correctamente.", "Información", JOptionPane.INFORMATION_MESSAGE);
						cargarListaServicios();
						limpiarCampos();
					}
				}
			}
		});
		btnEliminar.setVisible(false);
		buttonPane.add(btnEliminar);
		btnCrear.setActionCommand("OK");
		buttonPane.add(btnCrear);
		getRootPane().setDefaultButton(btnCrear);

		btnCancelar = new JButton("Salir");
		btnCancelar.setBackground(oscuroBarra);
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (serv != null) {
					limpiarCampos();
				} else {
					dispose();
				}
			}
		});
		btnCancelar.setActionCommand("Cancel");
		buttonPane.add(btnCancelar);

		actualizarCodigo();
		actualizarDatos();
		cargarListaServicios();
	}

	protected void modificarDatos(Servicio serv2) {
		rdbtnTel.setEnabled(false);
		rdbtnHogar.setEnabled(false);
		rdbtnCable.setEnabled(false);

		txtCod.setText(serv2.getCodigo());
		ftxtPrecio.setValue(serv2.getPrecio());

		if (serv2 instanceof Telefono) {
			rdbtnTel.setSelected(true);
			actualizarDatos();
			spinner1.setValue(((Telefono) serv2).getMinutosLlamada());
			spinner2.setValue(((Telefono) serv2).getDatos());
		} else if (serv2 instanceof InternetHogar) {
			rdbtnHogar.setSelected(true);
			actualizarDatos();
			spinner1.setValue(((InternetHogar) serv2).getVelocidadSubida());
			spinner2.setValue(((InternetHogar) serv2).getVelocidadBajada());
		} else {
			rdbtnCable.setSelected(true);
			actualizarDatos();
			spinner1.setValue(((Cable) serv2).getCantCanales());
			rdbtnHD.setSelected(((Cable) serv2).isHd());
		}
	}

	private void actualizarCodigo() {
		txtCod.setText("S-" + (Orange.generarCodServ < 10 ? "00" : Orange.generarCodServ < 100 ? "0" : "") + Orange.generarCodServ);
	}

	private void limpiarCampos() {
		serv = null;
		rdbtnTel.setEnabled(true);
		rdbtnHogar.setEnabled(true);
		rdbtnCable.setEnabled(true);
		btnCrear.setText("Crear");
		btnCancelar.setText("Salir");
		btnEliminar.setVisible(false);
		btnDetallar.setEnabled(false);
		listServicios.clearSelection();

		ftxtPrecio.setValue(0.0f);
		spinner1.setValue(0);
		spinner2.setValue(0);
		rdbtnHD.setSelected(false);
	}

	private void cargarListaServicios() {
		modeloLista.clear();
		for (Servicio s : Orange.getInstancia().getServicios()) {
			String tipo = "Servicio";
			String detalle = s.toString();
			if (s instanceof Telefono) {
				tipo = "Teléfono";
				Telefono tel = (Telefono) s;
				detalle = tel.getMinutosLlamada() + " min / " + tel.getDatos() + " GB (RD$ " + String.format(java.util.Locale.US, "%.2f", tel.getPrecio()) + ")";
			} else if (s instanceof InternetHogar) {
				tipo = "Internet Hogar";
				InternetHogar hog = (InternetHogar) s;
				detalle = hog.getVelocidadSubida() + "/" + hog.getVelocidadBajada() + " Mbps (RD$ " + String.format(java.util.Locale.US, "%.2f", hog.getPrecio()) + ")";
			} else if (s instanceof Cable) {
				tipo = "Cable";
				Cable cab = (Cable) s;
				detalle = cab.getCantCanales() + " canales" + (cab.isHd() ? " + HD" : "") + " (RD$ " + String.format(java.util.Locale.US, "%.2f", cab.getPrecio()) + ")";
			}

			StringBuilder planesUso = new StringBuilder();
			for (Plan p : Orange.getInstancia().getPlanes()) {
				if (p.getServicios() != null) {
					for (Servicio ps : p.getServicios()) {
						if (ps.getCodigo().equals(s.getCodigo())) {
							if (planesUso.length() > 0) {
								planesUso.append(", ");
							}
							planesUso.append(p.getCodigo()).append(" - ").append(p.getNombre());
							break;
						}
					}
				}
			}

			String usoTxt = (planesUso.length() > 0) ? " | Planes: [" + planesUso + "]" : " | Sin planes asignados";
			modeloLista.addElement(s.getCodigo() + " [" + tipo + "] - " + detalle + usoTxt);
		}
	}

	protected void actualizarDatos() {
		if (rdbtnTel.isSelected()) {
			lblExtra2.setVisible(true);
			spinner2.setVisible(true);
			rdbtnHD.setVisible(false);
			lblExtra1.setText("Minutos de llamada:");
			spinner1.setValue(0);
			lblExtra2.setText("Datos (en GB):");
			spinner2.setValue(0);
		} else if (rdbtnHogar.isSelected()) {
			lblExtra2.setVisible(true);
			spinner2.setVisible(true);
			rdbtnHD.setVisible(false);
			lblExtra1.setText("Velocidad de subida (Mbps):");
			spinner1.setValue(0);
			lblExtra2.setText("Velocidad de bajada (Mbps):");
			spinner2.setValue(0);
		} else {
			lblExtra1.setText("Cantidad de canales:");
			spinner1.setValue(0);
			rdbtnHD.setVisible(true);
			lblExtra2.setVisible(false);
			spinner2.setVisible(false);
		}
	}
}