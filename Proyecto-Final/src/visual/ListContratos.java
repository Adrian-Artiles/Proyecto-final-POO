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

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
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
import logico.Orange;

public class ListContratos extends JDialog {

	private static final long serialVersionUID = -3560153166700729098L;
	private final JPanel contentPanel = new JPanel();
	private Cliente cl = null;
	private Contrato ct = null;
	private JLabel lblCliente;
	private JList<Contrato> listContratos;
	private DefaultListModel<Contrato> modeloLista;
	private JButton btnExt;

	private final Color naranjaOrange = new Color(255, 102, 0);
	private final Color fondoClaro = new Color(245, 246, 248);
	private final Color oscuroBarra = new Color(25, 25, 25);

	public static void main(String[] args) {
		try {
			ListContratos dialog = new ListContratos(null, null);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ListContratos(Cliente aux, Contrato aux2) {
		cl = aux;
		ct = aux2;
		setResizable(false);
		setTitle("Orange - Listado de contratos");
		setBounds(100, 100, 740, 460);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(740, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Contratos");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("Consulta y extensión");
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
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Cliente", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panelTop, BorderLayout.NORTH);

		JLabel lblNewLabel = new JLabel("Cliente:");
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
		panelTop.add(lblNewLabel);

		lblCliente = new JLabel("-");
		lblCliente.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblCliente.setForeground(naranjaOrange);
		panelTop.add(lblCliente);

		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "Contratos registrados", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 6));

		modeloLista = new DefaultListModel<>();
		listContratos = new JList<>(modeloLista);
		listContratos.setFont(new Font("SansSerif", Font.PLAIN, 12));
		listContratos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idx = listContratos.getSelectedIndex();
				btnExt.setEnabled(idx > -1);
			}
		});

		JScrollPane scrollPane = new JScrollPane(listContratos);
		panel.add(scrollPane, BorderLayout.CENTER);

		btnExt = new JButton("Extender contrato");
		btnExt.setBackground(naranjaOrange);
		btnExt.setForeground(Color.WHITE);
		btnExt.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnExt.setFocusPainted(false);
		btnExt.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnExt.setEnabled(false);
		btnExt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Contrato sel = listContratos.getSelectedValue();
				if (sel == null) {
					JOptionPane.showMessageDialog(null, "Seleccione un contrato.", "Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				if (!sel.verificarContrato()) {
					JOptionPane.showMessageDialog(null, "No se puede extender un contrato inactivo.", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				ExtContrato ext = new ExtContrato(sel);
				ext.setModal(true);
				ext.setVisible(true);
				Orange.getInstancia().guardarArchivo();
				cargarContratos();
			}
		});
		panel.add(btnExt, BorderLayout.SOUTH);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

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

		cargarContratos();
	}

	private void cargarContratos() {
		modeloLista.clear();
		btnExt.setEnabled(false);

		if (cl != null) {
			lblCliente.setText(cl.getCodigo() + " - " + cl.getNombre() + " " + cl.getApellido());
			if (cl.getContratos() != null) {
				for (Contrato c : cl.getContratos()) {
					modeloLista.addElement(c);
				}
			}
		} else if (ct != null) {
			if (ct.getCliente() != null) {
				lblCliente.setText(ct.getCliente().getCodigo() + " - " + ct.getCliente().getNombre() + " " + ct.getCliente().getApellido());
			} else {
				lblCliente.setText("-");
			}
			modeloLista.addElement(ct);
		} else {
			lblCliente.setText("Todos los clientes");
			for (Contrato c : Orange.getInstancia().getContratos()) {
				modeloLista.addElement(c);
			}
		}
	}
}