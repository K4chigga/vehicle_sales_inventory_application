//Jamian Cardona
//CSCI211 Computer Programming & Design

package final_project;

//******************** IMPORT JAVA SWING LIBRARIES ********************

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Driver_swing
{
	//******************** CONSTANTS ********************
	
	private static final String IMAGE_FOLDER = "vehicle_images";		//Folder that holds the vehicle jpgs.
	private static final String DATA_FILE = "vehicle_inventory.csv";	//File that stores the vehicle data.
	private static final int IMAGE_WIDTH = 400;							//Largest width of the displayed image.
	private static final int IMAGE_HEIGHT = 300;						//Largest height of the displayed image.
	
	//******************** INITIALIZE SWING COMPONENTS ********************

	private JFrame mainFrame; 		//Body of the GUI window.
	private JLabel headerLabel; 	//Title of the GUI application.
	private JLabel feedbackLabel;	//Label to display feedback to the user.
	private JPanel controlPanel;	//Panel to display controlling buttons.
	private JPanel formPanel;		//Panel to display data and info.
	private JLabel vehicleImage;	//Label to display the vehicle's image.
	
	//Form inputs (fields so that every button and method can reach them).
	
	private JTextField txtCtr;							//Text field to display which car is being shown.
	private JSpinner spinYear;							//Spinner to pick the year.
	private JComboBox<Car.Make> boxMake;				//Dropdown to pick the make.
	private JComboBox<Car.Model> boxModel;				//Dropdown to pick the model.
	private JTextField txtVIN;							//Text field for the VIN.
	private JTextField txtMileage;						//Text field for the mileage.
	private JComboBox<Integer> boxCylCt;				//Dropdown to pick the cylinder count.
	private JComboBox<Integer> boxPassCt;				//Dropdown to pick the passenger count.
	private JTextField txtMPGCity;						//Text field for the city MPG.
	private JTextField txtMPGHwy;						//Text field for the highway MPG.
	private JTextField txtMSRP;							//Text field for the MSRP.
	private JTextField txtPrice;						//Text field for the price.
	private JComboBox<Car.Color> boxColor;				//Dropdown to pick the color.
	private JComboBox<Car.Drivetrain> boxDrTrain;		//Dropdown to pick the drivetrain.
	private JComboBox<Car.FuelType> boxFuelType;		//Dropdown to pick the fuel type.
	private JComboBox<Car.Transmission> boxTrans;		//Dropdown to pick the transmission.
	private JTextField txtImage;						//Text field for the image file name.
	
	private int carCtr;			//Counter to track displayed data.
	private Car[] loadedCars; 	//Array of people loaded into the program.
	
	public Driver_swing() 	//Default constructor for preparing the GUI window.
	{
		carCtr = 0;			//Set initial person counter to 0.
		prepareBasicGUI(); 	//Call prepareBasicGUI().
	}
	
	private void prepareBasicGUI() 	//Creates a standard body for the GUI window.
	{
		mainFrame = new JFrame("Java SWING");
		mainFrame.setSize(1000, 700);
		mainFrame.setLayout(new BorderLayout(10, 10));		//Gaps between regions.
		mainFrame.setLocationRelativeTo(null);				//Center the window on screen.

		headerLabel = new JLabel("", JLabel.CENTER);
		headerLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
		feedbackLabel = new JLabel("", JLabel.CENTER);
		feedbackLabel.setPreferredSize(new Dimension(900, 60));

		controlPanel = new JPanel(new GridLayout(2, 1, 0, 8));	//Create controlPanel with two rows (navigation on top, update and delete below).

		formPanel = new JPanel(new GridLayout(18, 2, 10, 8));					//Gaps between rows and columns.
		formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));	//Padding around the form.

		//Photo area, scaled so it always fits.
		vehicleImage = new JLabel("No image", JLabel.CENTER);	//Shows the image named in the file name field.

		//Left side: photo on top, navigation buttons underneath.
		JPanel leftPanel = new JPanel(new BorderLayout(0, 10));
		leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
		leftPanel.setPreferredSize(new Dimension(440, 0));
		leftPanel.add(vehicleImage, BorderLayout.CENTER);
		leftPanel.add(controlPanel, BorderLayout.SOUTH);
		
		Color pageBg = new Color(245, 246, 248);		//Off-white for the form.
		Color sideBg = new Color(232, 235, 240);		//Slightly darker for the photo side.
		Color headerBg = new Color(33, 47, 66);			//Dark navy for the header.

		mainFrame.getContentPane().setBackground(pageBg);
		formPanel.setBackground(pageBg);
		leftPanel.setBackground(sideBg);
		controlPanel.setBackground(sideBg);

		headerLabel.setOpaque(true);							//Labels are transparent by default.
		headerLabel.setBackground(headerBg);
		headerLabel.setForeground(Color.WHITE);
		headerLabel.setPreferredSize(new Dimension(900, 60));
		
		mainFrame.addWindowListener 	//Event listener that constantly checks if the window is closed.
		(
			new WindowAdapter()
			{
				public void windowClosing(WindowEvent e)	//Define an action for when the window is closed.
				{
					System.exit(0);	//Terminate the program.
				}
			}
		);

		//******************** ADD DEFINED COMPONENTS TO MAINFRAME ********************

		mainFrame.add(headerLabel, BorderLayout.NORTH);
		mainFrame.add(leftPanel, BorderLayout.WEST);
		mainFrame.add(formPanel, BorderLayout.CENTER);
		mainFrame.add(feedbackLabel, BorderLayout.SOUTH);
		
		mainFrame.setVisible(true);
	}
	
	private void createImplementGUI() 	//Creates a specific version of our standard GUI.
	{
		headerLabel.setText("Vehicle Sales Inventory"); 	//Set GUI title.
		
		//******************** DEFINE DATA LABELS ********************
		
		JLabel lblCtr = new JLabel("Car #:");
		JLabel lblMake = new JLabel("Make:");
		JLabel lblModel = new JLabel("Model:");
		JLabel lblYear = new JLabel("Year:");
		JLabel lblVIN = new JLabel("VIN:");
		JLabel lblMileage = new JLabel("Mileage:");
		JLabel lblCylCt = new JLabel("Cylinder Count:");
		JLabel lblPassCt = new JLabel("Passenger Count:");
		JLabel lblMPGCity = new JLabel("MPG City:");
		JLabel lblMPGHwy = new JLabel("MPG Highway:");
		JLabel lblMSRP = new JLabel("MSRP ($):");
		JLabel lblPrice = new JLabel("Price ($):");
		JLabel lblColor = new JLabel("Color:");
		JLabel lblDrTrain = new JLabel("Drivetrain:");
		JLabel lblFuelType = new JLabel("Fuel Type:");
		JLabel lblTrans = new JLabel("Transmission:");
		JLabel lblImage = new JLabel("Image File Name:");
		
		//******************** DEFINE DATA TEXT FIELDS ********************
		
		txtCtr = new JTextField(25);		//Create the text field that shows which car is displayed.
		txtCtr.setEditable(false);			//Stop the user from typing in the counter.
		txtCtr.setText("No cars loaded");	//Show that no cars have been loaded yet.

		SpinnerNumberModel spinnerModel = new SpinnerNumberModel(2020, Car.MIN_YEAR, Car.MAX_YEAR, 1);	//Create a year range that starts at 2020.
		spinYear = new JSpinner(spinnerModel);															//Create the year spinner from that range.

		boxMake = new JComboBox<>(Car.Make.values());	//Create the make box with every make.

		boxModel = new JComboBox<>(modelsFor(Car.Make.UNKNOWN));	//Create the model box, empty until a make is chosen.

		txtVIN = new JTextField(25);		//Create the VIN text field.
		txtMileage = new JTextField(25);	//Create the mileage text field.

		boxCylCt = new JComboBox<>();	//Create the cylinder box, filled once a model is chosen.
		boxPassCt = new JComboBox<>();	//Create the passenger box, filled once a model is chosen.

		txtMPGCity = new JTextField(25);	//Create the city MPG text field.
		txtMPGHwy = new JTextField(25);		//Create the highway MPG text field.
		txtMSRP = new JTextField(25);		//Create the MSRP text field.
		txtPrice = new JTextField(25);		//Create the price text field.

		boxColor = new JComboBox<>(Car.Color.values());		//Create the color box with every color.
		boxDrTrain = new JComboBox<>();						//Create the drivetrain box, filled once a model is chosen.
		boxFuelType = new JComboBox<>();					//Create the fuel type box, filled once a model is chosen.
		boxTrans = new JComboBox<>();						//Create the transmission box, filled once a model is chosen.

		txtImage = new JTextField(25);		//Create the text field for the name of an image in the image folder (example: corolla.png).
		
		txtImage.addActionListener 	//Pressing Enter previews the image that was typed.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					showImage(txtImage.getText().trim());
				}
			}
		);
		
		txtImage.addFocusListener 	//Leaving the field previews the image that was typed.
		(
			new FocusAdapter()
			{
				public void focusLost(FocusEvent e)
				{
					showImage(txtImage.getText().trim());
				}
			}
		);
		
		boxModel.setEnabled(false);		//Model stays locked until a make is chosen.
		refreshModelOptions(boxModel, boxCylCt, boxPassCt, boxDrTrain, boxFuelType, boxTrans);	//Lock the rest until a model is chosen.
		
		//******************** DEFINE DROPDOWN EVENTS ********************
		
		//--------------- MAKE BOX ---------------
		
		boxMake.addActionListener 	//Event listener that constantly checks if the make changes.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the make changes.
				{
					Car.Make selected = (Car.Make)boxMake.getSelectedItem();
					
					boxModel.setModel(new DefaultComboBoxModel<>(modelsFor(selected)));		//Only show that make's models.
					boxModel.setEnabled(selected != null && selected != Car.Make.UNKNOWN);
					
					refreshModelOptions(boxModel, boxCylCt, boxPassCt, boxDrTrain, boxFuelType, boxTrans);	//New make, so no model yet.
				}
			}
		);
		
		//--------------- MODEL BOX ---------------
		
		boxModel.addActionListener 	//Event listener that constantly checks if the model changes.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the model changes.
				{
					refreshModelOptions(boxModel, boxCylCt, boxPassCt, boxDrTrain, boxFuelType, boxTrans);	//Only show what that model comes with.
				}
			}
		);
		
		//******************** DEFINE ACTION BUTTONS ********************
		
		//--------------- SUBMIT BUTTON ----------------
		
		JButton submitButton = new JButton("Submit");					//Create submit button.
		submitButton.setHorizontalAlignment(SwingConstants.CENTER); 	//Set submit button alignement to center.
		
		submitButton.addActionListener 	//Event listener that contstantly checks if the button is clicked.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the button is clicked.
				{
					Car inputCar = readCarFromForm(); 	//Create a car from the data in the form.

					String imageError = imageProblem(txtImage.getText().trim());	//Check the image file name (empty means the image is fine or not used).

					if(!inputCar.getFeedback().contains("ERROR") && imageError.isEmpty()) 	//If feedback does not contain an error,...
					{
						String inputData = inputCar.toCarCSV();							//Convert the car to one line of CSV.
						String feedback = FileIO.appendToFile(inputData, DATA_FILE);	//Add that line to the end of the file.
						feedbackLabel.setText(feedback);								//Tell the status label how the file update went.
	
						loadData();	//Reload every car from the file.
	
						if(loadedCars != null)	//If cars were loaded,...
						{
							carCtr = loadedCars.length - 1;		//Move to the car that was just added (the last one).
							showCurrentCar();					//Show that car in the form.
						}
					}
					else 	//Otherwise,...
					{
						feedbackLabel.setText(inputCar.getFeedback() + imageError); 	//tell status label to flag bad data and display error(s).
					}
				}
			}
		);
		
		//---------------- CLEAR DATA BUTTON ----------------
		
		JButton clearButton = new JButton("Clear");					//Create clear data button
		clearButton.setHorizontalAlignment(SwingConstants.CENTER); 	//Set clear data button allignment to center.
		
		clearButton.addActionListener 	//Event listener that constantly checks for when the button is clicked.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the button is clicked.
				{
					clearForm();	//Empty the form and forget the loaded cars.

					feedbackLabel.setText("");	//Empty the status label.
				}
			}
		);
		
		//---------------- PREVIOUS BUTTON ----------------
		
		JButton previousButton = new JButton("<<");						//Create previous data button
		previousButton.setHorizontalAlignment(SwingConstants.CENTER); 	//Set previous data button allignment to center.
		
		previousButton.addActionListener 	//Event listener that constantly checks for when the button is clicked.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the button is clicked.
				{
					if(loadedCars != null)
					{
						carCtr--;
						
						if(carCtr < 0)
						{
							carCtr = 0;
						}
						
						showCurrentCar();	//Show the car at this position in the form.
					}
					else
					{
						feedbackLabel.setText("ERROR: Load data first.");
					}
				}
			}
		);
		
		//---------------- NEXT BUTTON ----------------
		
		JButton nextButton = new JButton(">>");						//Create next data button
		nextButton.setHorizontalAlignment(SwingConstants.CENTER); 	//Set next data button allignment to center.
		
		nextButton.addActionListener 	//Event listener that constantly checks for when the button is clicked.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the button is clicked.
				{
					if(loadedCars != null)
					{
						carCtr++;
						
						if(carCtr >= loadedCars.length)
						{
							carCtr = loadedCars.length - 1;
						}
						
						showCurrentCar();	//Show the car at this position in the form.
					}
					else
					{
						feedbackLabel.setText("ERROR: Load data first.");
					}
				}
			}
		);
		
		//---------------- LOAD DATA BUTTON ----------------
		
		JButton loadButton = new JButton("Load");					//Create load data button
		loadButton.setHorizontalAlignment(SwingConstants.CENTER); 	//Set load data button allignment to center.
		
		loadButton.addActionListener 	//Event listener that constantly checks for when the button is clicked.
		(
			new ActionListener()
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the button is clicked.
				{
					loadData();
					
					if(loadedCars != null)
					{
						carCtr = 0;
						
						showCurrentCar();	//Show the car at this position in the form.
						
						feedbackLabel.setText("SUCCESS");
					}
					else
					{
						feedbackLabel.setText("ERROR: No vehicles found in the file.");	//tell status label that no vehicles were found.
					}
				}
			}
		);
		
		//---------------- UPDATE BUTTON ----------------

		JButton updateButton = new JButton("Update");					//Create update button.
		updateButton.setHorizontalAlignment(SwingConstants.CENTER); 	//Set update button allignment to center.

		updateButton.addActionListener 	//Event listener that constantly checks for when the button is clicked.
		(
			new ActionListener()	//Create the action that runs when the button is clicked.
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the button is clicked.
				{
					if(loadedCars != null)	//If cars have been loaded,...
					{
						Car updatedCar = readCarFromForm();	//Create a car from the data currently in the form.
				
						String imageError = imageProblem(txtImage.getText().trim());	//Check the image file name (empty means the image is fine or not used).
				
						if(!updatedCar.getFeedback().contains("ERROR") && imageError.isEmpty())	//If feedback does not contain an error,...
						{
							Car[] updatedCars = loadedCars.clone();		//Copy the loaded cars so nothing changes unless the file is saved.
							updatedCars[carCtr] = updatedCar;			//Swap the updated car in at the current position.
					
							if(saveCars(updatedCars))	//If the file was rewritten with the updated car,...
							{
								loadedCars = updatedCars;					//Use the updated list of cars.
								showCurrentCar();							//Show the saved car in the form.
								feedbackLabel.setText("Vehicle updated.");	//Tell the status label the car was updated.
							}
							else 	//Otherwise,...
							{
								feedbackLabel.setText("ERROR: Could not update the file.");	//tell status label the file could not be written.
							}
						}
						else 	//Otherwise,...
						{
							feedbackLabel.setText(updatedCar.getFeedback() + imageError);	//tell status label to flag bad data and display error(s).
						}
					}
					else 	//Otherwise,...
					{
						feedbackLabel.setText("ERROR: Load data first.");	//tell status label to load data first.
					}
				}
			}
		);

		//---------------- DELETE BUTTON ----------------

		JButton deleteButton = new JButton("Delete");					//Create delete button.
		deleteButton.setHorizontalAlignment(SwingConstants.CENTER); 	//Set delete button allignment to center.

		deleteButton.addActionListener 	//Event listener that constantly checks for when the button is clicked.
		(
			new ActionListener()	//Create the action that runs when the button is clicked.
			{
				public void actionPerformed(ActionEvent e) 	//Define an action for when the button is clicked.
				{
					if(loadedCars != null)	//If cars have been loaded,...
					{
						Car current = loadedCars[carCtr];	//Get the car that is currently shown.
				
						int choice = JOptionPane.showConfirmDialog(mainFrame, "Delete this vehicle?\n" + current.getYear() + " " + current.getMake() + " " + current.getModel() + " (VIN: " + current.getVIN() + ")", "Delete Vehicle", JOptionPane.YES_NO_OPTION);	//Ask the user to confirm the delete.
				
						if(choice == JOptionPane.YES_OPTION)	//If the user confirms,...
						{
							Car[] remainingCars = new Car[loadedCars.length - 1];	//Create an array with room for every car except the deleted one.
							int index = 0;											//Position to fill in the new array.
					
							for(int i = 0; i < loadedCars.length; i++)	//Go through every loaded car.
							{
								if(i != carCtr)	//If this is not the car being deleted,...
								{
									remainingCars[index] = loadedCars[i];	//Keep it.
									index++;								//Move to the next position.
								}
							}
					
							if(saveCars(remainingCars))	//If the file was rewritten without the deleted car,...
							{
								if(remainingCars.length > 0)	//If cars remain,...
								{
									loadedCars = remainingCars;	//Use the shorter list of cars.
							
									if(carCtr >= loadedCars.length)	//If the last car was deleted,...
									{
										carCtr = loadedCars.length - 1;	//step back to the new last car.
									}
							
									showCurrentCar();	//Show the car that is now at this position.
								}
								else 	//Otherwise,...
								{
									clearForm();	//no cars remain, so empty the form.
								}
						
								feedbackLabel.setText("Vehicle deleted.");	//Tell the status label the car was deleted.
							}
							else 	//Otherwise,...
							{
								feedbackLabel.setText("ERROR: Could not update the file.");	//tell status label the file could not be written.
							}
						}
					}
					else 	//Otherwise,...
					{
						feedbackLabel.setText("ERROR: Load data first.");	//tell status label to load data first.
					}
				}
			}
		);

		//******************** ADD DEFINED COMPONENTS TO APPROPRIATE MAINFRAME COMPONENTS ********************
		
		//--------------- CONTROL PANEL BUTTONS ---------------
		
		JPanel navPanel = new JPanel(new GridLayout(1, 3, 5, 0));		//Create the top row, which holds three equal-width buttons.
		JPanel actionPanel = new JPanel(new GridLayout(1, 2, 5, 0));	//Create the bottom row, which holds two equal-width buttons.
		
		navPanel.setOpaque(false);		//Let the control panel's background color show through the top row.
		actionPanel.setOpaque(false);	//Let the control panel's background color show through the bottom row.
		
		navPanel.add(previousButton);	//Add the previous button to the top row.
		navPanel.add(loadButton);		//Add the load button to the top row.
		navPanel.add(nextButton);		//Add the next button to the top row.
		
		actionPanel.add(updateButton);	//Add the update button to the bottom row.
		actionPanel.add(deleteButton);	//Add the delete button to the bottom row.
		
		controlPanel.add(navPanel);		//Add the top row to the control panel.
		controlPanel.add(actionPanel);	//Add the bottom row to the control panel.
		
		//--------------- FORM PANEL INFO/DATA ---------------
		
		formPanel.add(lblCtr);
		formPanel.add(txtCtr);
		formPanel.add(lblYear);
		formPanel.add(spinYear);
		formPanel.add(lblMake);
		formPanel.add(boxMake);
		formPanel.add(lblModel);
		formPanel.add(boxModel);
		formPanel.add(lblVIN);
		formPanel.add(txtVIN);
		formPanel.add(lblMileage);
		formPanel.add(txtMileage);
		formPanel.add(lblCylCt);
		formPanel.add(boxCylCt);
		formPanel.add(lblPassCt);
		formPanel.add(boxPassCt);
		formPanel.add(lblMPGCity);
		formPanel.add(txtMPGCity);
		formPanel.add(lblMPGHwy);
		formPanel.add(txtMPGHwy);
		formPanel.add(lblMSRP);
		formPanel.add(txtMSRP);
		formPanel.add(lblPrice);
		formPanel.add(txtPrice);
		formPanel.add(lblColor);
		formPanel.add(boxColor);
		formPanel.add(lblDrTrain);
		formPanel.add(boxDrTrain);
		formPanel.add(lblFuelType);
		formPanel.add(boxFuelType);
		formPanel.add(lblTrans);
		formPanel.add(boxTrans);
		formPanel.add(lblImage);
		formPanel.add(txtImage);
		
		//--------------- FORM PANEL BUTTONS ---------------
		
		formPanel.add(clearButton);
		formPanel.add(submitButton);
		
		mainFrame.setVisible(true); 	//Set visibility of window to true.
	}
	
	//******************** FORM DISPLAY METHODS ********************

	private void showCurrentCar() 	//Fills the form, counter, and image with the car at carCtr.
	{
		//Make and model must be set before the boxes that depend on them.
	
		boxMake.setSelectedItem(loadedCars[carCtr].getMake());		//Make
		boxModel.setSelectedItem(loadedCars[carCtr].getModel());	//Model
	
		spinYear.setValue(loadedCars[carCtr].getYear());						//Year
		txtVIN.setText(loadedCars[carCtr].getVIN());							//VIN
		txtMileage.setText(Integer.toString(loadedCars[carCtr].getMileage()));	//Mileage
		boxCylCt.setSelectedItem(loadedCars[carCtr].getCylCt());				//Cylinder Count
		boxPassCt.setSelectedItem(loadedCars[carCtr].getPassCt());				//Passenger Count
		txtMPGCity.setText(Integer.toString(loadedCars[carCtr].getMPGCity()));	//MPG City
		txtMPGHwy.setText(Integer.toString(loadedCars[carCtr].getMPGHwy()));	//MPG Highway
		txtMSRP.setText(Double.toString(loadedCars[carCtr].getMSRP()));			//MSRP
		txtPrice.setText(Double.toString(loadedCars[carCtr].getPrice()));		//Price
		boxColor.setSelectedItem(loadedCars[carCtr].getColor());				//Color
		boxDrTrain.setSelectedItem(loadedCars[carCtr].getDrivetrain());			//Drivetrain
		boxFuelType.setSelectedItem(loadedCars[carCtr].getFuelType());			//Fuel Type
		boxTrans.setSelectedItem(loadedCars[carCtr].getTransmission());			//Transmission
		txtImage.setText(loadedCars[carCtr].getImage());						//Image File Name
		showImage(loadedCars[carCtr].getImage());								//Image
	
		txtCtr.setText((carCtr + 1) + " of " + loadedCars.length);	//Counter (the position is shown starting from 1).
	}

	private void clearForm() 	//Empties the form and forgets the loaded cars.
	{
		carCtr = 0;			//Reset car counter to 0.
		loadedCars = null;	//Forget the loaded cars.
	
		//Set all text fields to empty strings.
	
		txtCtr.setText("No cars loaded");			//Counter
		boxMake.setSelectedItem(Car.Make.UNKNOWN);	//Make (this also resets the model box and the boxes that depend on it).
		boxModel.setSelectedItem(null);				//Model
		spinYear.setValue(2020);					//Year
		txtVIN.setText("");							//VIN
		txtMileage.setText("");						//Mileage
		boxCylCt.setSelectedItem(null);				//Cylinder Count
		boxPassCt.setSelectedItem(null);			//Passenger Count
		txtMPGCity.setText("");						//MPG City
		txtMPGHwy.setText("");						//MPG Highway
		txtMSRP.setText("");						//MSRP
		txtPrice.setText("");						//Price
		boxColor.setSelectedItem(null);				//Color
		boxDrTrain.setSelectedItem(null);			//Drivetrain
		boxFuelType.setSelectedItem(null);			//Fuel Type
		boxTrans.setSelectedItem(null);				//Transmission
		txtImage.setText("");						//Image File Name
		showImage("");								//Image
	}

	private Car readCarFromForm() 	//Creates a car from whatever is currently in the form.
	{
		Car formCar = new Car(); 	//Create an instance of car.
	
		//Set temp car data to the form fields.
	
		formCar.setYear((Integer)spinYear.getValue());							//Year
		formCar.setMake((Car.Make)boxMake.getSelectedItem());					//Make
		formCar.setModel((Car.Model)boxModel.getSelectedItem());				//Model
		formCar.setVIN(txtVIN.getText());										//VIN
		formCar.setMileage(toInt(txtMileage.getText()));						//Mileage
		formCar.setCylCt(comboToInt(boxCylCt));									//Cylinder Count
		formCar.setPassCt(comboToInt(boxPassCt));								//Passenger Count
		formCar.setMPGCity(toInt(txtMPGCity.getText()));						//MPG City
		formCar.setMPGHwy(toInt(txtMPGHwy.getText()));							//MPG Highway
		formCar.setMSRP(toDouble(txtMSRP.getText()));							//MSRP
		formCar.setPrice(toDouble(txtPrice.getText()));							//Price
		formCar.setColor((Car.Color)boxColor.getSelectedItem());				//Color
		formCar.setDrivetrain((Car.Drivetrain)boxDrTrain.getSelectedItem());	//Drivetrain
		formCar.setFuelType((Car.FuelType)boxFuelType.getSelectedItem());		//Fuel Type
		formCar.setTransmission((Car.Transmission)boxTrans.getSelectedItem());	//Transmission
		formCar.setImage(txtImage.getText().trim());							//Image File Name
	
		return formCar;	//Give back the car (its feedback holds any errors).
	}

	//******************** FILE METHODS ********************

	private boolean saveCars(Car[] cars) 	//Rewrites the file with the given cars. Returns false if the file could not be written.
	{
		String allData = "";	//Create an empty string to hold every line of CSV.
		
		for(int i = 0; i < cars.length; i++)	//Go through every car.
		{
			if(i > 0)	//If this is not the first car,...
			{
				allData += "\n";	//start a new line.
			}
			
			allData += cars[i].toCarCSV();	//Add the car as one line of CSV.
		}
		
		return FileIO.overwriteFile(allData, DATA_FILE).equals("SUCCESS");	//Overwrite the file and report if it worked.
	}

	//******************** MAKE/MODEL DROPDOWN METHODS ********************
	
	private static Car.Model[] modelsFor(Car.Make make) 	//Returns the models for a make, with the placeholder first.
	{
		Car.Model[] found = ModelCatalog.getModels(make);
		
		Car.Model[] result = new Car.Model[found.length + 1];
		result[0] = Car.Model.UNKNOWN;
		System.arraycopy(found, 0, result, 1, found.length);
		
		return result;
	}
	
	//Limits the other dropdowns to what the model comes with.
	private static void refreshModelOptions
	(
		JComboBox<Car.Model> boxModel,
		JComboBox<Integer> boxCylCt,
		JComboBox<Integer> boxPassCt,
		JComboBox<Car.Drivetrain> boxDrTrain,
		JComboBox<Car.FuelType> boxFuelType,
		JComboBox<Car.Transmission> boxTrans
	)
	{
		Car.Model selected = (Car.Model)boxModel.getSelectedItem();
		ModelCatalog.ModelSpec spec = (selected == null) ? null : ModelCatalog.getSpec(selected);
		boolean enabled = (spec != null);																//No spec means no model is chosen, so lock everything.
		
		fillOptions(boxCylCt, enabled ? spec.cylinders : new Integer[0], null, enabled);
		fillOptions(boxPassCt, enabled ? spec.passengers : new Integer[0], null, enabled);
		fillOptions(boxDrTrain, enabled ? spec.drivetrains : new Car.Drivetrain[0], Car.Drivetrain.UNKNOWN, enabled);
		fillOptions(boxFuelType, enabled ? spec.fuelTypes : new Car.FuelType[0], Car.FuelType.UNKNOWN, enabled);
		fillOptions(boxTrans, enabled ? spec.transmissions : new Car.Transmission[0], Car.Transmission.UNKNOWN, enabled);
	}
	
	private static <T> void fillOptions(JComboBox<T> box, T[] options, T placeholder, boolean enabled)
	{
		DefaultComboBoxModel<T> comboModel = new DefaultComboBoxModel<>();
		
		if(placeholder != null)
		{
			comboModel.addElement(placeholder);		//The "Select a..." entry goes first.
		}
		
		for(T option : options)
		{
			comboModel.addElement(option);
		}
		
		box.setModel(comboModel);
		
		if(options.length == 1)
		{
			box.setSelectedItem(options[0]);	//Only one choice, so pick it automatically.
		}
		else if(placeholder == null)
		{
			box.setSelectedItem(null);			//Number boxes start blank.
		}
		
		box.setEnabled(enabled);
	}
	
	//******************** IMAGE METHODS ********************
	
	private void showImage(String fileName) 	//Displays a jpg from the image folder, scaled to fit.
	{
		vehicleImage.setIcon(null);
		
		if(fileName == null || fileName.isEmpty())
		{
			vehicleImage.setText("No image");
			return;
		}
		
		File imageFile = new File(IMAGE_FOLDER, fileName);
		
		if(!imageFile.isFile())
		{
			vehicleImage.setText("Image not found: " + fileName);
			return;
		}
		
		try
		{
			BufferedImage original = ImageIO.read(imageFile);
			
			if(original == null)
			{
				vehicleImage.setText("Unsupported image: " + fileName);
				return;
			}
			
			double scale = Math.min((double)IMAGE_WIDTH / original.getWidth(), (double)IMAGE_HEIGHT / original.getHeight());
			int width = Math.max(1, (int)(original.getWidth() * scale));
			int height = Math.max(1, (int)(original.getHeight() * scale));
			
			vehicleImage.setText("");
			vehicleImage.setIcon(new ImageIcon(original.getScaledInstance(width, height, Image.SCALE_SMOOTH)));
		}
		catch(IOException ex)
		{
			vehicleImage.setText("Could not read image: " + fileName);
		}
	}
	
	private static String imageProblem(String fileName) 	//Returns an error message for a bad image name, or "" if it is fine.
	{
		if(fileName.isEmpty())
		{
			return "";		//No image is allowed.
		}
		
		if(fileName.contains(",") || fileName.contains("/") || fileName.contains("\\"))
		{
			return "ERROR: Image file name must not contain commas or slashes.\n";
		}
		
		if(!new File(IMAGE_FOLDER, fileName).isFile())
		{
			return "ERROR: Image \"" + fileName + "\" was not found in the " + IMAGE_FOLDER + " folder.\n";
		}
		
		return "";
	}
	
	//******************** INPUT CONVERSION METHODS ********************
	
	private static int toInt(String text) 		//Converts text to an int, or -1 if it is empty or not a number.
	{
		try
		{
			return Integer.parseInt(text.trim());
		}
		catch(NumberFormatException e)
		{
			return -1;
		}
	}
	
	private static double toDouble(String text) 	//Converts text to a double, or -1.0 if it is empty or not a number.
	{
		try
		{
			return Double.parseDouble(text.trim());
		}
		catch(NumberFormatException e)
		{
			return -1.0;
		}
	}
	
	private static int comboToInt(JComboBox<Integer> box) 	//Reads a number box, or -1 if nothing is selected.
	{
		Object item = box.getSelectedItem();
		
		return (item == null) ? -1 : (Integer)item;
	}
	
	private void loadData() 	//Method that loads car data from a file into the program.
	{
		String[] carArray = FileIO.getArrayOfData(DATA_FILE); 	//Generate an array of CSV and store it.
	
		if(carArray != null)	//If the file could be read,...
		{
			Car[] parsed = Car.parseArrayOfCars(carArray); 	//Parse the array of CSV into an array of cars (blank lines become null).
		
			int count = 0;	//Counter for the lines that held a car.
		
			for(Car car : parsed)	//Go through every parsed line.
			{
				if(car != null)	//If this line held a car,...
				{
					count++;	//count it.
				}
			}
		
			if(count > 0)	//If at least one car was found,...
			{
				loadedCars = new Car[count];	//Create an array that is exactly big enough.
				int index = 0;	//Position to fill in the new array.
			
				for(Car car : parsed)	//Go through every parsed line again.
				{
					if(car != null)	//If this line held a car,...
					{
						loadedCars[index] = car;	//keep it.
						index++;	//Move to the next position.
					}
				}
			}
			else 	//Otherwise,...
			{
				loadedCars = null;	//no cars were found.
			}
		}
		else 	//Otherwise,...
		{
			loadedCars = null;	//the file could not be read.
		}
	}
	
	public static void main(String[] args)
	{
		Driver_swing driverSwing = new Driver_swing(); 	//Create instance of Driver_swing called driverSwing
		driverSwing.createImplementGUI();				//Call createImplementGUI() for driverSwing.
	}
}