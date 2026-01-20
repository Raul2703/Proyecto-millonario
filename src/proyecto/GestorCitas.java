package proyecto;

public class GestorCitas {
	
	private Cita listaCitas;
	private Servicio listaServicios;
	
	public GestorCitas(Cita listaCitas, Servicio listaServicios) {
		super();
		this.listaCitas = listaCitas;
		this.listaServicios = listaServicios;
	}

	public Cita getListaCitas() {
		return listaCitas;
	}

	public void setListaCitas(Cita listaCitas) {
		this.listaCitas = listaCitas;
	}

	public Servicio getListaServicios() {
		return listaServicios;
	}

	public void setListaServicios(Servicio listaServicios) {
		this.listaServicios = listaServicios;
	}

	@Override
	public String toString() {
		return "GestorCitas [listaCitas=" + listaCitas + ", listaServicios=" + listaServicios + "]";
	}
	
	
	
	

}
