// Jenna Caringola 015
// Vehicle class


public class Vehicle {

	private String manufacturerName;
	private int numberOfCylinders;
	private String ownerName;
	
	//default
	private final String DEFAULT_MANUFACTURER = "none";
	private final int DEFAULT_CYLINDERS = 6;
	private final String DEFAULT_OWNER = "none";
	
	//default constructor
	public Vehicle()
	{
	this.manufacturerName = DEFAULT_MANUFACTURER;
	this.numberOfCylinders = DEFAULT_CYLINDERS;
	this.ownerName = DEFAULT_OWNER;
	}
	
	//constructor with parameters
	public Vehicle(String manufacturerName, int numberOfCylinders, String ownerName)
	{
		setManufacturerName(manufacturerName);
        setNumberOfCylinders(numberOfCylinders);
        setOwnerName(ownerName);
	}
	
	//getters
	public String getManufacturerName()
	{
		return manufacturerName;
	}
	
	public int getNumberOfCylinders()
	{
		return numberOfCylinders;
	}
	
	public String getOwnerName()
	{
		return ownerName;
	}
	
	//setters
	public void setManufacturerName(String manufacturerName)
	{
		if (manufacturerName != null && !manufacturerName.isEmpty())
		{
			this.manufacturerName = manufacturerName;
		}
		else
		{
			this.manufacturerName = DEFAULT_MANUFACTURER;
		}
	}
	
	public void setNumberOfCylinders(int numberOfCylinders)
	{
		if (numberOfCylinders > 0)
		{
			this.numberOfCylinders = numberOfCylinders;
		}
		else
		{
			this.numberOfCylinders = DEFAULT_CYLINDERS;
		}
	}
	
	public void setOwnerName(String ownerName)
	{
		if (ownerName != null && !ownerName.isEmpty())
		{
			this.ownerName = ownerName;
		}
		else
		{
			this.ownerName = DEFAULT_OWNER;
		}
	}
	
	
	//equals method
	public boolean equals(Vehicle other)
	{
		if (other == null) return false;
		return manufacturerName.equals(other.manufacturerName)
				&& numberOfCylinders == other.numberOfCylinders
				&& ownerName.equals(other.ownerName);
	}
	
	//toString method
	public String toString()
	{
		return "Manufacturer's Name: " + manufacturerName + "\n"
				+ "Number of Cylinders: " + numberOfCylinders + "\n"
				+ "Owner's Name: " + ownerName + "\n";
	}
	
}
