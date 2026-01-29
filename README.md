# Airline Miles Redeemer ✈️

A Java application for redeeming frequent flyer miles with Java Airlines. This console-based application helps users determine which destinations they can travel to based on their accumulated frequent flyer miles and departure month.

## Features

- 📍 Multiple international destination support
- 🗓️ Seasonal pricing (off-season and regular season)
- ⬆️ Upgrade mile calculation
- 💰 Real-time remaining miles tracking
- 🔄 Multiple redemption queries per session

## Supported Destinations

The application includes the following destinations:
- Berlin
- Hong Kong
- Hyderabad
- Sidney
- Paris
- New York
- Tokyo
- Vienna
- Washington, D.C.

## How It Works

1. The application reads destination data from `destinations.txt`
2. Users input their accumulated frequent flyer miles
3. Users specify their departure month (1-12)
4. The system calculates available destinations based on:
   - Required ticket miles
   - Off-season discounts (based on departure month)
   - Upgrade miles
5. Displays redeemable tickets and remaining miles

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Apache Ant (for building with the included build.xml)

## Building the Project

### Using Apache Ant

```bash
ant compile
ant jar
```

### Using Command Line

```bash
# Compile
javac -d build/classes src/destination/*.java

# Run
java -cp build/classes MileRedemptionApp
```

## Running the Application

```bash
java -jar dist/airline-miles-redeemer.jar
```

Or if using the build classes:

```bash
java -cp build/classes MileRedemptionApp
```

## Usage Example

```
Welcome to the Java Airlines Frequent Fyler Miles redemption App
----------------------------------------------------------------
List of destination cities your client can travel to:

Berlin
Hong Kong
Paris
...

Enter Your client's accumulated frequent Flyer Miles: 25000
Enter Your client's month of departure(1-12): 3

Your client's Frequent Flyer Miles can be used to redeem the following tickets:
...

Your client's remaining Frequent Flyer tickets: 8000
----------------------------------------------------------------
Do you want to continue(y/n)?
```

## Data Format

The `destinations.txt` file uses the following format:
```
City;RegularMiles;OffSeasonMiles;UpgradeMiles;StartMonth-EndMonth
```

Example:
```
Paris;20000;15000;10000;2-4
```

This means Paris requires 20,000 regular miles, 15,000 off-season miles (during months 2-4), and 10,000 upgrade miles.

## Project Structure

```
airline-miles-redeemer/
├── src/
│   └── destination/
│       ├── Destination.java          # Destination model class
│       ├── MileRedeemer.java          # Business logic for mile redemption
│       └── MileRedemptionApp.java     # Main application class
├── destinations.txt                   # Destination data file
├── build.xml                          # Ant build configuration
├── manifest.mf                        # JAR manifest file
└── nbproject/                         # NetBeans project files
```

## Classes

### Destination
Model class representing a travel destination with:
- Destination name
- Ticket miles required
- Off-season miles
- Upgrading miles
- Off-season start and end months

### MileRedeemer
Handles the business logic for:
- Reading destination data
- Calculating redeemable tickets
- Tracking remaining miles

### MileRedemptionApp
Main application class providing the user interface and program flow.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Author

Developed as a frequent flyer miles management system for Java Airlines.

## Future Enhancements

- [ ] GUI interface
- [ ] Database integration for destinations
- [ ] Multi-passenger booking
- [ ] Miles earning calculator
- [ ] Flight date selection
- [ ] Real-time airline API integration
