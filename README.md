# GlobalDocs Solutions - Document Processing (Factory Method)

This project implements a document processing system for **GlobalDocs Solutions** using the **Factory Method** design pattern in Java.

## Key Characteristics

- **Language**: Java 17
- **Pattern**: Factory Method (country-specific factories create document objects)
- **UI**: Swing-based GUI
- **File Handling**: Batch upload of files from the local PC
- **Validation**: Country-specific validation logic (Colombia, México, Argentina, Chile)
- **User-facing Language**: All GUI texts are in **Spanish**, while code identifiers and comments are in **English**.

## Running the Application

With Maven installed:

```bash
mvn clean package
java -jar target/globaldocs-factorymethod-1.0.0.jar
```

Alternatively, you can run the `MainGUI` class directly from your IDE using the `com.globaldocs.app.MainGUI` main method.

