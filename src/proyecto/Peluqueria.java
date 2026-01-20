package proyecto;

public class Peluqueria extends Servicio{

	private String tipoCorte;
	private double duracionMinutos;
	private double precioBase;
	
	

	public Peluqueria(int idServicio, String nombre, String tipoCorte, double duracionMinutos, double precioBase) {
		super(idServicio, nombre);
		this.tipoCorte = tipoCorte;
		this.duracionMinutos = duracionMinutos;
		this.precioBase = precioBase;
	}

	public String getTipoCorte() {
		return tipoCorte;
	}

	public void setTipoCorte(String tipoCorte) {
		this.tipoCorte = tipoCorte;
	}

	public double getDuracionMinutos() {
		return duracionMinutos;
	}

	public void setDuracionMinutos(double duracionMinutos) {
		this.duracionMinutos = duracionMinutos;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}

	@Override
	public String toString() {
		return "Peluqueria [tipoCorte=" + tipoCorte + ", duracionMinutos=" + duracionMinutos + ", precioBase="
				+ precioBase + "]";
	}
	
	
	
	
	
	
}
