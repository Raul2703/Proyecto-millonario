package proyecto;

public class ClasesParticulares extends Servicio{

	private String asignatura;
	private String nivel;
	private double duracionClase;
	private double precioHora;
	
	

	public ClasesParticulares(int idServicio, String nombre, String asignatura, String nivel, double duracionClase,
			double precioHora) {
		super(idServicio, nombre);
		this.asignatura = asignatura;
		this.nivel = nivel;
		this.duracionClase = duracionClase;
		this.precioHora = precioHora;
	}

	public String getAsignatura() {
		return asignatura;
	}

	public void setAsignatura(String asignatura) {
		this.asignatura = asignatura;
	}

	public String getNivel() {
		return nivel;
	}

	public void setNivel(String nivel) {
		this.nivel = nivel;
	}

	public double getDuracionClase() {
		return duracionClase;
	}

	public void setDuracionClase(double duracionClase) {
		this.duracionClase = duracionClase;
	}

	public double getPrecioHora() {
		return precioHora;
	}

	public void setPrecioHora(double precioHora) {
		this.precioHora = precioHora;
	}

	@Override
	public String toString() {
		return "ClasesParticulares [asignatura=" + asignatura + ", nivel=" + nivel + ", duracionClase=" + duracionClase
				+ ", precioHora=" + precioHora + "]";
	}
	
	
	
	
}
