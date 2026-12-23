package dws.reto.proyectodedwsdedonregino.dtos;

public class ConduccionRequestDTO {

	boolean tieneCarnet;
	boolean tieneVehiculo;
	
	public ConduccionRequestDTO() {};
	
	public ConduccionRequestDTO(boolean tieneCarnet, boolean tieneVehiculo) {
		super();
		this.tieneCarnet = tieneCarnet;
		this.tieneVehiculo = tieneVehiculo;
	}
	
	public boolean isTieneCarnet() {
		return tieneCarnet;
	}

	public void setTieneCarnet(boolean tieneCarnet) {
		this.tieneCarnet = tieneCarnet;
	}

	public boolean isTieneVehiculo() {
		return tieneVehiculo;
	}

	public void setTieneVehiculo(boolean tieneVehiculo) {
		this.tieneVehiculo = tieneVehiculo;
	}
	
}
