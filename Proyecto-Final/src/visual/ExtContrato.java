package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.format.DateTimeFormatter;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Cable;
import logico.Contrato;
import logico.InternetHogar;
import logico.Servicio;
import logico.Telefono;

import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;

public class ExtContrato extends JDialog
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1153336315188609157L;
	private final JPanel contentPanel = new JPanel();
	private Contrato ct = null;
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
			
			lblPlan = new JLabel("-");
			lblPlan.setBounds(114, 13, 90, 30);
			panel.add(lblPlan);
			
			lblTel = new JLabel("-");
			lblTel.setBounds(148, 56, 90, 30);
			panel.add(lblTel);
			
			lblHogar = new JLabel("-");
			lblHogar.setBounds(148, 99, 90, 30);
			panel.add(lblHogar);
			
			lblCable = new JLabel("-");
			lblCable.setBounds(148, 142, 90, 30);
			panel.add(lblCable);
			
			lblIng = new JLabel("-");
			lblIng.setBounds(148, 185, 90, 30);
			panel.add(lblIng);
			
			JLabel lblFechaDeFinalizacion = new JLabel("Fecha de Finalizacion:");
			lblFechaDeFinalizacion.setBounds(256, 185, 129, 30);
			panel.add(lblFechaDeFinalizacion);
			
			JLabel label_3 = new JLabel("Estado:");
			label_3.setBounds(295, 13, 90, 30);
			panel.add(label_3);
			
			lblEstado = new JLabel("-");
			lblEstado.setBounds(397, 13, 90, 30);
			panel.add(lblEstado);
			
			lblFinal = new JLabel("-");
			lblFinal.setBounds(397, 185, 90, 30);
			panel.add(lblFinal);
			
			lblNueva = new JLabel("-");
			lblNueva.setBounds(114, 228, 90, 30);
			panel.add(lblNueva);
			
			spnCambio = new JSpinner();
			spnCambio.addChangeListener(new ChangeListener() {
				public void stateChanged(ChangeEvent e) {
					ct.getFechaFin().plusMonths(Integer.parseInt(spnCambio.getValue().toString())).format(formato);
				}
			});
			spnCambio.setModel(new SpinnerNumberModel(new Integer(1), new Integer(1), null, new Integer(1)));
			spnCambio.setBounds(256, 232, 90, 22);
			panel.add(spnCambio);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnExt = new JButton("OK");
				btnExt.setActionCommand("OK");
				buttonPane.add(btnExt);
				getRootPane().setDefaultButton(btnExt);
			}
			{
				JButton btnSalir = new JButton("Salir");
				btnSalir.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				btnSalir.setActionCommand("Cancel");
				buttonPane.add(btnSalir);
			}
		}
		llenarDatos();
	}

	private void llenarDatos()
	{
		lblPlan.setText(ct.getPlan().toString());
		for(Servicio s: ct.getPlan().getServicios()) 
		{
			if(s instanceof Telefono)
				lblTel.setText(s.toString());
			else if(s instanceof InternetHogar)
				lblHogar.setText(s.toString());
			else if(s instanceof Cable)
				lblCable.setText(s.toString());
		}
		lblEstado.setText(ct.verificarContrato() ? "ACTIVO" : "INACTIVO");
		lblIng.setText(ct.getFechaIng().format(formato));
		lblFinal.setText(ct.getFechaFin().format(formato));
		lblNueva.setText(ct.getFechaFin().plusMonths(1).format(formato));;	
	}
}
