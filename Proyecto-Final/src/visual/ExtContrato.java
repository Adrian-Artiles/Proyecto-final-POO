package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Contrato;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class ExtContrato extends JDialog
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1153336315188609157L;
	private final JPanel contentPanel = new JPanel();
	private Contrato ct = null;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		try
		{
			ExtContrato dialog = new ExtContrato(null);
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
	public ExtContrato(Contrato aux)
	{
		ct = aux;
		setBounds(100, 100, 570, 395);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			JPanel panel = new JPanel();
			contentPanel.add(panel, BorderLayout.NORTH);
			{
				JLabel lblNewLabel = new JLabel("Contrato:");
				panel.add(lblNewLabel);
			}
			{
				JLabel lblContrato = new JLabel("-");
				panel.add(lblContrato);
			}
		}
		{
			JPanel panel = new JPanel();
			contentPanel.add(panel, BorderLayout.CENTER);
			panel.setLayout(null);
			
			JLabel lblNewLabel_1 = new JLabel("Plan:");
			lblNewLabel_1.setBounds(12, 13, 90, 30);
			panel.add(lblNewLabel_1);
			
			JLabel lblServicioDeTelefono = new JLabel("Servicio de Telefono:");
			lblServicioDeTelefono.setBounds(12, 56, 145, 30);
			panel.add(lblServicioDeTelefono);
			
			JLabel lblServicioDeHogar = new JLabel("Servicio de Hogar:");
			lblServicioDeHogar.setBounds(12, 99, 145, 30);
			panel.add(lblServicioDeHogar);
			
			JLabel lblServicioDeCable = new JLabel("Servicio de Cable:");
			lblServicioDeCable.setBounds(12, 142, 145, 30);
			panel.add(lblServicioDeCable);
			
			JLabel lblFechaDeIngreso = new JLabel("Fecha de Ingreso:");
			lblFechaDeIngreso.setBounds(12, 185, 124, 30);
			panel.add(lblFechaDeIngreso);
			
			JLabel lblNuevaFecha = new JLabel("Nueva Fecha:");
			lblNuevaFecha.setBounds(12, 228, 90, 30);
			panel.add(lblNuevaFecha);
			
			JLabel lblPlan = new JLabel("-");
			lblPlan.setBounds(114, 13, 90, 30);
			panel.add(lblPlan);
			
			JLabel lblTel = new JLabel("-");
			lblTel.setBounds(148, 56, 90, 30);
			panel.add(lblTel);
			
			JLabel lblHogar = new JLabel("-");
			lblHogar.setBounds(148, 99, 90, 30);
			panel.add(lblHogar);
			
			JLabel lblCable = new JLabel("-");
			lblCable.setBounds(148, 142, 90, 30);
			panel.add(lblCable);
			
			JLabel lblIng = new JLabel("-");
			lblIng.setBounds(148, 185, 90, 30);
			panel.add(lblIng);
			
			JLabel lblFechaDeFinalizacion = new JLabel("Fecha de Finalizacion:");
			lblFechaDeFinalizacion.setBounds(256, 185, 129, 30);
			panel.add(lblFechaDeFinalizacion);
			
			JLabel label_3 = new JLabel("Estado:");
			label_3.setBounds(295, 13, 90, 30);
			panel.add(label_3);
			
			JLabel lblEstado = new JLabel("-");
			lblEstado.setBounds(397, 13, 90, 30);
			panel.add(lblEstado);
			
			JLabel label = new JLabel("-");
			label.setBounds(397, 185, 90, 30);
			panel.add(label);
			
			JLabel label_1 = new JLabel("-");
			label_1.setBounds(114, 228, 90, 30);
			panel.add(label_1);
			
			JSpinner spinner = new JSpinner();
			spinner.setModel(new SpinnerNumberModel(new Integer(1), new Integer(1), null, new Integer(1)));
			spinner.setBounds(256, 232, 90, 22);
			panel.add(spinner);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton btnSalir = new JButton("Salir");
				btnSalir.setActionCommand("Cancel");
				buttonPane.add(btnSalir);
			}
		}
	}
}
