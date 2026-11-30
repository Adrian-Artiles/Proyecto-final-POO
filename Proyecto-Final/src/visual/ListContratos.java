package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Cliente;
import logico.Contrato;
import logico.Empleado;

import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.border.TitledBorder;
import javax.swing.UIManager;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ListContratos extends JDialog
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8129471029400927621L;
	private final JPanel contentPanel = new JPanel();
	private Cliente cl = null;
	private Empleado emp = null;
	private DefaultListModel<Contrato> modeloLista;
	private JList<Contrato> listContratos;
	private JLabel lblCliente;
	private JLabel lblContratos;
	private JButton btnExtend;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		try
		{
			ListContratos dialog = new ListContratos(null, null);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ListContratos(Cliente aux, Empleado eux)
	{
		setResizable(false);
		cl = aux;
		emp = eux;
		setTitle("Mis Contratos");
		setBounds(100, 100, 750, 469);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			JPanel panel = new JPanel();
			panel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "CONTRATOS", TitledBorder.CENTER, TitledBorder.TOP, null, new Color(0, 0, 0)));
			contentPanel.add(panel, BorderLayout.CENTER);
			modeloLista = new DefaultListModel<>();
			panel.setLayout(new BorderLayout(0, 0));
			{
				JScrollPane scrollPane = new JScrollPane(listContratos);
				panel.add(scrollPane, BorderLayout.CENTER);
			}
			{
				listContratos = new JList<Contrato>(modeloLista);
				listContratos.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if(emp != null) 
						{
							int index = -1;
							index = listContratos.getSelectedIndex();
							btnExtend.setEnabled(index > -1);
						}
					}
				});
				panel.add(listContratos, BorderLayout.NORTH);
			}
		}
		{
			JPanel panel = new JPanel();
			panel.setBorder(new TitledBorder(null, "Usuario", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			contentPanel.add(panel, BorderLayout.NORTH);
			{
				JLabel lblNewLabel = new JLabel("CLIENTE:");
				panel.add(lblNewLabel);
			}
			{
				lblCliente = new JLabel("-");
				lblCliente.setText(cl.getNombre() + " " + cl.getApellido());
				panel.add(lblCliente);
			}
			{
				JLabel lblNewLabel_2 = new JLabel("Cantidad de Contratos:");
				panel.add(lblNewLabel_2);
			}
			{
				lblContratos = new JLabel("-");
				lblContratos.setText("" + cl.getContratos().size());
				panel.add(lblContratos);
			}
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnExtend = new JButton("Extender Contrato");
				btnExtend.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent arg0) {
						ExtContrato ec = new ExtContrato(listContratos.getSelectedValue());
						ec.setModal(true);
						ec.setVisible(true);
						cargarListaContratos();
					}
				});
				if(emp == null)
					btnExtend.setVisible(false);
				btnExtend.setEnabled(false);
				btnExtend.setActionCommand("OK");
				buttonPane.add(btnExtend);
				getRootPane().setDefaultButton(btnExtend);
			}
			{
				JButton btnCancelar = new JButton("Salir");
				btnCancelar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				btnCancelar.setActionCommand("Cancel");
				buttonPane.add(btnCancelar);
			}
		}
		cargarListaContratos();
	}
	
	public void cargarListaContratos() 
	{
		modeloLista.clear();
		
		for(Contrato ct: cl.getContratos()) 
		{
			modeloLista.addElement(ct);
		}
	}

}
