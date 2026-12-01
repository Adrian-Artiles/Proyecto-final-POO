package logico;

import java.io.Serializable;
import java.util.ArrayList;

//import java.util.Date; //por si acaso 

public class Plan implements Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = -8194983308007589548L;
	private String nombre;
    private String codigo;
    private String descripcion;
    private float precio;
    private ArrayList<Servicio> servicios;

    public Plan(String nombre, String codigo, float precio, ArrayList<Servicio> servicios) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
        this.servicios = servicios;
        this.descripcion = crearDesc();
    }

    private String crearDesc()
	{
    	String desc = "";
    	
    	for (Servicio s : servicios) 
    	{
    		if (s instanceof Telefono) 
    		{
    			Telefono tel = (Telefono) s;
    			desc += "Trae " + tel.getMinutosLlamada() + " minutos totales para llamadas";
    			
    			if (tel.getDatos() > 0) 
    			{
    				desc += " con datos de hasta " + tel.getDatos() + " GB";
    			}
    			
    			desc += "\n";
    		} 
    		else if (s instanceof InternetHogar) 
    		{
    			InternetHogar hogar = (InternetHogar) s;
    			
    			desc += "Internet hogar de hasta " + hogar.getVelocidadBajada() + " Mbps de bajada y " 
    					+ hogar.getVelocidadSubida() + " de subida\n";
    		} 
    		else if (s instanceof Cable) 
    		{
    			Cable cable = (Cable) s;
    			
    			desc += "Incluye " + cable.getCantCanales() + " canales por cable";
    			
    			if (cable.isHd()) 
    			{
    				desc += " (con canales en HD incluidos)";
    			}
    			
    			desc += "\n";
    		}
    	}
    	
    	return desc;
	}

	public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public float getPrecio() {
        return precio;
    }
 
    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public ArrayList<Servicio> getServicios() {
        return servicios;
    }

    public void setServicios(ArrayList<Servicio> servicios) {
        this.servicios = servicios;
    }

	public String getDescripcion()
	{
		return descripcion;
	}

	@Override
	public String toString()
	{
		return "Plan " + nombre + " [" + codigo + "]";
	}
    
    
}