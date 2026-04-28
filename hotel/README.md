#  Hotel Management System (Java - OOP)

##  Overview

This project is a **console-based Hotel Management System** developed in Java using **Object-Oriented Programming (OOP)** principles.
It allows users to manage hotel operations such as room booking, cancellation, billing, and occupancy tracking.

---

##  Features

### 🛏 Room Management

* Add new rooms (lux / premium)
* View room occupancy status
* Check room availability

###  Booking Management

* Make booking
* Cancel booking
* Extend stay
* Handle alternate room allocation (upgrade/downgrade)

###  Billing System

* Calculate room cost
* Add extra charges
* Apply discounts
* View final bill

###  Exception Handling

* Booking ID not found
* Payment failure simulation (timeout > 30 mins)
* Double booking detection → Manager resolution

---

##  OOP Concepts Used

###  Encapsulation

* Private fields in `Room` class
* Controlled access using getters/setters

###  Inheritance

* `Person` → `Guest`, `Manager`

###  Polymorphism

* Method overriding using interfaces

###  Abstraction

* Interfaces:

  * `BookingOperations`
  * `BillingOperations`

---

##  Technologies Used

* Java
* OOP Principles
* Collections (`ArrayList`, `HashMap`)
* Scanner (User Input)

---

##  How to Run

1. Compile the code:

```bash
javac Main.java
```

2. Run the program:

```bash
java Main
```

---

##  Sample Usage

### Add Room

```
Enter Room Number:
101
Enter Room Type (lux/premium):
lux
Enter Room Price:
2000
```

### Book Room

```
Enter Guest ID:
1
Enter Room Type:
lux
Enter Check-In Date:
10
Enter Check-Out Date:
12
Enter Advance Payment:
1000
```

---

##  System Flow

### Alternate Flow

* If selected room type not available → system tries alternate type (lux ↔ premium)
* Supports stay extension

### Exception Flow

* Invalid booking ID
* Payment failure
* Double booking conflict handled by manager

---

##  Project Structure

```
Main.java
Person
 Guest
 Manager
 Room
 Booking
 Hotel
 BookingOperations (Interface)
 BillingOperations (Interface)
```

---

##  Future Enhancements

* Use **ENUM instead of String** for room type
* Add **date validation (LocalDate)**
* Integrate **MySQL database**
* Build **GUI (JavaFX) or Web App (React + Spring Boot)**

---

##  Author

Developed as part of **OOP & System Design practice** for placements.

---

##  Conclusion

This project demonstrates a real-world system using **clean OOP design**, handling both **normal operations and edge cases**, making it suitable for **interviews and academic projects**.
