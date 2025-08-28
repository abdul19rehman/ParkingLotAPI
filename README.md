
# ParkingLot API

This is a simple ATM backend application built using Spring Boot.  
It provides basic REST APIs for ATM operations like deposit, withdrawal, and balance check.

---

## 🚀 Getting Started

### 1. Generate Project with Spring Initializr
1. Go to [Spring Initializr](https://start.spring.io/).
2. Fill in the details:
   - Project: Maven
   - Language: Java
   - Spring Boot Version: (latest stable, e.g., 3.x.x)
   - Group: parkinglotsystem
   - Artifact: 
   - Name: parkinglotsystem
   - Packaging: Jar
   - Java: 17 (or your installed version)
3. Add dependencies:
   - Spring Web
   - - Lombok
4. Click Generate, and extract the downloaded project.

---

### 2. Open in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Import the project by selecting the extracted folder.
3. Wait until Maven builds the project and dependencies are downloaded.

---

### 3. Run the Application
1. Locate the main class:  
   src/main/java/parkinglotsystem.java
2. Right-click and select Run 'ParkinglotSystemApplication'.
3. The application will start on http://localhost:8080 by default.

---

## 🛠️ Tech Stack
- Java 17+
- Spring Boot
- Maven
- REST API

Perfect 👍 You want a **README.md** for your Parking Lot API based on the given controller. I’ll make it professional, clean, and structured in **Markdown** format with proper headers.

Here’s your **README.md**:

---

# 🚗 Parking Lot Management System APIs

This project is a **Spring Boot REST API** that simulates a **Parking Lot System** with multiple floors, parking spots, and a vehicle-based fee strategy.

It allows users to:

* Park vehicles (Bike, Car, Truck)
* Unpark vehicles and calculate fee
* Check parking spot availability across floors

---

## 🚀 Base URL

```
http://localhost:8080/parkinglot
```

---

## 📝 API Endpoints

### 1️⃣ Park a Vehicle

**POST** `/park`

#### Query Parameters:

* `license` → Vehicle license number (e.g., `B-123`)
* `type` → Vehicle type (`BIKE`, `CAR`, `TRUCK`)

#### Example:

```
http://localhost:8080/parkinglot/park?license=B-123&type=BIKE
http://localhost:8080/parkinglot/park?license=C-456&type=CAR
http://localhost:8080/parkinglot/park?license=T-789&type=TRUCK
```
<img width="1366" height="768" alt="Screenshot (357)" src="https://github.com/user-attachments/assets/a17dd63f-0991-4265-8ba8-b18e9bb4e512" />
📌 **Description:** Parks a vehicle in the lot and returns a parking ticket ID if space is available.

---

### 2️⃣ Unpark a Vehicle

**POST** `/unpark`

#### Query Parameters:

* `license` → Vehicle license number (e.g., `C-456`)

#### Example:

```
http://localhost:8080/parkinglot/unpark?license=C-456
```
<img width="1366" height="768" alt="Screenshot (358)" src="https://github.com/user-attachments/assets/3b5dc452-a7e9-4c63-8c95-e24a49013b98" />

📌 **Description:** Unparks a vehicle and returns the calculated parking fee.

---

### 3️⃣ Check Parking Availability

**GET** `/availability`

#### Example:

```
http://localhost:8080/parkinglot/availability
```
<img width="1366" height="768" alt="Screenshot (359)" src="https://github.com/user-attachments/assets/86dc437c-f43e-4169-abbf-9a6e6c1823f8" />

📌 **Description:** Displays all floors and spots with their availability status (`AVAILABLE` or `OCCUPIED`).

---

## ⚙️ Parking Lot Setup

* **Floors:** 2 Floors
* **Spots:**

  * Floor 1 → `F1-S1 (SMALL)`, `F1-M1 (MEDIUM)`, `F1-L1 (LARGE)`
  * Floor 2 → `F2-M1 (MEDIUM)`, `F2-M2 (MEDIUM)`
* **Fee Strategy:** Vehicle-based fee calculation

---



