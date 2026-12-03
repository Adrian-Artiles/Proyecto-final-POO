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
import java.text.DecimalFormat;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.NumberFormatter;

import logico.Administrador;
import logico.Comercial;
import logico.Empleado;
import logico.Orange;
import logico.Validador;
import javax.swing.JFormattedTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegEmpleado extends JDialog {

	private static final long serialVersionUID = 3091369970725956372L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtUser;
	private JPasswordField txtPass;
	private JPasswordField txtPassC;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();
	private JTextField txtCodigo;
	private JTextField txtCedula;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtTelefono;
	private JTextField txtDireccion;
	private JTextField txtCorreo;
	private JLabel lblExtra1;
	private JLabel lblExtra2;
	private JRadioButton rdbtnComercial;
	private JRadioButton rdbtnAdmin;
	private JRadioButton rdbtnMasculino;
	private JRadioButton rdbtnFemenino;
	private DefaultListModel<Empleado> modeloLista;
	private JList<Empleado> listEmpleados;
	private Empleado e = null;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);
	private JFormattedTextField ftxtSalario;
	private JComboBox<String> cbxDepartamento;
	private JFormattedTextField ftxtComision;
	private JButton btnDetallar;
	private JButton btnEliminar;
	private JButton btnCrear;
	private JButton btnCancel;

	public static void main(String[] args) {
		try {
			RegEmpleado dialog = new RegEmpleado();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public RegEmpleado(Empleado aux)
	{
		this();

		if (!aux.getCodigo().equals("A-0"))
		{
			e = aux;
			setTitle("Modificar usuario");
			btnCancel.setText("Cancelar");
			btnCrear.setText("Guardar cambios");
			btnEliminar.setVisible(true);
			modificarDatos(e);
		}
		else
		{
			JOptionPane.showMessageDialog(null, "No se puede modificar al administrador principal", "ERROR", JOptionPane.ERROR_MESSAGE);
		}

	}

	public RegEmpleado() {
		setResizable(false);
		setTitle(e != null ? "Modificar usuario" : "Registrar usuario");
		setBounds(100, 100, 640, 795);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		DecimalFormat formato = new DecimalFormat("#0.00");
		formato.setParseBigDecimal(true);

		NumberFormatter formatear = new NumberFormatter(formato);
		formatear.setValueClass(Float.class);
		formatear.setMinimum(0.0f);
		formatear.setAllowsInvalid(false);

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(640, 64));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblHeaderTitulo = new JLabel("Orange - Gestión de personal");
		lblHeaderTitulo.setForeground(Color.WHITE);
		lblHeaderTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblHeaderTitulo, BorderLayout.WEST);

		JLabel lblHeaderSub = new JLabel(e != null ? "Edición" : "Registro");
		lblHeaderSub.setForeground(new Color(255, 235, 215));
		lblHeaderSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
		lblHeaderSub.setHorizontalAlignment(SwingConstants.RIGHT);
		panelHeader.add(lblHeaderSub, BorderLayout.EAST);
		contentPanel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				listEmpleados.clearSelection();
				btnDetallar.setEnabled(false);
			}
		});

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(10, 14, 6, 14));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 8));

		JPanel panelTop = new JPanel();
		panelTop.setBackground(Color.WHITE);
		panelTop.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Acceso y rol", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		contentPanel.add(panelTop, BorderLayout.NORTH);
		panelTop.setLayout(new GridLayout(0, 3, 8, 8));

		JLabel lblTipo = new JLabel("Tipo:");
		lblTipo.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelTop.add(lblTipo);

		rdbtnComercial = new JRadioButton("Comercial");
		rdbtnComercial.setBackground(Color.WHITE);
		buttonGroup.add(rdbtnComercial);
		rdbtnComercial.setSelected(true);
		rdbtnComercial.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panelTop.add(rdbtnComercial);

		rdbtnAdmin = new JRadioButton("Administrador");
		rdbtnAdmin.setBackground(Color.WHITE);
		buttonGroup.add(rdbtnAdmin);
		rdbtnAdmin.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panelTop.add(rdbtnAdmin);

		JLabel lblUsuario = new JLabel("Nombre de usuario:");
		lblUsuario.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelTop.add(lblUsuario);

		txtUser = new JTextField();
		txtUser.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtUser.setColumns(10);
		panelTop.add(txtUser);

		panelTop.add(new JLabel(""));

		JLabel lblClave = new JLabel("Contrase\u00F1a:");
		lblClave.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelTop.add(lblClave);

		txtPass = new JPasswordField();
		txtPass.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panelTop.add(txtPass);

		panelTop.add(new JLabel(""));

		JLabel lblConfirmarClave = new JLabel("Confirmar contrase\u00F1a:");
		lblConfirmarClave.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelTop.add(lblConfirmarClave);

		txtPassC = new JPasswordField();
		txtPassC.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panelTop.add(txtPassC);

		panelTop.add(new JLabel(""));

		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(fondoClaro);
		panelCentro.setLayout(new BorderLayout(0, 8));
		contentPanel.add(panelCentro, BorderLayout.CENTER);

		JPanel panelDatos = new JPanel();
		panelDatos.setBackground(Color.WHITE);
		panelDatos.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Datos personales", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelDatos.setPreferredSize(new Dimension(580, 380));
		panelCentro.add(panelDatos, BorderLayout.NORTH);
		panelDatos.setLayout(null);

		JLabel lblSexo = new JLabel("Sexo:");
		lblSexo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblSexo.setBounds(16, 22, 130, 24);
		panelDatos.add(lblSexo);

		rdbtnMasculino = new JRadioButton("Masculino");
		rdbtnMasculino.setBackground(Color.WHITE);
		buttonGroup_1.add(rdbtnMasculino);
		rdbtnMasculino.setSelected(true);
		rdbtnMasculino.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnMasculino.setBounds(155, 22, 110, 24);
		panelDatos.add(rdbtnMasculino);

		rdbtnFemenino = new JRadioButton("Femenino");
		rdbtnFemenino.setBackground(Color.WHITE);
		buttonGroup_1.add(rdbtnFemenino);
		rdbtnFemenino.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnFemenino.setBounds(275, 22, 110, 24);
		panelDatos.add(rdbtnFemenino);

		JLabel lblCodigo = new JLabel("C\u00F3digo:");
		lblCodigo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCodigo.setBounds(16, 54, 130, 24);
		panelDatos.add(lblCodigo);

		txtCodigo = new JTextField();
		txtCodigo.setEditable(false);
		txtCodigo.setBackground(new Color(235, 237, 240));
		txtCodigo.setFont(new Font("SansSerif", Font.BOLD, 13));
		txtCodigo.setBounds(155, 54, 270, 24);
		panelDatos.add(txtCodigo);

		JLabel lblCedula = new JLabel("C\u00E9dula:");
		lblCedula.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCedula.setBounds(16, 86, 130, 24);
		panelDatos.add(lblCedula);

		txtCedula = new JTextField();
		txtCedula.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtCedula.setBounds(155, 86, 270, 24);
		panelDatos.add(txtCedula);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblNombre.setBounds(16, 118, 130, 24);
		panelDatos.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtNombre.setBounds(155, 118, 270, 24);
		panelDatos.add(txtNombre);

		JLabel lblApellidos = new JLabel("Apellidos:");
		lblApellidos.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblApellidos.setBounds(16, 150, 130, 24);
		panelDatos.add(lblApellidos);

		txtApellido = new JTextField();
		txtApellido.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtApellido.setBounds(155, 150, 270, 24);
		panelDatos.add(txtApellido);

		JLabel lblTelefono = new JLabel("Tel\u00E9fono:");
		lblTelefono.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblTelefono.setBounds(16, 182, 130, 24);
		panelDatos.add(lblTelefono);

		txtTelefono = new JTextField();
		txtTelefono.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtTelefono.setBounds(155, 182, 270, 24);
		panelDatos.add(txtTelefono);

		JLabel lblDireccion = new JLabel("Direcci\u00F3n:");
		lblDireccion.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblDireccion.setBounds(16, 214, 130, 24);
		panelDatos.add(lblDireccion);

		txtDireccion = new JTextField();
		txtDireccion.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtDireccion.setBounds(155, 214, 270, 24);
		panelDatos.add(txtDireccion);

		JLabel lblCorreo = new JLabel("Correo:");
		lblCorreo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCorreo.setBounds(16, 246, 130, 24);
		panelDatos.add(lblCorreo);

		txtCorreo = new JTextField();
		txtCorreo.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtCorreo.setBounds(155, 246, 270, 24);
		panelDatos.add(txtCorreo);

		JLabel lblSalario = new JLabel("Salario base:");
		lblSalario.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblSalario.setBounds(16, 278, 130, 24);
		panelDatos.add(lblSalario);

		lblExtra1 = new JLabel("Departamento:");
		lblExtra1.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblExtra1.setBounds(16, 310, 130, 24);
		panelDatos.add(lblExtra1);

		lblExtra2 = new JLabel("Comisi\u00F3n:");
		lblExtra2.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblExtra2.setBounds(16, 342, 130, 24);
		panelDatos.add(lblExtra2);

		ftxtSalario = new JFormattedTextField(formatear);
		ftxtSalario.setFont(new Font("SansSerif", Font.PLAIN, 13));
		ftxtSalario.setValue(0.0f);
		ftxtSalario.setBounds(155, 279, 270, 24);
		panelDatos.add(ftxtSalario);

		cbxDepartamento = new JComboBox<String>();
		cbxDepartamento.setBackground(Color.WHITE);
		cbxDepartamento.setFont(new Font("SansSerif", Font.BOLD, 13));
		cbxDepartamento.setModel(new DefaultComboBoxModel<String>(new String[] {"Gerencia General", "Tecnología y Sistemas (TI)", "Administración y Finanzas", "Recursos Humanos", "Planificación y Control"}));
		cbxDepartamento.setEnabled(false);
		cbxDepartamento.setBounds(155, 311, 270, 24);
		panelDatos.add(cbxDepartamento);

		ftxtComision = new JFormattedTextField(formatear);
		ftxtComision.setFont(new Font("SansSerif", Font.PLAIN, 13));
		ftxtComision.setValue(0.0f);
		ftxtComision.setBounds(155, 343, 270, 24);
		panelDatos.add(ftxtComision);

		JPanel panelLista = new JPanel();
		panelLista.setBackground(Color.WHITE);
		panelLista.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Empleados registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelLista.setLayout(new BorderLayout());
		panelCentro.add(panelLista, BorderLayout.CENTER);

		modeloLista = new DefaultListModel<>();
		listEmpleados = new JList<>(modeloLista);
		listEmpleados.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				int index = listEmpleados.getSelectedIndex();
				btnDetallar.setEnabled(index > -1);
			}
		});
		listEmpleados.setFont(new Font("SansSerif", Font.PLAIN, 13));
		JScrollPane scrollPane = new JScrollPane(listEmpleados);
		panelLista.add(scrollPane, BorderLayout.CENTER);

		btnDetallar = new JButton("Detallar empleado");
		btnDetallar.setBackground(oscuroBarra);
		btnDetallar.setForeground(Color.WHITE);
		btnDetallar.setFont(new Font("SansSerif", Font.BOLD, 12));
		btnDetallar.setFocusPainted(false);
		btnDetallar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnDetallar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				e = listEmpleados.getSelectedValue();
				if(!e.getCodigo().equals("A-0")) 
				{
					btnCancel.setText("Cancelar");
					btnCrear.setText("Guardar cambios");
					btnEliminar.setVisible(true);

					modificarDatos(e);
				}
				else 
				{
					JOptionPane.showMessageDialog(null, "No se puede modificar al administrador principal", "ERROR", JOptionPane.ERROR_MESSAGE);
					e = null;
				}

			}
		});
		btnDetallar.setEnabled(false);
		panelLista.add(btnDetallar, BorderLayout.SOUTH);

		rdbtnComercial.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				actualizarCamposRol();
			}
		});

		rdbtnAdmin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				actualizarCamposRol();
			}
		});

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
				String usuario = txtUser.getText().trim();
				String pass = new String(txtPass.getPassword());
				String passC = new String(txtPassC.getPassword());

				if((e == null || !usuario.equalsIgnoreCase(e.getUserName())) ? Validador.validar(usuario, pass, passC) && validarFormularioEmpleado() : (Validador.passCorrect(pass) && pass.equals(passC)) && validarFormularioEmpleado()) 
				{
					char sexo = rdbtnMasculino.isSelected() ? 'M' : 'F';
					String codigo = txtCodigo.getText();
					String cedula = txtCedula.getText().trim();
					String nombre = txtNombre.getText().trim();
					String apellido = txtApellido.getText().trim();
					String telefono = txtTelefono.getText().trim();
					String direccion = txtDireccion.getText().trim();
					String correo = txtCorreo.getText().trim();
					float salarioBase = Float.parseFloat(ftxtSalario.getValue().toString());

					if(e == null) 
					{
						Empleado nuevo = null;
						if (rdbtnComercial.isSelected()) {
							float comision = Float.parseFloat(ftxtComision.getValue().toString());
							nuevo = new Comercial(codigo, cedula, nombre, apellido, telefono, direccion, correo, usuario, pass, sexo, salarioBase, LocalDate.now(), comision);
						} else {
							String departamento = cbxDepartamento.getSelectedItem().toString();
							nuevo = new Administrador(codigo, cedula, nombre, apellido, telefono, direccion, correo, usuario, pass, sexo, salarioBase, LocalDate.now(), departamento);
						}


						Orange.getInstancia().regEmpleado(nuevo);
						JOptionPane.showMessageDialog(null, "Empleado registrado correctamente", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
						cargarListaEmpleados();
						limpiarCampos();
					}
					else 
					{
						e.setUserName(usuario);
						e.setClave(pass);
						e.setSexo(sexo);
						e.setNombre(nombre);
						e.setApellido(apellido);
						e.setTelefono(telefono);
						e.setDireccion(direccion);
						e.setCorreo(correo);
						e.setSalarioBase(salarioBase);

						if (e instanceof Comercial) 
						{
							((Comercial) e).setComision(Float.parseFloat(ftxtComision.getValue().toString()));
						} 
						else 
						{
							((Administrador) e).setDepartamento(cbxDepartamento.getSelectedItem().toString());
						}

						Orange.getInstancia().guardarArchivo();
						JOptionPane.showMessageDialog(null, "Empleado modificado correctamente", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
						cargarListaEmpleados();
						limpiarCampos();
					}

				}
			}
		});

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBackground(new Color(180, 35, 35));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnEliminar.setFocusPainted(false);
		btnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent en) {
				if(e != null) 
				{
					if (e.getCodigo().equals("A-0")) 
					{
						JOptionPane.showMessageDialog(null, "No se puede eliminar el administrador principal", "ERROR", JOptionPane.ERROR_MESSAGE);
						return;
					}

					int resp = JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar a " + e.getNombre() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
					if (resp == JOptionPane.YES_OPTION) 
					{
						Orange.getInstancia().getEmpleados().remove(e);
						Orange.getInstancia().getUsuarios().remove(e);
						Orange.getInstancia().guardarArchivo();
						JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
						cargarListaEmpleados();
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

		btnCancel = new JButton("Salir");
		btnCancel.setBackground(oscuroBarra);
		btnCancel.setForeground(Color.WHITE);
		btnCancel.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCancel.setFocusPainted(false);
		btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(e != null) 
				{
					limpiarCampos();
				}
				else 
				{
					dispose();
				}
			}
		});
		btnCancel.setActionCommand("Cancel");
		buttonPane.add(btnCancel);

		actualizarCamposRol();
		cargarListaEmpleados();
	}

	protected void modificarDatos(Empleado e2)
	{
		txtUser.setText(e2.getUserName());
		txtPass.setText(e2.getClave());
		txtPassC.setText(e2.getClave());
		if(e2.getSexo() == 'M') 
		{
			rdbtnMasculino.setSelected(true);
		}
		else 
		{
			rdbtnFemenino.setSelected(true);
		}
		txtCodigo.setText(e2.getCodigo());
		txtCedula.setText(e2.getCedula());
		txtCedula.setEnabled(false);
		txtNombre.setText(e2.getNombre());
		txtApellido.setText(e2.getApellido());
		txtTelefono.setText(e2.getTelefono());
		txtDireccion.setText(e2.getDireccion());
		txtCorreo.setText(e2.getCorreo());
		ftxtSalario.setValue(e2.getSalarioBase());
		rdbtnAdmin.setEnabled(false);
		rdbtnComercial.setEnabled(false);

		if(e2 instanceof Administrador) 
		{
			rdbtnAdmin.setSelected(true);
			cbxDepartamento.setSelectedItem(((Administrador) e2).getDepartamento());
			cbxDepartamento.setEnabled(true);
			ftxtComision.setEnabled(false);
		}
		else 
		{
			rdbtnComercial.setSelected(true);
			ftxtComision.setValue(((Comercial) e2).getComision());
			ftxtComision.setEnabled(true);
			cbxDepartamento.setEnabled(false);
		}

	}

	private void actualizarCamposRol() 
	{
		if (rdbtnComercial.isSelected()) 
		{
			txtCodigo.setText("C-" + (Orange.generarCodEmp < 10 ? "00" :  
				Orange.generarCodEmp < 100 ? "0" : "") + Orange.generarCodEmp);

			ftxtComision.setEnabled(true);
			cbxDepartamento.setEnabled(false);
		} 
		else 
		{
			txtCodigo.setText("A-" + (Orange.generarCodEmp < 10 ? "00" :  
				Orange.generarCodEmp < 100 ? "0" : "") + Orange.generarCodEmp);

			ftxtComision.setEnabled(false);
			cbxDepartamento.setEnabled(true);
		}
	}

	private boolean validarFormularioEmpleado() 
	{
		boolean valido = true;
		if (!Validador.comprobacionCed(txtCedula.getText().trim(), 11, "Cédula") || 
				!Validador.soloLetras(txtNombre.getText().trim(), "Nombre") || 
				!Validador.soloLetras(txtApellido.getText().trim(), "Apellidos") || 
				!Validador.comprobacionCed(txtTelefono.getText().trim(), 10, "Teléfono") ||
				!Validador.campoNoVacio(txtDireccion.getText().trim(), "Dirección") ||
				!Validador.correoValido(txtCorreo.getText().trim()) ||
				!Validador.numeroFloatValido(ftxtSalario.getValue().toString(), "Salario base")) 
		{
			valido = false;
		}
		else 
		{
			if (rdbtnComercial.isSelected()) 
			{
				if (!Validador.numeroFloatValido(ftxtComision.getValue().toString(), "Comisión")) 
				{
					valido = false;
				}
			} 
			else 
			{
				if (!Validador.campoNoVacio(cbxDepartamento.getSelectedItem().toString(), "Departamento")) 
				{
					valido = false;
				}
			}
		}

		return valido;
	}

	private void cargarListaEmpleados() {
		modeloLista.clear();

		for (Empleado emp : Orange.getInstancia().getEmpleados()) 
		{
			modeloLista.addElement(emp);
		}
	}

	private void limpiarCampos() {
		e = null;
		txtCedula.setEnabled(true);
		rdbtnAdmin.setEnabled(true);
		rdbtnComercial.setEnabled(true);
		rdbtnMasculino.setSelected(true);
		btnCrear.setText("Crear");
		btnCancel.setText("Salir");
		btnEliminar.setVisible(false);
		btnDetallar.setEnabled(false);
		listEmpleados.clearSelection();

		txtUser.setText("");
		txtPass.setText("");
		txtPassC.setText("");
		txtCedula.setText("");
		txtNombre.setText("");
		txtApellido.setText("");
		txtTelefono.setText("");
		txtDireccion.setText("");
		txtCorreo.setText("");
		ftxtSalario.setValue(0.0f);
		cbxDepartamento.setSelectedIndex(0);
		ftxtComision.setValue(0.0f);
		actualizarCamposRol();
	}
}