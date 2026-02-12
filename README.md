# Contact Manager Project

## File Descriptions

### Java Source Files

-   **`ContactGroupItem.java`**
    -   **Purpose**: This class serves as the **Data Model** or **Transfer Object** for the contact groups. It represents a single row in the `ContactGroups` database table.
    -   **Detailed Functionality**:
        -   It is a simple POJO (Plain Old Java Object) with two public string fields: `id` (the unique identifier for the group) and `name` (the display name of the group).
        -   It is used by the controller to package data retrieved from the database and pass it to other parts of the application (e.g., in a `List<ContactGroupItem>`).

-   **`SQLAccess.java`**
    -   **Purpose**: This is a **Database Access Object (DAO)** or helper class that encapsulates all low-level JDBC (Java Database Connectivity) operations. It abstracts the complexity of connecting to SQLite from the rest of the application.
    -   **Detailed Functionality**:
        -   **Connection Management**: Handles loading the SQLite driver (`org.sqlite.JDBC`) and establishing a connection via the `Open()` method using a provided connection string.
        -   **Query Execution**:
            -   `Execute(String SQL)`: Runs `SELECT` queries and returns a `ResultSet` object containing the data. It manages the creation of statements.
            -   `ExecuteNonQuery(String SQL)`: Runs data modification commands like `INSERT`, `UPDATE`, or `DELETE`. It returns `true` if successful and `false` otherwise.
        -   **Resource Cleanup**: The `Close()` method ensures that database statements and connections are properly closed to prevent resource leaks.

-   **`ContactGroupController.java`**
    -   **Purpose**: This class acts as the **Business Logic Layer**. It controls the flow of specific operations related to "Contact Groups".
    -   **Detailed Functionality**:
        -   It contains static methods to perform concrete actions:
            -   `AddContactGroup(String id, String name)`: Validates inputs and constructs an `INSERT` SQL query to add a new group.
            -   `DeleteContactGroup(String id)`: Constructs a `DELETE` SQL query to remove a group by its specific ID.
            -   `Listall()`: Executes a `SELECT *` query, iterates through the `ResultSet`, creates `ContactGroupItem` objects for each row, and returns them as a `List`.
        -   It uses `SQLAccess` to communicate with the database, keeping the SQL logic separate from the high-level application logic.

-   **`ConnectSQLite.java`**
    -   **Purpose**: A standalone **Diagnostic/Test Class** designed to verify that the environment is correctly set up.
    -   **Detailed Functionality**:
        -   It contains a `main` method that attempts a basic connection to the database (`amith.db`).
        -   It runs a simple query (`SELECT * FROM ContactGroups`) and prints the results to the console.
        -   Running this file is the best first step to ensure the SQLite JDBC driver is in the classpath and the database is accessible before running the main controller code.

### Project Folders

-   **`Libraries/`**
    -   **Purpose**: The dependency storage folder.
    -   **Contents**: It contains `sqlite-jdbc-3.51.1.0.jar`. This **JAR file** is the SQLite JDBC Driver. Without this file in your classpath, Java cannot understand how to communicate with the SQLite database file.

-   **`sqlite/`**
    -   **Purpose**: The database environment folder.
    -   **Contents**:
        -   **`sqlite/db/`**: This subdirectory holds the actual binary database files (`.db` files). `ContactDB.db` is the main database used by the controller, and `amith.db` is used by the test script.
        -   **Tools**: Contains command-line executables like `sqlite3.exe`. These are native Windows programs that allow you to inspect, modify, and query the database files directly from a command prompt, without needing to run any Java code. This is very useful for debugging if data was actually inserted.

## How to Run

To run this application, you need to compile the Java files and then run the class containing the `main` method, ensuring the SQLite JDBC driver is in your classpath.

### Prerequisites
- Java Development Kit (JDK) installed.
- The `Libraries` folder must contain `sqlite-jdbc-3.51.1.0.jar`.

### Compiling
Open a terminal/command prompt in the project root directory and run:

```bash
javac -cp ".;Libraries/sqlite-jdbc-3.51.1.0.jar" *.java
```
*(Note: On Linux/Mac, replace `;` with `:` in the classpath)*

### Running

To run the main application logic in **ContactGroupController**:

```bash
java -cp ".;Libraries/sqlite-jdbc-3.51.1.0.jar" ContactGroupController
```

To run the connection test in **ConnectSQLite**:

```bash
java -cp ".;Libraries/sqlite-jdbc-3.51.1.0.jar" ConnectSQLite
```

### Database Location Note
The application looks for the database at `jdbc:sqlite:sqlite/db/ContactDB.db`. Ensure the `sqlite/db` directory exists and contains the database file, or the application will create a new empty one (if the driver supports creation, otherwise it might error if the path is invalid).
