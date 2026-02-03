package BT2;

public class ElectricCarAdapter implements ElectricCar {

	private GasCar gasCar;
	
	public ElectricCarAdapter(GasCar gasCar) {
		this.gasCar=gasCar;
	}
	
	@Override
	public void charge() {
		gasCar.refuel();
		
	}

	@Override
	public void run() {
		gasCar.drive();
		
	}

}
