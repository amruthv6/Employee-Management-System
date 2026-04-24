#!/bin/bash
# Compile all Java source files and run the Employee Management System

echo "Compiling Java source files..."

# Create output directory for .class files
mkdir -p out

# Compile all .java files from src/ into out/
javac -d out src/Employee.java src/EmployeeManager.java src/Main.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo ""
    echo "Starting Employee Management System..."
    echo ""
    # Run the application with the classpath pointing to compiled classes
    java -cp out Main
else
    echo "Compilation failed. Please check your Java installation."
    exit 1
fi
