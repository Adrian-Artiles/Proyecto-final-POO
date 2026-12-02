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
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logico.Cliente;
import logico.Contrato;
import logico.Empleado;

public class ListContratos extends JDialog {

	private static final long serialVersionUID = -8129471029400927621L;
	private final JPanel contentPanel = new JPanel();
	private Cliente cl = null;
	private Empleado emp = null;
	private DefaultListModel<Contrato> modeloLista;
	private JList<Contrato> listContratos;
	private JLabel lblCliente;
	private JLabel lblContratos;
	private JButton btnExtend;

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

	public ListContratos(Cliente aux, Empleado eux) {
		setResizable(false);
		cl = aux;
		emp = eux;
		setTitle("Orange - Contratos");
		setBounds(100, 100, 760, 480);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());

		JPanel panelHeader = new JPanel();
		panelHeader.setBackground(naranjaOrange);
		panelHeader.setPreferredSize(new Dimension(760, 62));
		panelHeader.setLayout(new BorderLayout());
		panelHeader.setBorder(new EmptyBorder(12, 20, 12, 20));
		getContentPane().add(panelHeader, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Orange - Contratos");
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		panelHeader.add(lblTitulo, BorderLayout.WEST);

		JLabel lblSub = new JLabel("consulta y extension");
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
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "usuario", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		panelTop.setLayout(new FlowLayout(FlowLayout.LEFT, 14, 6));
		contentPanel.add(panelTop, BorderLayout.NORTH);

		JLabel lblNewLabel = new JLabel("CLIENTE:");
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
		panelTop.add(lblNewLabel);

		lblCliente = new JLabel("-");
		lblCliente.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblCliente.setText(cl != null ? (cl.getNombre() + " " + cl.getApellido()).trim() : "-");
		panelTop.add(lblCliente);

		JLabel lblNewLabel_2 = new JLabel("Cantidad de Contratos:");
		lblNewLabel_2.setFont(new Font("SansSerif", Font.BOLD, 12));
		panelTop.add(lblNewLabel_2);

		lblContratos = new JLabel("-");
		lblContratos.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblContratos.setForeground(naranjaOrange);
		lblContratos.setText(cl != null && cl.getContratos() != null ? "" + cl.getContratos().size() : "0");
		panelTop.add(lblContratos);

		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 4, 0, 0, oscuroBarra),
				new TitledBorder(BorderFactory.createLineBorder(new Color(220, 223, 228)), "contratos", TitledBorder.LEADING, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), oscuroBarra)
		));
		contentPanel.add(panel, BorderLayout.CENTER);
		modeloLista = new DefaultListModel<>();
		panel.setLayout(new BorderLayout(0, 0));

		listContratos = new JList<Contrato>(modeloLista);
		listContratos.setFont(new Font("SansSerif", Font.PLAIN, 13));
		listContratos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (emp != null) {
					int index = listContratos.getSelectedIndex();
					btnExtend.setEnabled(index > -1);
				}
			}
		});

		JScrollPane scrollPane = new JScrollPane(listContratos);
		panel.add(scrollPane, BorderLayout.CENTER);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(235, 237, 240));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		btnExtend = new JButton("Extender Contrato");
		btnExtend.setBackground(naranjaOrange);
		btnExtend.setForeground(Color.WHITE);
		btnExtend.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnExtend.setFocusPainted(false);
		btnExtend.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnExtend.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if (listContratos.getSelectedValue() != null) {
					ExtContrato ec = new ExtContrato(listContratos.getSelectedValue());
					ec.setModal(true);
					ec.setVisible(true);
					cargarListaContratos();
					btnExtend.setEnabled(false);
				}
			}
		});
		if (emp == null) {
			btnExtend.setVisible(false);
		}
		btnExtend.setEnabled(false);
		btnExtend.setActionCommand("OK");
		buttonPane.add(btnExtend);
		getRootPane().setDefaultButton(btnExtend);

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

		cargarListaContratos();
	}

	public void cargarListaContratos() {
		modeloLista.clear();
		if (cl != null && cl.getContratos() != null) {
			for (Contrato ct : cl.getContratos()) {
				modeloLista.addElement(ct);
			}
			if (lblContratos != null) {
				lblContratos.setText("" + cl.getContratos().size());
			}
		}
	}
}