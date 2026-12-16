# Vehicle Sales Inventory

A Java Swing desktop application for managing a used-vehicle sales inventory. A salesperson can add, browse, update, and delete vehicles, and see a photo of each one. Data is saved in a plain CSV file, so no database is needed.

Built by Jamian Cardona for CSCI 211 Computer Programming & Design (Fall 2026).

![Main window](screenshot.png)

## Features

- **Add, view, update, and delete** vehicles (Submit, `<<` / `>>`, Update, Delete).
- **Car counter** at the top of the form shows which car you are on (for example, `3 of 30`).
- **Dependent dropdowns:** choosing a make limits the model list, and choosing a model limits cylinders, passengers, drivetrain, fuel type, and transmission to what that model actually comes with.
- **Vehicle photos** are shown from the `vehicle_images` folder, using the image file name stored with each car.
- **Input validation:** bad or empty fields show an error message instead of crashing the program.
- **Delete confirmation:** a dialog asks before a vehicle is removed.
- **Saved to CSV:** every change is written to `vehicle_inventory.csv`.

## Requirements

- Java 17 or newer (developed and tested with JDK 21)

## Project Layout

```
(project folder)
|-- final_project/
|   |-- Car.java
|   |-- Driver_swing.java
|   |-- ModelCatalog.java
|   |-- FileIO.java
|   `-- Validation.java
|-- vehicle_inventory.csv
`-- vehicle_images/
    |-- corolla.png
    |-- camry.png
    `-- ... (one image per model)
```

The program looks for `vehicle_inventory.csv` and `vehicle_images` in the folder you run it from, so keep them next to the `final_project` folder.

## How to Run

**Command line** (from the project folder, the one that contains `final_project`):

```
javac final_project/*.java
java final_project.Driver_swing
```

**Eclipse:** import the project, then right-click `Driver_swing.java` and choose **Run As > Java Application**. Put the CSV file and `vehicle_images` folder in the project's root folder.

## How to Use

| Button | What it does |
|---|---|
| **Load** | Reads every vehicle from `vehicle_inventory.csv` and shows the first one. |
| **<<** / **>>** | Shows the previous or next vehicle. |
| **Submit** | Adds the vehicle in the form to the end of the file and shows it. |
| **Update** | Saves changes you made in the form to the vehicle currently shown. |
| **Delete** | Removes the vehicle currently shown (after you confirm). |
| **Clear** | Empties the form and forgets the loaded vehicles. The file is not changed. |

To add a vehicle: pick a make, then a model, fill in the remaining fields, type an image file name (for example `corolla.png`), and click **Submit**. Press Enter in the image field to preview the picture.

### Validation rules

| Field | Rule |
|---|---|
| Year | 1980 up to next year |
| VIN | Exactly 17 letters and digits |
| Mileage | 0 - 500,000 |
| MPG (city and highway) | 10 - 150 |
| MSRP and Price | $500 - $200,000 |
| Image file name | Must exist in `vehicle_images`; no commas or slashes |

## Files

| File | Purpose |
|---|---|
| `Car.java` | The vehicle class: enums (make, model, color, drivetrain, fuel type, transmission), validated setters, and CSV conversion. |
| `Driver_swing.java` | The Swing window, buttons, and event handling. |
| `ModelCatalog.java` | Which models belong to each make, and which options are valid for each model. |
| `FileIO.java` | General-purpose file reading and writing methods. |
| `Validation.java` | General-purpose validation methods (numbers, ranges, lengths, characters). |

## Data Format

`vehicle_inventory.csv` has one vehicle per line and no header row. Columns, in order:

```
MAKE, MODEL, YEAR, VIN, MILEAGE, CYLINDERS, PASSENGERS, MPG_CITY, MPG_HWY, MSRP, PRICE, COLOR, DRIVETRAIN, FUEL_TYPE, TRANSMISSION, IMAGE_FILE
```

Example:

```
BMW,I5,2016,ZCFTW98X1RT77F9M9,125186,0,5,113,114,66795.0,30095.0,SILVER,AWD,ELECTRIC,AUTOMATIC,i5.png
```

Makes, models, colors, and so on are stored by their enum names (for example `FOUR_WD`), not their display labels.

## Supported Makes and Models

BMW, Chevrolet, Ford, Honda, Mazda, Nissan, Subaru, Tesla, Toyota, and Volkswagen, with three models each (30 models in total). To add more, add the enum values in `Car.java` and register them in `ModelCatalog.java`.

## Known Limitations

- The list of makes and models is built into the code, so adding a new one means editing the source.
- There is no search or sort; vehicles are shown in file order.
- The program expects the image to already be in `vehicle_images`; it does not copy images for you.
- A hand-edited CSV with a missing or misspelled column can fail to load.

There were many more features that I would have like to have had ready for the end of this project. I underestimated the amount of data filtration that would be needed to make this program as realistic as possible. For example, a classmate made it apparent to me that certain data field options should remain omitted depending on the prior options the user picked. If you are adding a Honda Accord to the vehicle list, you should not be able to select 8 cylinders in the dropdown box; that's just not realistic. Limitations such as this made it more difficult to create a program that felt relevant and not just a learning experience. I did, however, learn a lot about JComboBoxes, look-up tables (using Map and EnumMap), and ImaageIcons.

## Credits and AI Use

I wrote the `Car`, `FileIO`, `Validation`, and most of the `Driver_swing` classes utilized for the program. Claude (an AI assistant) was able to help with the window layout, the make/model filtering, and code review. All code was reviewed and tested; I understand the code I submitted.
