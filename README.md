# Empirical-Study-of-Efficient-Sorting-Algorithms
This project implements and compares three sorting algorithms—Selection Sort, Merge Sort, and Quick Sort—using Java. It generates large datasets, measures runtime performance across different input sizes and orderings, and analyzes the results.
## Features
- Coding Language: Java
- Data Generation
- Algorithms: Unsorted, Sorted, Reverse-Sorted
- Dataset: Small (10,000 elements), Medium (100,000 elements), Large (1,000,000 elements)
- Runtime measurement in milliseconds
- Tests for Source Codes
## Project Structure
- datasets/
  - Location where the data would be generated
- results/
  - The location where the file with the processing results are generated
- DataGenerator/
  - DatasetFileReader.java
  - DatasetFileWriter.java
  - DatasetGenerator.java
  - DatasetNaming.java
  - ResultFileWriter.java
- Runner/
  - DatasetCreationRunner.java
  - SortTechniquesRunner.java
- SortingTechniques/
  - MergeSort.java
  - QuickSort.java
  - SelectionSort.java
- Test/
  - JUnit Test Classes

## Requirements
- Java JDK 11 or higher
- IDE or Terminal
- JUnit for running tests
## How to Compile
- javac SortingTechniques/.../ .java
- javac DataGernerator/.../ .java
- javac runner/.../ .java
- javac Test/.../ .java
## How to Run
- Step 1: Generate the dataset (make sure you run it once)
  - java Runner.DatasetCreationRunner
  - This will...
    - Generate the dataset files to the datasets/ directory
- Step 2: Run performance experiments
  - java Runner.SortTechniquesRunner
  - This will...
    - Read the dataset files
    - Run each sorting algorithm on the files
    - Measure execution time
    - Saves the results in a text file under the results/ directory
