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
import java.util.ArrayList;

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

import logico.Cliente;
import logico.Contrato;
import logico.Orange;
import logico.Validador;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegCliente extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private final ButtonGroup grupoSexo = new ButtonGroup();

	private JTextField txtUser;
	private JPasswordField txtPass;
	private JPasswordField txtPassC;
	private JTextField txtCodigo;
	private JTextField txtCedula;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtTelefono;
	private JTextField txtDireccion;
	private JTextField txtCorreo;
	private JRadioButton rdbtnMasculino;
	private JRadioButton rdbtnFemenino;
	private DefaultListModel<Cliente> modeloLista;
	private JList<Cliente> listClientes;
	private Cliente cl = null;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);
	private JButton btnCancelar;
	private JButton btnEliminar;
	private JButton btnRegistrar;
	private JButton btnDetallar;

	public static void main(String[] args) {
		try {
			RegCliente dialog = new RegCliente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public RegCliente(Cliente aux)
	{
		this();
		cl = aux;
		btnCancelar.setText("Cancelar");
		btnRegistrar.setText("Guardar cambios");
		btnEliminar.setVisible(true);
		modificarDatos(cl);
	}
	
	public RegCliente() {
		setResizable(false);
		setTitle("Orange - Registro de clientes");
		setBounds(100, 100, 609, 685);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(640, 64));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Control de clientes");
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
				listClientes.clearSelection();
				btnDetallar.setEnabled(false);
			}
		});

		contentPanel.setBackground(fondoClaro);
		contentPanel.setBorder(new EmptyBorder(10, 14, 6, 14));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 8));

		JPanel panelAcceso = new JPanel();
		panelAcceso.setBackground(Color.WHITE);
		panelAcceso.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Acceso de cliente", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		contentPanel.add(panelAcceso, BorderLayout.NORTH);
		panelAcceso.setLayout(new GridLayout(0, 2, 10, 8));

		JLabel lblUsuario = new JLabel("Nombre de usuario:");
		lblUsuario.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelAcceso.add(lblUsuario);

		txtUser = new JTextField();
		txtUser.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtUser.setColumns(10);
		panelAcceso.add(txtUser);

		JLabel lblClave = new JLabel("Contrase\u00F1a:");
		lblClave.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelAcceso.add(lblClave);

		txtPass = new JPasswordField();
		txtPass.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panelAcceso.add(txtPass);

		JLabel lblClaveC = new JLabel("Confirmar contrase\u00F1a:");
		lblClaveC.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelAcceso.add(lblClaveC);

		txtPassC = new JPasswordField();
		txtPassC.setFont(new Font("SansSerif", Font.PLAIN, 13));
		panelAcceso.add(txtPassC);

		JPanel panelCentro = new JPanel();
		panelCentro.setBackground(fondoClaro);
		panelCentro.setLayout(new BorderLayout(0, 8));
		contentPanel.add(panelCentro, BorderLayout.CENTER);

		JPanel panelDatos = new JPanel();
		panelDatos.setBackground(Color.WHITE);
		panelDatos.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Datos del cliente", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelDatos.setPreferredSize(new Dimension(580, 315));
		panelCentro.add(panelDatos, BorderLayout.NORTH);
		panelDatos.setLayout(null);

		JLabel lblSexo = new JLabel("Sexo:");
		lblSexo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblSexo.setBounds(16, 20, 120, 24);
		panelDatos.add(lblSexo);

		rdbtnMasculino = new JRadioButton("Masculino");
		rdbtnMasculino.setBackground(Color.WHITE);
		grupoSexo.add(rdbtnMasculino);
		rdbtnMasculino.setSelected(true);
		rdbtnMasculino.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnMasculino.setBounds(150, 20, 105, 24);
		panelDatos.add(rdbtnMasculino);

		rdbtnFemenino = new JRadioButton("Femenino");
		rdbtnFemenino.setBackground(Color.WHITE);
		grupoSexo.add(rdbtnFemenino);
		rdbtnFemenino.setFont(new Font("SansSerif", Font.PLAIN, 13));
		rdbtnFemenino.setBounds(265, 20, 105, 24);
		panelDatos.add(rdbtnFemenino);

		JLabel lblCodigo = new JLabel("C\u00F3digo:");
		lblCodigo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCodigo.setBounds(16, 52, 120, 24);
		panelDatos.add(lblCodigo);

		txtCodigo = new JTextField();
		txtCodigo.setEditable(false);
		txtCodigo.setBackground(new Color(235, 237, 240));
		txtCodigo.setFont(new Font("SansSerif", Font.BOLD, 13));
		txtCodigo.setBounds(150, 52, 270, 24);
		txtCodigo.setText("CL-" + (Orange.generarCodCliente < 10 ? "00" :
			Orange.generarCodCliente < 100 ? "0": "") + Orange.generarCodCliente);
		panelDatos.add(txtCodigo);

		JLabel lblCedula = new JLabel("C\u00E9dula:");
		lblCedula.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCedula.setBounds(16, 84, 120, 24);
		panelDatos.add(lblCedula);

		txtCedula = new JTextField();
		txtCedula.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtCedula.setBounds(150, 84, 270, 24);
		panelDatos.add(txtCedula);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblNombre.setBounds(16, 116, 120, 24);
		panelDatos.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtNombre.setBounds(150, 116, 270, 24);
		panelDatos.add(txtNombre);

		JLabel lblApellido = new JLabel("Apellidos:");
		lblApellido.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblApellido.setBounds(16, 148, 120, 24);
		panelDatos.add(lblApellido);

		txtApellido = new JTextField();
		txtApellido.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtApellido.setBounds(150, 148, 270, 24);
		panelDatos.add(txtApellido);

		JLabel lblTelefono = new JLabel("Tel\u00E9fono:");
		lblTelefono.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblTelefono.setBounds(16, 180, 120, 24);
		panelDatos.add(lblTelefono);

		txtTelefono = new JTextField();
		txtTelefono.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtTelefono.setBounds(150, 180, 270, 24);
		panelDatos.add(txtTelefono);

		JLabel lblDireccion = new JLabel("Direcci\u00F3n:");
		lblDireccion.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblDireccion.setBounds(16, 212, 120, 24);
		panelDatos.add(lblDireccion);

		txtDireccion = new JTextField();
		txtDireccion.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtDireccion.setBounds(150, 212, 270, 24);
		panelDatos.add(txtDireccion);

		JLabel lblCorreo = new JLabel("Correo:");
		lblCorreo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCorreo.setBounds(16, 244, 120, 24);
		panelDatos.add(lblCorreo);

		txtCorreo = new JTextField();
		txtCorreo.setFont(new Font("SansSerif", Font.PLAIN, 13));
		txtCorreo.setBounds(150, 244, 270, 24);
		panelDatos.add(txtCorreo);

		JPanel panelLista = new JPanel();
		panelLista.setBackground(Color.WHITE);
		panelLista.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, naranjaOrange),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Clientes registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
				));
		panelLista.setLayout(new BorderLayout());
		panelCentro.add(panelLista, BorderLayout.CENTER);

		modeloLista = new DefaultListModel<>();
		listClientes = new JList<>(modeloLista);
		listClientes.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				int index = listClientes.getSelectedIndex();
				btnDetallar.setEnabled(index > -1);
			}
		});
		listClientes.setFont(new Font("SansSerif", Font.PLAIN, 13));
		JScrollPane scrollPane = new JScrollPane(listClientes);
		panelLista.add(scrollPane, BorderLayout.CENTER);

		btnDetallar = new JButton("Detallar cliente");
		btnDetallar.setBackground(oscuroBarra);
		btnDetallar.setForeground(Color.WHITE);
		btnDetallar.setFont(new Font("SansSerif", Font.BOLD, 12));
		btnDetallar.setFocusPainted(false);
		btnDetallar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnDetallar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listClientes.getSelectedValue() != null) 
				{
					cl = listClientes.getSelectedValue();
					btnCancelar.setText("Cancelar");
					btnRegistrar.setText("Guardar cambios");
					btnEliminar.setVisible(true);
					modificarDatos(cl);
				}

			}
		});
		btnDetallar.setEnabled(false);
		panelLista.add(btnDetallar, BorderLayout.SOUTH);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setBackground(naranjaOrange);
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String usuario = txtUser.getText().trim();
				String pass = new String(txtPass.getPassword());
				String passC = new String(txtPassC.getPassword());

				if((cl == null || !usuario.equalsIgnoreCase(cl.getUserName())) ? Validador.validar(usuario, pass, passC) && validarDatosCliente() 
						: (Validador.passCorrect(pass) && pass.equals(passC)) && validarDatosCliente()) 
				{
					char sexo = rdbtnMasculino.isSelected() ? 'M' : 'F';
					String codigo = txtCodigo.getText();
					String cedula = txtCedula.getText().trim();
					String nombre = txtNombre.getText().trim();
					String apellido = txtApellido.getText().trim();
					String telefono = txtTelefono.getText().trim();
					String direccion = txtDireccion.getText().trim();
					String correo = txtCorreo.getText().trim();

					if(cl == null) 
					{
						Cliente nuevo = new Cliente(codigo, cedula, nombre, apellido, telefono, direccion, correo, usuario, pass, sexo, new ArrayList<Contrato>());
						Orange.getInstancia().regCliente(nuevo);

						JOptionPane.showMessageDialog(null, "Cliente registrado correctamente", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
						cargarListaClientes();
						limpiarCampos();
					}
					else 
					{
						cl.setUserName(usuario);
						cl.setClave(pass);
						cl.setSexo(sexo);
						cl.setNombre(nombre);
						cl.setApellido(apellido);
						cl.setTelefono(telefono);
						cl.setDireccion(direccion);
						cl.setCorreo(correo);

						Orange.getInstancia().guardarArchivo();
						JOptionPane.showMessageDialog(null, "Cliente modificado correctamente", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
						cargarListaClientes();
						limpiarCampos();
					}
				}
				else if (cl != null && usuario.equalsIgnoreCase(cl.getUserName())) 
				{
				    if (!Validador.passCorrect(pass)) 
				    {
				        JOptionPane.showMessageDialog(null, "La contraseña debe tener entre 8 a 12 caracteres, sin espacios, con una mayúscula, minúscula y un número", "ERROR", JOptionPane.ERROR_MESSAGE);
				    } 
				    else if (!pass.equals(passC)) 
				    {
				        JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden", "ERROR", JOptionPane.ERROR_MESSAGE);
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
		btnEliminar.setVisible(false);
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(cl != null) 
				{
					if (!cl.getContratos().isEmpty()) 
					{
						JOptionPane.showMessageDialog(null, "No se puede eliminar un cliente con contratos", "ERROR", JOptionPane.ERROR_MESSAGE);
						return;
					}

					int resp = JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar a " + cl.getNombre() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
					if (resp == JOptionPane.YES_OPTION) 
					{
						Orange.getInstancia().getClientes().remove(cl);
						Orange.getInstancia().getUsuarios().remove(cl);
						Orange.getInstancia().guardarArchivo();
						JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente", "INFORMACIÓN", JOptionPane.INFORMATION_MESSAGE);
						cargarListaClientes();
						limpiarCampos();
					}
				}
			}
		});
		buttonPane.add(btnEliminar);
		btnRegistrar.setActionCommand("OK");
		buttonPane.add(btnRegistrar);
		getRootPane().setDefaultButton(btnRegistrar);

		btnCancelar = new JButton("Salir");
		btnCancelar.setBackground(oscuroBarra);
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(cl != null) 
				{
					limpiarCampos();
				}
				else 
				{
					dispose();
				}
			}
		});
		btnCancelar.setActionCommand("Cancel");
		buttonPane.add(btnCancelar);

		cargarListaClientes();
	}

	protected void modificarDatos(Cliente cl2)
	{
		txtUser.setText(cl2.getUserName());
		txtPass.setText(cl2.getClave());
		txtPassC.setText(cl2.getClave());
		if(cl2.getSexo() == 'M') 
		{
			rdbtnMasculino.setSelected(true);
		}
		else 
		{
			rdbtnFemenino.setSelected(true);
		}
		txtCodigo.setText(cl2.getCodigo());
		txtCedula.setText(cl2.getCedula());
		txtCedula.setEnabled(false);
		txtNombre.setText(cl2.getNombre());
		txtApellido.setText(cl2.getApellido());
		txtTelefono.setText(cl2.getTelefono());
		txtDireccion.setText(cl2.getDireccion());
		txtCorreo.setText(cl2.getCorreo());

	}

	private boolean validarDatosCliente() {
		if (!Validador.comprobacionCed(txtCedula.getText().trim(), 11, "Cédula") ||
				!Validador.soloLetras(txtNombre.getText().trim(), "Nombre") || 
				!Validador.soloLetras(txtApellido.getText().trim(), "Apellidos") || 
				!Validador.comprobacionCed(txtTelefono.getText().trim(), 10, "Teléfono") ||
				!Validador.campoNoVacio(txtDireccion.getText().trim(), "Dirección") || 
				!Validador.correoValido(txtCorreo.getText().trim())) 
		{
			return false;
		}

		return true;
	}

	private void cargarListaClientes() 
	{
		modeloLista.clear();

		for (Cliente c : Orange.getInstancia().getClientes()) 
		{
			modeloLista.addElement(c);
		}

	}

	private void limpiarCampos() {
		cl = null;
		txtCedula.setEnabled(true);
		rdbtnMasculino.setSelected(true);
		btnRegistrar.setText("Registrar");
		btnCancelar.setText("Salir");
		btnEliminar.setVisible(false);
		btnDetallar.setEnabled(false);
		listClientes.clearSelection();

		txtUser.setText("");
		txtPass.setText("");
		txtPassC.setText("");
		txtCedula.setText("");
		txtNombre.setText("");
		txtApellido.setText("");
		txtTelefono.setText("");
		txtDireccion.setText("");
		txtCorreo.setText("");
		txtCodigo.setText("CL-" + (Orange.generarCodCliente < 10 ? "00" :
			Orange.generarCodCliente < 100 ? "0": "") + Orange.generarCodCliente);
	}

}