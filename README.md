# Apparel Inventory Filter System

# 🔍 Overview

This is a Java-based multithreaded application designed to simulate a live inventory filter system for two brands: **Puma** and **Nike**. The application reads CSV files for each brand and stores their data in memory for fast filtering operations. It allows users to search the inventory using various filter combinations (like color, size, brand, etc.) and supports dynamic updates by scanning for new files every 30 seconds.

The project includes unit tests (using JUnit) and demonstrates working with:
- Threads
- File I/O
- In-memory data structures
- User input via console
- Java Streams
- Clean Object-Oriented Design
- Exception handling
- Design patterns (Singleton|Factory Method)

# 📁 Project Structure
├── bin/ # Compiled class files

├── doc/ # Javadoc-generated HTML documentation

├── src/

│   ├── com/ # Application source code

│   └── Tests/ # JUnit test classes

└── README.md # This file

# 🚀 How It Works
- At startup, **two background threads** begin scanning the file directory (`src/com/core/java/assignment/Files/`) every 30 seconds.
- New Puma or Nike CSV files will be picked up, parsed, and added to in-memory data structures.
- Duplicate entries are avoided using the unique key (Brand + ID).
- Users are presented with filter options in the terminal (e.g., by color, size, etc.).
- Based on the user’s selection, they are prompted to provide specific values.
- Matching inventory items from both Puma and Nike are printed in a readable format.
- This continues in a loop until the user types `exit`.

# 💻 How to Run the Project

#### ✅ Prerequisites
- JDK 11 or higher
- Any IDE (like IntelliJ IDEA or Eclipse)
- Terminal / Command Line access

#### 🛠️ Setup Instructions

1. Clone the repo:
   ```bash
   git clone https://git-training.nagarro.com/nagarro_fresher_training/automation-manual-qa/vuisile-tlotliso-lehola.git
   cd vuisile-tlotliso-lehola
2. Open the project in your IDE and make sure the src folder is marked as a source root.
3. Ensure the CSV files (puma-1.csv and Nike-1.csv) are in the correct directory:
    ```bash
    src/com/core/java/assignment/Files/
4. Run the Main class to start the application.

# 🔍 Sample Interaction
Please select any one of the options below: Type in a, b, c, d, or e. Or type 'exit' to quit

a. COLOR

b. SIZE

c. COLOR AND SIZE

d. BRAND AND COLOR

e. BRAND AND SIZE
> c

COLOR: red

SIZE: 10

--- Filtered Results ---

Item1 -> id = 1, brand = PUMA, color = red, size = 10, type = SHOE

Item2 -> id = 1, brand = NIKE, color = red, size = 10, type = SHOE, price = 1000
> exit

Exiting program...

# ✨ Features

- ✅ **Multithreaded File Reading**: Runs two independent threads to continuously monitor Puma and Nike data sources.
- ✅ **Duplicate Prevention**: Ensures that previously loaded records aren't duplicated when new files are added.
- ✅ **Real-time Filtering Options**:
  - `COLOR`
  - `SIZE`
  - `COLOR AND SIZE`
  - `BRAND AND COLOR`
  - `BRAND AND SIZE`
- ✅ **In-memory Optimization**: Stores data in fast-access Java collections (`Set`, `List`) for optimized filtering.
- ✅ **User-Interactive Console Menu**: Prompts the user for input and filtering preferences.
- ✅ **Graceful Exit**: Users can quit the program safely with `exit`.
- ✅ **JUnit Test Coverage**: Unit tests included for major business logic with ~50%+ coverage.
- ✅ **Javadoc Documentation**: Browse code-level documentation easily via the `doc/` folder.

# 🛠️ Tech Stack
-   Java 11+ – Core programming language for logic, threading, and data handling
-   JUnit 4 – Unit testing framework for validating business logic
-   Eclipse IDE – Recommended for development and testing
-   CSV – Input data format for inventory ingestion
-   Multithreading – Java concurrency for real-time file monitoring
-   Collections Framework – In-memory data structures (HashMap, HashSet, ArrayList) for optimized filtering
-   Javadoc – Auto-generated documentation for classes and methods


# 📷 Documentation
Run Javadoc generation to see full API docs:
-   Open doc/index.html in a browser to view

# 🙌 Acknowledgements
This project was developed as part of a Java training program, focusing on core concepts like threading, collections, file handling, and testing.

Special thanks to my mentor for providing guidance and feedback throughout the project.

# 📬 Contact
Feel free to reach out if you have any suggestions or want to discuss improvements:

💼 LinkedIn: https://www.linkedin.com/in/vuyisile-lehola-99a597122/

📧 Email: vuisile.lehola@nagarro.com