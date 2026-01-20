package proyecto;

public class Cita {
	
	private String cliente;
	private String fecha;
	private String hora;
	private String servicio;
	
	public Cita(String cliente, String fecha, String hora, String servicio) {
		super();
		this.cliente = cliente;
		this.fecha = fecha;
		this.hora = hora;
		this.servicio = servicio;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getHora() {
		return hora;
	}

	public void setHora(String hora) {
		this.hora = hora;
	}

	public String getServicio() {
		return servicio;
	}

	public void setServicio(String servicio) {
		this.servicio = servicio;
	}

	@Override
	public String toString() {
		return "Cita [cliente=" + cliente + ", fecha=" + fecha + ", hora=" + hora + ", servicio=" + servicio + "]";
	}
	
	
	
	

}
