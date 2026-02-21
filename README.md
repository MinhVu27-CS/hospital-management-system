# Hospital Management System (Role-Based Access Control)

Java application that implements a role-based login system for managing patient information with restricted access levels for medical staff and patients.

---

## Overview

This project simulates a hospital information system with authentication and role-based access control.

Users log in as either:

- Patient
- Medical Staff

Access permissions are enforced based on role:
- Patients can view only their own information and cannot modify records.
- Medical staff can view and edit any patient information.

---

## Features

- User authentication system
- Abstract base class (`User`)
- Inheritance for `Patient` and `MedicalStaff`
- Role-based access control
- CSV file data storage and parsing
- Controlled data visibility and modification

---

## Class Structure

- `User.java` – Abstract base class
- `Patient.java` – Extends User
- `MedicalStaff.java` – Extends User
- `Login.java` – Handles authentication
- `PatientManager.java` – Manages patient data
- `Driver.java` – Program entry point

---

## Concepts Demonstrated

- Object-Oriented Programming
- Inheritance and Abstraction
- Role-Based Access Control (RBAC)
- File I/O (CSV parsing)
- Encapsulation
- Business logic enforcement

---

## How to Run

Compile all files:

```bash
javac *.java
```

Run the program:

```bash
java Driver
```
