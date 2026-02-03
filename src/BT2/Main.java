package BT2;

public class Main {

	public static void main(String[] args) {
		ElectricCar electric = new ElectricCarAdapter(new GasCar());
		electric.charge();
		electric.run();
	}

}
