package proyecto;

public class Dentista extends Servicio{

	private String tipoTratamiento;
	private double duracionTratamiento;
	private  double precioTratamiento;
	
	

	public Dentista(int idServicio, String nombre, String tipoTratamiento, double duracionTratamiento,
			double precioTratamiento) {
		super(idServicio, nombre);
		this.tipoTratamiento = tipoTratamiento;
		this.duracionTratamiento = duracionTratamiento;
		this.precioTratamiento = precioTratamiento;
	}

	public String getTipoTratamiento() {
		return tipoTratamiento;
	}

	public void setTipoTratamiento(String tipoTratamiento) {
		this.tipoTratamiento = tipoTratamiento;
	}

	public double getDuracionTratamiento() {
		return duracionTratamiento;
	}

	public void setDuracionTratamiento(double duracionTratamiento) {
		this.duracionTratamiento = duracionTratamiento;
	}

	public double getPrecioTratamiento() {
		return precioTratamiento;
	}

	public void setPrecioTratamiento(double precioTratamiento) {
		this.precioTratamiento = precioTratamiento;
	}

	@Override
	public String toString() {
		return "Dentista [tipoTratamiento=" + tipoTratamiento + ", duracionTratamiento=" + duracionTratamiento
				+ ", precioTratamiento=" + precioTratamiento + "]";
	}
	
	
	
	
}
