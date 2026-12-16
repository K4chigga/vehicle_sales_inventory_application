//Jamian Cardona
//CSCI211 Computer Programming & Design

package final_project;

import java.util.Map;
import java.util.EnumMap;

public class ModelCatalog
{
	public static class ModelSpec	//Holds the options that are valid for one model (static so it can be created without a ModelCatalog object).
	{
		final Integer[] cylinders;
		final Integer[] passengers;
		final Car.Drivetrain[] drivetrains;
		final Car.FuelType[] fuelTypes;
		final Car.Transmission[] transmissions;
		
		ModelSpec
		(
			Integer[] cylinders,
			Integer[] passengers,
			Car.Drivetrain[] drivetrains,
			Car.FuelType[] fuelTypes,
			Car.Transmission[] transmissions
		)
		{
			this.cylinders = cylinders;
			this.passengers = passengers;
			this.drivetrains = drivetrains;
			this.fuelTypes = fuelTypes;
			this.transmissions = transmissions;
		}
	}
	
	private static final Map<Car.Make, Car.Model[]> MODELS_BY_MAKE = new EnumMap<>(Car.Make.class);	//Make -> its models.
	private static final Map<Car.Model, ModelSpec> MODEL_SPECS = new EnumMap<>(Car.Model.class);	//Model -> its valid options.
	
	private static Integer[] ints(Integer... items) { return items; }						//Shortcut for building a number list.
	private static Car.Model[] models(Car.Model... items) { return items; }					//Shortcut for building a model list.
	private static Car.Drivetrain[] drivetrains(Car.Drivetrain... items) { return items; }	//Shortcut for building a drivetrain list.
	private static Car.FuelType[] fuels(Car.FuelType... items) { return items; }			//Shortcut for building a fuel type list.
	private static Car.Transmission[] trans(Car.Transmission... items) { return items; }	//Shortcut for building a transmission list.
	
	private static void spec(Car.Model model, Integer[] cyl, Integer[] pass, Car.Drivetrain[] drTrain,
							 Car.FuelType[] fuel, Car.Transmission[] trans)	//Shortcut for registering a model's options.
	{
		MODEL_SPECS.put(model, new ModelSpec(cyl, pass, drTrain, fuel, trans));
	}
	
	static
	{
		//Short names to keep the table below readable.
		
		Car.Drivetrain FWD = Car.Drivetrain.FWD;
		Car.Drivetrain RWD = Car.Drivetrain.RWD;
		Car.Drivetrain AWD = Car.Drivetrain.AWD;
		Car.Drivetrain FOUR_WD = Car.Drivetrain.FOUR_WD;
		
		Car.FuelType GAS = Car.FuelType.GASOLINE;
		Car.FuelType DIESEL = Car.FuelType.DIESEL;
		Car.FuelType HYBRID = Car.FuelType.HYBRID;
		Car.FuelType EV = Car.FuelType.ELECTRIC;
		
		Car.Transmission MANUAL = Car.Transmission.MANUAL;
		Car.Transmission AUTO = Car.Transmission.AUTOMATIC;
		
		//--------------- MODELS FOR EACH MAKE ---------------
		
		MODELS_BY_MAKE.put(Car.Make.BMW, models(Car.Model.I5, Car.Model.M3, Car.Model.X5));
		MODELS_BY_MAKE.put(Car.Make.CHEVROLET, models(Car.Model.BLAZER, Car.Model.CAMARO, Car.Model.IMPALA));
		MODELS_BY_MAKE.put(Car.Make.FORD, models(Car.Model.BRONCO, Car.Model.ESCAPE, Car.Model.F150));
		MODELS_BY_MAKE.put(Car.Make.HONDA, models(Car.Model.ACCORD, Car.Model.CIVIC, Car.Model.PILOT));
		MODELS_BY_MAKE.put(Car.Make.MAZDA, models(Car.Model.MAZDA3, Car.Model.CX5, Car.Model.CX9));
		MODELS_BY_MAKE.put(Car.Make.NISSAN, models(Car.Model.ALTIMA, Car.Model.PATHFINDER, Car.Model.ROGUE));
		MODELS_BY_MAKE.put(Car.Make.SUBARU, models(Car.Model.CROSSTREK, Car.Model.FORESTER, Car.Model.OUTBACK));
		MODELS_BY_MAKE.put(Car.Make.TESLA, models(Car.Model.MODEL3, Car.Model.MODELX, Car.Model.MODELY));
		MODELS_BY_MAKE.put(Car.Make.TOYOTA, models(Car.Model.CAMRY, Car.Model.COROLLA, Car.Model.RAV4));
		MODELS_BY_MAKE.put(Car.Make.VOLKSWAGEN, models(Car.Model.ATLAS, Car.Model.JETTA, Car.Model.TIGUAN));
		
		//--------------- VALID OPTIONS FOR EACH MODEL ---------------
		//spec(model, cylinders, passengers, drivetrains, fuel types, transmissions)
		
		//BMW
		spec(Car.Model.I5, ints(0), ints(5), drivetrains(RWD, AWD), fuels(EV), trans(AUTO));
		spec(Car.Model.M3, ints(6), ints(4, 5), drivetrains(RWD, AWD), fuels(GAS), trans(MANUAL, AUTO));
		spec(Car.Model.X5, ints(6, 8), ints(5, 7), drivetrains(AWD), fuels(GAS, HYBRID, DIESEL), trans(AUTO));
		
		//Chevrolet
		spec(Car.Model.BLAZER, ints(4, 6), ints(5), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		spec(Car.Model.CAMARO, ints(4, 6, 8), ints(4), drivetrains(RWD), fuels(GAS), trans(MANUAL, AUTO));
		spec(Car.Model.IMPALA, ints(4, 6), ints(5), drivetrains(FWD), fuels(GAS), trans(AUTO));
		
		//Ford
		spec(Car.Model.BRONCO, ints(4, 6), ints(4, 5), drivetrains(FOUR_WD), fuels(GAS), trans(MANUAL, AUTO));
		spec(Car.Model.ESCAPE, ints(3, 4), ints(5), drivetrains(FWD, AWD), fuels(GAS, HYBRID), trans(AUTO));
		spec(Car.Model.F150, ints(6, 8), ints(2, 5, 6), drivetrains(RWD, FOUR_WD), fuels(GAS, DIESEL, HYBRID), trans(AUTO));
		
		//Honda
		spec(Car.Model.ACCORD, ints(4), ints(5), drivetrains(FWD), fuels(GAS, HYBRID), trans(AUTO));
		spec(Car.Model.CIVIC, ints(4), ints(5), drivetrains(FWD), fuels(GAS, HYBRID), trans(MANUAL, AUTO));
		spec(Car.Model.PILOT, ints(6), ints(7, 8), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		
		//Mazda
		spec(Car.Model.MAZDA3, ints(4), ints(5), drivetrains(FWD, AWD), fuels(GAS), trans(MANUAL, AUTO));
		spec(Car.Model.CX5, ints(4), ints(5), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		spec(Car.Model.CX9, ints(4), ints(7), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		
		//Nissan
		spec(Car.Model.ALTIMA, ints(4), ints(5), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		spec(Car.Model.PATHFINDER, ints(6), ints(7, 8), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		spec(Car.Model.ROGUE, ints(3, 4), ints(5), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		
		//Subaru
		spec(Car.Model.CROSSTREK, ints(4), ints(5), drivetrains(AWD), fuels(GAS, HYBRID), trans(MANUAL, AUTO));
		spec(Car.Model.FORESTER, ints(4), ints(5), drivetrains(AWD), fuels(GAS), trans(AUTO));
		spec(Car.Model.OUTBACK, ints(4, 6), ints(5), drivetrains(AWD), fuels(GAS), trans(AUTO));
		
		//Tesla
		spec(Car.Model.MODEL3, ints(0), ints(5), drivetrains(RWD, AWD), fuels(EV), trans(AUTO));
		spec(Car.Model.MODELX, ints(0), ints(5, 6, 7), drivetrains(AWD), fuels(EV), trans(AUTO));
		spec(Car.Model.MODELY, ints(0), ints(5, 7), drivetrains(RWD, AWD), fuels(EV), trans(AUTO));
		
		//Toyota
		spec(Car.Model.CAMRY, ints(4, 6), ints(5), drivetrains(FWD, AWD), fuels(GAS, HYBRID), trans(AUTO));
		spec(Car.Model.COROLLA, ints(4), ints(5), drivetrains(FWD), fuels(GAS, HYBRID), trans(MANUAL, AUTO));
		spec(Car.Model.RAV4, ints(4), ints(5), drivetrains(FWD, AWD), fuels(GAS, HYBRID), trans(AUTO));
		
		//Volkswagen
		spec(Car.Model.ATLAS, ints(4, 6), ints(5, 7), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
		spec(Car.Model.JETTA, ints(4), ints(5), drivetrains(FWD), fuels(GAS), trans(MANUAL, AUTO));
		spec(Car.Model.TIGUAN, ints(4), ints(5, 7), drivetrains(FWD, AWD), fuels(GAS), trans(AUTO));
	}
	
	public static Car.Model[] getModels(Car.Make make) 	//Returns the models that belong to a make (an empty list if the make is unknown).
	{
		Car.Model[] found = MODELS_BY_MAKE.get(make);	//Look up the make's models.
		
		if(found == null)	//If the make has no models,...
		{
			return new Car.Model[0];	//give back an empty list.
		}
		
		return found;	//Otherwise, give back the make's models.
	}
	
	public static ModelSpec getSpec(Car.Model model) 	//Returns the valid options for a model (null if the model is unknown).
	{
		return MODEL_SPECS.get(model);	//Look up the model's options.
	}
}