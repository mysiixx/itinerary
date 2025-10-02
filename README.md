# Prettifier
## Overview
A command-line tool to prettify flight itineraries. This tool automates the process of converting raw text-based itineraries into clear, customer-friendly text files.

## Requirements
* JDK21 or newer
* A raw itinerary file for input
* Airport lookup CSV file including headers:
  ```name,iso_country,municipality,icao_code,iata_code,coordinates```
> [!NOTE]
> Input and lookup files are included for testing

## Usage
### Running the application:
```
cd itinerary
javac -d build Prettifier.java
java -cp build Prettifier <input.txt> <output.txt> <airport-lookup.csv>
```

### Examples
```
java -cp build Prettifier -h
java -cp build Prettifier ./input.txt ./output.txt resources/airport-lookup.csv
```

## Features
* **I/O Processing**
  * Creates cleaned/user-friendly output from a raw itinerary file
* **Airport Code Conversions**
  * Supports **IATA codes** (**#LAX**) and **ICAO codes** (**##EGLL**)
  * Supports city names e.g. Los Angeles (**\*#LAX**)
  * Supports dynamic column order in the lookup CSV
* **Date & Time formatting**
  * Converts ISO 8601 standard dates and times into customer-friendly formats
  * Handles D(...), T12(...), T24(...) encodings:
  ```
  D(2022-05-09T08:07Z) --> 09 May 2022
  T12(1980-02-17T03:30+11:00) --> 03:30AM (+11:00)
  T24(1980-02-17T03:30-11:00) --> 03:30 (-11:00)
  ```
  * Displays time zones, including Zulu time only for T12, T24 encodings
* **Whitespace/Empty line trimming**
* **Error handling**
  * Errors are displayed in the command-line output
  * Ensures no output written on errors
  * Missing/invalid arguments
  * Malformed lookup CSV
  * Missing files

## Project Structure
```
.
|-- build
|   |-- Prettifier.class
|   |-- converters
|   |   |-- AirportConverter.class
|   |   |-- DateTimeConverter.class
|   |   `-- TextReplacer.class
|   `-- io
|       `-- FileManager.class
|-- converters
|   |-- AirportConverter.java
|   `-- DateTimeConverter.java
|-- io
|   `-- FileManager.java
|-- resources
|   `-- airport-lookup.csv
|-- Prettifier.java
|-- input.txt
|-- output.txt
`-- README.md
```