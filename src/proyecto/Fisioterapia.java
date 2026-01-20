package proyecto;

public class Fisioterapia extends Servicio{
	
	private String especialidad;
	private double duracionSesion;
	private double precioSesion;
	

	public Fisioterapia(int idServicio, String nombre, String especialidad, double duracionSesion,
			double precioSesion) {
		super(idServicio, nombre);
		this.especialidad = especialidad;
		this.duracionSesion = duracionSesion;
		this.precioSesion = precioSesion;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public double getDuracionSesion() {
		return duracionSesion;
	}

	public void setDuracionSesion(double duracionSesion) {
		this.duracionSesion = duracionSesion;
	}

	public double getPrecioSesion() {
		return precioSesion;
	}

	public void setPrecioSesion(double precioSesion) {
		this.precioSesion = precioSesion;
	}

	@Override
	public String toString() {
		return "Fisioterapia [especialidad=" + especialidad + ", duracionSesion=" + duracionSesion + ", precioSesion="
				+ precioSesion + "]";
	}
	
	
	
	

}
