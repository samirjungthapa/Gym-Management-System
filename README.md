# Gym Management System

A desktop-based Gym Management System built using Java Swing, designed to manage gym memberships, track attendance, handle payments, and generate reports. The system supports two membership tiers: Regular and Premium, each with distinct features and pricing structures.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Tech Stack](#tech-stack)
- [Features](#features)
- [Project Structure](#project-structure)
- [Class Hierarchy](#class-hierarchy)
- [How to Run](#how-to-run)
- [Usage Guide](#usage-guide)
- [Author](#author)

---

## Project Overview

The Gym Management System is a Java-based GUI application that streamlines gym operations. It allows administrators to:

- Register and manage Regular and Premium members
- Track daily attendance and loyalty points
- Process membership payments and calculate discounts
- Upgrade member plans based on attendance milestones
- Save and load member records from a file

---

## Tech Stack

| Technology       | Purpose                            |
|------------------|------------------------------------|
| Java SE          | Core programming language          |
| Java Swing       | Graphical User Interface (GUI)     |
| AWT (Abstract Window Toolkit) | Layout management and event handling |
| Java I/O (BufferedReader / BufferedWriter) | File read and write operations |
| ArrayList        | In-memory member data storage      |
| BlueJ IDE        | Development environment            |

---

## Features

### Member Management
- Add Regular Members with referral source tracking
- Add Premium Members with personal trainer assignment
- Activate or deactivate memberships
- Revert member data to default state

### Attendance and Loyalty
- Mark attendance for active members
- Automatic loyalty point accumulation (5 pts for Regular, 10 pts for Premium)
- Upgrade eligibility triggered after 30 attendance records

### Plan Management (Regular Members)
- Three tiered plans: Basic (Rs. 6,500), Standard (Rs. 12,500), Deluxe (Rs. 18,500)
- Plan upgrades available once attendance threshold is reached

### Payment Handling (Premium Members)
- Fixed premium charge of Rs. 50,000
- Partial and full payment tracking
- Automatic 10% discount applied on full payment completion

### Data Persistence
- Save all member records to `MemberDetails.txt`
- Read and display saved member data from file

---

## Project Structure

```
Gym-Management-System/
|
|-- GymMember.java         # Abstract base class for all gym members
|-- RegularMember.java     # Regular member class with plan and referral logic
|-- PremiumMember.java     # Premium member class with trainer and payment logic
|-- GymGUI.java            # Main GUI application using Java Swing
|-- README.md              # Project documentation
|-- package.bluej          # BlueJ project configuration file
```

---

## Class Hierarchy

```
GymMember (abstract)
    |
    |-- RegularMember
    |       - plan (basic / standard / deluxe)
    |       - referralSource
    |       - removalReason
    |       - upgradePlan()
    |
    |-- PremiumMember
            - personalTrainer
            - premiumCharge (Rs. 50,000)
            - payDueAmount()
            - calculateDiscount()
```

---

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or later installed
- BlueJ IDE (recommended) or any Java-compatible IDE

### Using BlueJ
1. Open BlueJ IDE
2. Open the project folder containing `package.bluej`
3. Right-click on the `GymGUI` class and select `void main(String[] args)`
4. Click OK to launch the application

### Using Command Line
```bash
# Navigate to the project directory
cd "24046045 Samir Jung Thapa Programming Code"

# Compile all Java files
javac *.java

# Run the application
java GymGUI
```

---

## Usage Guide

| Button            | Action                                                      |
|-------------------|-------------------------------------------------------------|
| Add Regular       | Register a new Regular member                               |
| Add Premium       | Register a new Premium member                               |
| Activate          | Activate membership for the entered Member ID               |
| Deactivate        | Deactivate membership for the entered Member ID             |
| Mark Attendance   | Record attendance for an active member                      |
| Upgrade Plan      | Upgrade a Regular member's plan (requires 30+ attendances)  |
| Calc Discount     | Calculate and apply 10% discount for fully paid Premium     |
| Revert Regular    | Reset a Regular member's data with a removal reason         |
| Revert Premium    | Reset a Premium member's data                               |
| Pay Due           | Record a payment amount for a Premium member                |
| Display           | View all registered member details in the output area       |
| Clear             | Clear all input fields                                      |
| Save to File      | Export member data to MemberDetails.txt                     |
| Read from File    | Load and display data from MemberDetails.txt                |

---

## Author

**Samir Jung Thapa**
Student ID: 24046045
