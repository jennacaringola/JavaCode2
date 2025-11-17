// Jenna Caringola 015
// Truck class


public class Truck extends Vehicle{
	
	private double loadCapacity;
	private double towingCapacity;
	
	//default
	private final double DEFAULT_LOAD = 1.0;
	private final double DEFAULT_TOWING = 1.0;
	
	//default constructor
	public Truck()
	{
		super();
		this.loadCapacity = DEFAULT_LOAD;
		this.towingCapacity = DEFAULT_TOWING;
	}
	
	//constructor with parameters
	public Truck(String manufacturer, int cylinders, String owner, double load, double towing)
	{
		super(manufacturer, cylinders, owner);
		setLoadCapacity(load);
		setTowingCapacity(towing);
	}

	//getters
	public double getLoadCapacity()
	{
		return loadCapacity;
	}
	
	public double getTowingCapacity()
	{
		return towingCapacity;
	}
	
	
	//setters
	public void setLoadCapacity(double loadCapacity)
	{
		if (loadCapacity >= 0)
		{
			this.loadCapacity = loadCapacity;
		}
		else
		{
			this.loadCapacity = DEFAULT_LOAD;
		}
	}
	
	public void setTowingCapacity(double towingCapacity)
	{
		if (towingCapacity >= 0)
		{
			this.towingCapacity = towingCapacity;
		}
		else
		{
			this.towingCapacity = DEFAULT_TOWING;
		}
	}
	
	//equals method
	public boolean equals(Truck other)
	{
		if (other == null) return false;
		return super.equals(other)
				&& loadCapacity == other.loadCapacity
				&& towingCapacity == other.towingCapacity;
	}
	
	//toString method
	public String toString()
	{
		return super.toString()
				+ "Towing Capacity: " + towingCapacity + "\n"
				+ "Load Capacity: " + loadCapacity + "\n";
	}
}
