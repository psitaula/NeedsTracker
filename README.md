# NeedsTracker
Overview
Needs Tracker is a Java-based application designed to identify gaps between community needs and available resources. By comparing resident survey responses with resource availability by ZIP code, the application helps identify underserved communities and potential shortages in food, housing, and utility assistance.
The project explores how software engineering and data-driven decision-making can support community development and improve resource allocation.

# Features

Community Survey Input: Collects resident needs based on ZIP code and assistance category.
Resource Tracking: Tracks available community resources and services.
Gap Analysis: Identifies potential discrepancies between community needs and available assistance.
Interactive Dashboard: Provides a graphical interface for entering survey responses and viewing identified gaps.
Dynamic Updates: Automatically updates gap analysis and response counts as new survey data is submitted.
Input Validation: Validates survey inputs to improve data reliability.


 # Software Architecture

The application follows object-oriented programming principles, separating data collection, resource management, gap analysis, and presentation into distinct components.

# Observer Design Pattern

The Observer design pattern enables components to respond automatically when new survey data is submitted. The surveyInput class notifies registered listeners, allowing the gapIdentifier component to update its analysis without tightly coupling the application's components.

# Project Structure

communityResources — Manages community resource information.

services — Represents available community services.

gapIdentifier — Identifies gaps in resource availability.

surveyInput — Processes resident survey responses.

Listener — Defines the listener interface for event-driven updates.

Frontend/SurveyGUI — Provides the graphical user interface.

Frontend/main — Application entry point.

tests — Contains JUnit unit tests.


# Prerequisites

Java Development Kit (JDK) 21

IntelliJ IDEA

JUnit

# Build and Run

Clone or download this repository.
Open the project in IntelliJ IDEA.
Set the Project SDK to Java 21.
Select Build → Build Project.
Navigate to GITHUB.Frontend.main.
Run the main class to launch the application.

# Testing

The project includes JUnit tests covering core application behavior, including input validation and listener notifications.
To run the tests:
Open the project in IntelliJ IDEA.
Navigate to the tests directory.
Right-click the directory and select Run Tests.
Select Run with Coverage to view code coverage results.

# Future Improvements
Integration with real-world community resource datasets.
Persistent data storage using a database.
Interactive geographic visualization of resource gaps.
CSV import and export functionality.
Historical analysis of changing community needs.
Expanded support for nonprofit organizations and local governments.

# Project Motivation

Access to community resources is not always aligned with where those resources are needed most. This project was developed to explore how technology can help identify these discrepancies and support more informed resource allocation.
