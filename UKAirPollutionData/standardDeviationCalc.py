import os
import csv
import json
import math

def find_header_and_column(filepath, pollutant, year):
    """
    Finds the header row and the relevant column index in a CSV file.
    Handles variations in file structure and provides diagnostics.

    Args:
        filepath: Path to the CSV file.
        pollutant: The pollutant name (NO2, pm2.5, pm10).
        year: The year (as an integer).

    Returns:
        A tuple: (header, column_index) or (None, None) if not found.
    """
    try:
        with open(filepath, 'r', encoding='utf-8') as file:
            reader = csv.reader(file)

            # Determine the expected column name
            if pollutant == "NO2":
                column_name = f"no2{year}"
            elif pollutant == "pm2.5":
                column_name = f"pm25{year}g"
            elif pollutant == "pm10":
                column_name = f"pm10{year}g"
            else:
                return None, None  # Unknown pollutant

            # Search for header and column, handling variations
            header = None
            column_index = None

            for row_num, row in enumerate(reader):
                # 1. Try to find "ukgridcode" (case-insensitive)
                for cell in row:
                    if isinstance(cell, str) and "ukgridcode" in cell.lower():
                        header = row
                        break  # Found a potential header
                if header:
                    # 2. Try to find the column name (case-insensitive)
                    lower_header = [h.lower() for h in header]
                    if column_name.lower() in lower_header:
                        column_index = lower_header.index(column_name.lower())
                        return header, column_index  # Found both!

                # 3. If "ukgridcode" not found, try to find column name directly
                lower_row = [str(c).lower() for c in row]  # Convert all cells to strings
                if column_name.lower() in lower_row:
                    header = row  # Consider this row as the header
                    column_index = lower_row.index(column_name.lower())
                    return header, column_index

            # Diagnostic: If header or column not found, print the first few rows
            if header is None or column_index is None:
                print(f"Header or column not found in {filepath}.")
                file.seek(0)  # Rewind
                reader = csv.reader(file)
                print("First 5 rows for diagnostics:")
                for i in range(5):
                    try:
                        print(next(reader))
                    except StopIteration:
                        break  # File has fewer than 5 rows
            return None, None

    except FileNotFoundError:
        print(f"File not found: {filepath}")
        return None, None
    except Exception as e:
        print(f"Error reading file {filepath}: {e}")
        return None, None

def calculate_standard_deviation_pollution():
    pollutants = ["NO2", "pm2.5", "pm10"]
    years = range(2018, 2024)
    results = []

    for pollutant in pollutants:
        for year in years:
            filename = f"{year}.csv"
            filepath = os.path.join(pollutant, filename)

            header, column_index = find_header_and_column(filepath, pollutant, year)

            if header is None or column_index is None:
                continue  # Skip if header/column not found

            try:
                with open(filepath, 'r', encoding='utf-8') as file:
                    reader = csv.reader(file)
                    #Skip to the header
                    for row in reader:
                        if row == header:
                            break;

                    values = []
                    for row in reader:
                        try:
                            value = row[column_index]
                            if value.upper() != "MISSING":
                                values.append(float(value))
                        except (IndexError, ValueError, TypeError): #Added TypeError
                            continue

                    if len(values) > 1: # Standard deviation needs at least two data points
                        average = sum(values) / len(values)
                        variance = sum([(x - average) ** 2 for x in values]) / (len(values) - 1) # Use sample standard deviation (ddof=1)
                        std_dev = math.sqrt(variance)
                        results.append({
                            "pollutant": pollutant,
                            "year": year,
                            "standard_deviation": std_dev
                        })
                    else:
                        print(f"Not enough valid data points to calculate standard deviation for {pollutant} in {year}.")

            except Exception as e:
              print(f"An error occurred: {e}") #Added general exception

    return results

def main():
    standard_deviation_data = calculate_standard_deviation_pollution()
    print(json.dumps(standard_deviation_data, indent=4))

if __name__ == "__main__":
    main()