//Jamian Cardona
//CSCI211 Computer Programming & Design

package final_project;

import java.time.Year;

public class Car
{
	//*****************************************************************
	//********************* ENUMERATED DATA TYPES *********************
	//*****************************************************************
	
	public enum Make
	{
		UNKNOWN("Select a make..."),
		BMW("BMW"),
		CHEVROLET("Chevrolet"),
		FORD("Ford"),
		HONDA("Honda"),
		MAZDA("Mazda"),
		NISSAN("Nissan"),
		SUBARU("Subaru"),
		TESLA("Tesla"),
		TOYOTA("Toyota"),
		VOLKSWAGEN("Volkswagen");
		
		private final String label;
		
		Make(String label)
		{
			this.label = label;
		}
		
		@Override
		public String toString()
		{
			return label;
		}
	}
	
	public enum Model
	{
		UNKNOWN("Select a model..."),
		
		I5("I5"),
		M3("M3 GTR"),
		X5("X5"),
		
		BLAZER("Blazer"),
		CAMARO("Camaro"),
		IMPALA("Impala"),
		
		BRONCO("Bronco"),
		ESCAPE("Escape"),
		F150("F-150"),
		
		ACCORD("Accord"),
		CIVIC("Civic"),
		PILOT("Pilot"),
		
		MAZDA3("Mazda 3"),
		CX5("CX-5"),
		CX9("CX-9"),
		
		ALTIMA("Altima"),
		PATHFINDER("Pathfinder"),
		ROGUE("Rogue"),
		
		CROSSTREK("Crosstrek"),
		FORESTER("Forester"),
		OUTBACK("Outback"),
		
		MODEL3("Model 3"),
		MODELX("Model X"),
		MODELY("Model Y"),
		
		CAMRY("Camry"),
		COROLLA("Corolla"),
		RAV4("RAV-4"),
		
		ATLAS("Atlas"),
		JETTA("Jetta"),
		TIGUAN("Tiguan");
		
		private final String label;
		
		Model(String label)
		{
			this.label = label;
		}
		
		@Override
		public String toString()
		{
			return label;
		}
	}
	
	//--------------- COLOR ---------------
	
	public enum Color
	{
		UNKNOWN("Select a color..."),
		BLACK("Black"),
		BLUE("Blue"),
		BROWN("Brown"),
		GOLD("Gold"),
		GRAY("Gray"),
		GREEN("Green"),
		ORANGE("Orange"),
		PURPLE("Purple"),
		RED("Red"),
		SILVER("Silver"),
		WHITE("White"),
		YELLOW("Yellow");
		
		private final String label;
		
		Color(String label)
		{
			this.label = label;
		}
		
		@Override
		public String toString()
		{
			return label;
		}
	}
	
	//--------------- DRIVETRAIN ---------------
	
	public enum Drivetrain
	{
		UNKNOWN("Select a drivetrain..."),
		FWD("FWD"),
		RWD("RWD"),
		AWD("AWD"),
		FOUR_WD("4WD");
		
		private final String label;
		
		Drivetrain(String label)
		{
			this.label = label;
		}
		
		@Override
		public String toString()
		{
			return label;
		}
	}
	
	//--------------- FUEL TYPE ----------------
	
	public enum FuelType
	{
		UNKNOWN("Select a fuel type..."),
		GASOLINE("Gasoline"),
		DIESEL("Diesel"),
		HYBRID("Hybrid"),
		ELECTRIC("Electric");
		
		private final String label;
		
		FuelType(String label)
		{
			this.label = label;
		}
		
		@Override
		public String toString()
		{
			return label;
		}
	}
	
	//--------------- TRANSMISSION ----------------
	
	public enum Transmission
	{
		UNKNOWN("Select a transmission..."),
		MANUAL("Manual"),
		AUTOMATIC("Automatic");
		
		private final String label;
		
		Transmission(String label)
		{
			this.label = label;
		}
		
		@Override
		public String toString()
		{
			return label;
		}
	}
	
	//*****************************************************
	//********************* CONSTANTS *********************
	//*****************************************************
	
	//--------------- INTEGERS ----------------
	
	public static final int MIN_MILEAGE = 0;
	public static final int MAX_MILEAGE = 500000;
	public static final int MIN_MPG = 10;
	public static final int MAX_MPG = 150;
	public static final int MIN_YEAR = 1980;
	public static final int MAX_YEAR = Year.now().getValue() + 1;
	
	//--------------- DOUBLES ----------------
	
	public static final double MIN_PRICE = 500.0;
	public static final double MAX_PRICE = 200000.0;
	
	//--------------- INTEGER OBJECT ARRAYS ---------------
	
	public static final Integer[] CYLINDER_OPTIONS = {0, 3, 4, 5, 6, 8, 10, 12};
	public static final Integer[] PASSENGER_OPTIONS = {0, 2, 4, 5, 6, 7, 8, 9, 12, 15};
	
	//*****************************************************
	//********************* VARIABLES *********************
	//*****************************************************
	
	private String feedback;
	
	private int cylCt;
	private int mileage;
	private int mpgCity;
	private int mpgHwy;
	private int passCt;
	private int year;
	private double msrp;
	private double price;
	private String vin;
	private String imageFileName;
	
	private Make make;
	private Model model;
	private Color color;
	private Drivetrain drTrain;
	private FuelType fuelType;
	private Transmission trans;
	
	//***************************************************************
	//********************* DEFAULT CONSTRUCTOR *********************
	//***************************************************************
	
	public Car()
	{
		this.feedback = "";
		
		this.cylCt = 0;
		this.mileage = 0;
		this.mpgCity = 0;
		this.mpgHwy = 0;
		this.passCt = 0;
		this.year = 0;
		this.msrp = 0.0;
		this.price = 0.0;
		this.vin = "";
		this.imageFileName = "";
		
		this.make = Make.UNKNOWN;
		this.model = Model.UNKNOWN;
		this.color = Color.UNKNOWN;
		this.drTrain = Drivetrain.UNKNOWN;
		this.fuelType = FuelType.UNKNOWN;
		this.trans = Transmission.UNKNOWN;
	}
	
	//*****************************************************************
	//********************* SETTER/GETTER METHODS *********************
	//*****************************************************************
	
	//--------------- FEEDBACK ---------------
	
	public String getFeedback()
	{
		return this.feedback;
	}
	
	//--------------- CYLINDER COUNT ---------------
	
	public void setCylCt(int cylCt)
	{
		if(Validation.isOneOf(cylCt, CYLINDER_OPTIONS))
		{
			this.cylCt = cylCt;
		}
		else
		{
			this.feedback += "ERROR: Cylinder count invalid.\n";
		}
	}
	
	public int getCylCt()
	{
		return this.cylCt;
	}
	
	//--------------- MILEAGE ---------------
	
	public void setMileage(int mileage)
	{
		if(Validation.isIntBetween(mileage, MIN_MILEAGE, MAX_MILEAGE))
		{
			this.mileage = mileage;
		}
		else
		{
			this.feedback += "ERROR: Vehicle mileage must be between " + MIN_MILEAGE + " - " + MAX_MILEAGE + ".\n";
		}
	}
	
	public int getMileage()
	{
		return this.mileage;
	}
	
	//--------------- MPG CITY ---------------
	
	public void setMPGCity(int mpg)
	{
		if(Validation.isIntBetween(mpg, MIN_MPG, MAX_MPG))
		{
			this.mpgCity = mpg;
		}
		else
		{
			this.feedback += "ERROR: City MPG must be between " + MIN_MPG + " - " + MAX_MPG + ".\n";
		}
	}
	
	public int getMPGCity()
	{
		return mpgCity;
	}
	
	//--------------- MPG Highway ---------------
	
	public void setMPGHwy(int mpg)
	{
		if(Validation.isIntBetween(mpg, MIN_MPG, MAX_MPG))
		{
			this.mpgHwy = mpg;
		}
		else
		{
			this.feedback += "ERROR: Highway MPG must be between " + MIN_MPG + " - " + MAX_MPG + ".\n";
		}
	}
	
	public int getMPGHwy()
	{
		return mpgHwy;
	}
	
	//--------------- PASSENGER COUNT ---------------
	
	public void setPassCt(int passCt)
	{
		if(Validation.isOneOf(passCt, PASSENGER_OPTIONS))
		{
			this.passCt = passCt;
		}
		else
		{
			this.feedback += "ERROR: Passenger count invalid.\n";
		}
	}
	
	public int getPassCt()
	{
		return this.passCt;
	}
	
	//--------------- YEAR ---------------
	
	public void setYear(int year)
	{
		if(Validation.isIntBetween(year, MIN_YEAR, MAX_YEAR))
		{
			this.year = year;
		}
		else
		{
			this.feedback += "ERROR: Vehicle year must be between " + MIN_YEAR + " and " + MAX_YEAR + ".\n";
		}
	}
	
	public int getYear()
	{
		return this.year;
	}
	
	//--------------- MSRP ---------------
	
	public void setMSRP(double msrp)
	{
		if(Validation.isDoubleBetween(msrp, MIN_PRICE, MAX_PRICE))
		{
			this.msrp = msrp;
		}
		else
		{
			this.feedback += String.format("ERROR: Vehicle MSRP must be between $%.2f - $%.2f.\n", MIN_PRICE, MAX_PRICE);
		}
	}
	
	public double getMSRP()
	{
		return this.msrp;
	}
	
	//--------------- PRICE ---------------
	
	public void setPrice(double price)
	{
		if(Validation.isDoubleBetween(price, MIN_PRICE, MAX_PRICE))
		{
			this.price = price;
		}
		else
		{
			this.feedback += String.format("ERROR: Vehicle pricing must be between $%.2f - $%.2f.\n", MIN_PRICE, MAX_PRICE);
		}
	}
	
	public double getPrice()
	{
		return this.price;
	}
	
	//--------------- MAKE ---------------
	
	public void setMake(Make make)
	{
		if(make != null && make != Make.UNKNOWN)
		{
			this.make = make;
		}
		else
		{
			feedback += "ERROR: Please select a make.\n";
		}
	}
	
	public Make getMake()
	{
		return this.make;
	}
	
	//--------------- MODEL ---------------
	
	public void setModel(Model model)
	{
		if(model != null && model != Model.UNKNOWN)
		{
			this.model = model;
		}
		else
		{
			feedback += "ERROR: Please select a model.\n";
		}
	}
	
	public Model getModel()
	{
		return this.model;
	}
	
	//--------------- VIN ---------------
	
	public void setVIN(String vin)
	{
		if(Validation.isAlphanumeric(vin) && Validation.isExactLength(vin, 17))
		{
			this.vin = vin;
		}
		else
		{
			feedback += "ERROR: VIN must be alphanumeric and contain exactly 17 characters.\n";
		}
	}
	
	public String getVIN()
	{
		return this.vin;
	}
	
	//--------------- COLOR ---------------
	
	public void setColor(Color color)
	{
		if(color != null && color != Color.UNKNOWN)
		{
			this.color = color;
		}
		else
		{
			feedback += "ERROR: Please select a color.\n";
		}
	}
	
	public Color getColor()
	{
		return this.color;
	}
	
	//--------------- DRIVETRAIN ---------------
	
	public void setDrivetrain(Drivetrain drTrain)
	{
		if(drTrain != null && drTrain != Drivetrain.UNKNOWN)
		{
			this.drTrain = drTrain;
		}
		else
		{
			feedback += "ERROR: Please select a drivetrain.\n";
		}
	}
	
	public Drivetrain getDrivetrain()
	{
		return this.drTrain;
	}
	
	//--------------- FUEL TYPE ---------------
	
	public void setFuelType(FuelType fuelType)
	{
		if(fuelType != null && fuelType != FuelType.UNKNOWN)
		{
			this.fuelType = fuelType;
		}
		else
		{
			feedback += "ERROR: Please select a fuel type.\n";
		}
	}
	
	public FuelType getFuelType()
	{
		return this.fuelType;
	}
	
	//--------------- TRANSMISSION ---------------
	
	public void setTransmission(Transmission trans)
	{
		if(trans != null && trans != Transmission.UNKNOWN)
		{
			this.trans = trans;
		}
		else
		{
			feedback += "ERROR: Please select a transmission.\n";
		}
	}
	
	public Transmission getTransmission()
	{
		return this.trans;
	}
	
	public void setImage(String fileName)
	{
		this.imageFileName = fileName;
	}
	
	public String getImage()
	{
		return this.imageFileName;
	}
	
	//************************************************************
	//********************* FILE I/O METHODS *********************
	//************************************************************

	//--------------- CONVERT TO CSV ---------------

	public String toCarCSV()
	{
		return 	this.getMake().name() + "," +
				this.getModel().name() + "," +
				Integer.toString(this.getYear()) + "," +
				this.getVIN() + "," +
				this.getMileage() + "," +
				Integer.toString(this.getCylCt()) + "," +
				Integer.toString(this.getPassCt()) + "," +
				Integer.toString(this.getMPGCity()) + "," +
				Integer.toString(this.getMPGHwy()) + "," +
				Double.toString(this.getMSRP()) + "," +
				Double.toString(this.getPrice()) + "," +
				this.getColor().name() + "," +
				this.getDrivetrain().name() + "," +
				this.getFuelType().name() + "," +
				this.getTransmission().name() + "," + 
				this.getImage();
					
	}
	
	//--------------- PARSE ONE CAR ---------------
	
	public static Car parseOneCar(String carCSV)
	{
		Car carData = new Car();
		
		if(carCSV.length() > 0)
		{
			int pos1 = 0;
			int pos2 = carCSV.indexOf(",");
			carData.setMake(Make.valueOf(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setModel(Model.valueOf(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setYear(Integer.parseInt(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setVIN(carCSV.substring(pos1, pos2));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setMileage(Integer.parseInt(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setCylCt(Integer.parseInt(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setPassCt(Integer.parseInt(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setMPGCity(Integer.parseInt(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setMPGHwy(Integer.parseInt(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setMSRP(Double.parseDouble(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setPrice(Double.parseDouble(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setColor(Color.valueOf(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setDrivetrain(Drivetrain.valueOf(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setFuelType(FuelType.valueOf(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setTransmission(Transmission.valueOf(carCSV.substring(pos1, pos2)));
			
			pos1 = pos2 + 1;
			pos2 = carCSV.indexOf(",", pos1);
			carData.setImage(carCSV.substring(pos1));
		}
		
		return carData;
	}
	
	
	//--------------- PARSE ARRAY OF CARS ---------------
	
	public static Car[] parseArrayOfCars(String[] carCSVArray)
	{
		Car[] carData = new Car[carCSVArray.length];
		
		for(int i = 0; i < carCSVArray.length; i++)
		{
			if(carCSVArray[i].length() > 0)
			{
				Car carCSV = parseOneCar(carCSVArray[i]);
				
				if(carCSV != null)
				{
					carData[i] = carCSV;
				}
			}
		}
		
		return carData;
	}
}