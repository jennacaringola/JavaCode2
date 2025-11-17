// Jenna Caringola 015
// Car Class

public class Car extends Vehicle {

	
	private double gasMileage;
	private int numberOfPassengers;
	
	//default
	private final double DEFAULT_GAS = 1.0;
	private final int DEFAULT_PASSENGERS = 1;
	
	
	//default constructor
	public Car()
	{
		super();
		this.gasMileage = DEFAULT_GAS;
		this.numberOfPassengers = DEFAULT_PASSENGERS;
	}
	
	
	//constructor with parameters
	public Car(String manufacturer, int cylinders, String owner, double gasMileage, int passengers)
	{
		super(manufacturer, cylinders, owner);
		setGasMileage(gasMileage);
		setNumberOfPassengers(passengers);
	}
	
	
	//getters
	public double getGasMileage()
	{
		return gasMileage;
	}
	
	public int numberOfPassengers()
	{
		return numberOfPassengers;
	}
	
	//setters
	public void setGasMileage(double gasMileage)
	{
		if (gasMileage >= 0)
		{
			this.gasMileage = gasMileage;
		}
		else
		{
			this.gasMileage = DEFAULT_GAS;
		}
	}
	
	public void setNumberOfPassengers(int numberOfPassengers)
	{
		if (numberOfPassengers >= 0)
		{
			this.numberOfPassengers = numberOfPassengers;
		}
		else
		{
			this.numberOfPassengers = DEFAULT_PASSENGERS;
		}
	}
	
	
	//equals method
	public boolean equals(Car other)
	{
		if (other == null) return false;
		return super.equals(other)
				&& gasMileage == other.gasMileage
				&& numberOfPassengers == other.numberOfPassengers;
	}
	
	//toString method
	public String toString()
	{
		return super.toString()
				+ "Gas Mileage: " + gasMileage + "\n"
				+ "Number of Passengers: " + numberOfPassengers + "\n";
	}
}
