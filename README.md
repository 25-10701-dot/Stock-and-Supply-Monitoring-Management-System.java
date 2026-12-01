## PROJECT TITLE
STOCK AND SUPPLY MONITORING SYSTEM

## Project Description 
Many schools and offices still track supplies using paper logbooks or basic spreadsheets, which often leads to mistakes and unexpected shortages. To solve this, we developed the Stock and Supply Monitoring Management System, a Java-based program that simplifies inventory tracking. It allows staff to easily check stock levels, add new items, and automatically log every transaction, while enabling users to request supplies with real-time availability updates and low-stock alerts to keep inventory organized.

## Project Objectives
General Objective
To develop a Java-based application that efficiently tracks inventory levels, records supply transactions, and monitors stock status to ensure accurate and organized management of office and school supplies. 
Specific Objectives
The project aims to:
Provide a staff login system to protect access to inventory management functions.
Allow staff to view the inventory list along with current stock levels and item status.
Enable staff to add stock to existing items and register new items into the inventory.
Record all transactions and maintain a history of stock additions and released supplies.
Let users view available supplies and request items, with the system automatically updating stock levels.
Display real-time stock status alerts such as Low Stock or Out of Stock when supplies run low. 

## Target Users
Identify who will use the application.
## Target Users

Identify who will use the application.

| Target User | How They Will Use the System |
| :--- | :--- |
| **User 1: General Users and Members** | They can view available supplies, request items, and see real-time stock status including Low Stock and Out of Stock alerts. |
| **User 2: Authorized Staff Personnel** | They can log in to manage inventory — view stock levels, add stock, add new items, and view the complete transaction history. |

## Proposed Features

List the main features of the application.

| Feature | Description |
| :--- | :--- |
| **Feature 1: User Registration and Login** | Enables students, staff, and administrators to create accounts and log in securely to access system features. |
| **Feature 2: Issue Category Selection** | Provides predefined categories (Facilities, Cleanliness, Safety, Water/Electricity) for users to easily classify reported problems. |
| **Feature 3: Media Attachment** | Lets users upload photos or videos along with their report to better describe and show the issue. |
| **Feature 4: Notification System** | Sends real-time updates to users whenever the status of their submitted report changes. |
| **Feature 5: Search and Filter Reports** | Allows admins and users to find reports quickly by date, category, status, location, or keyword. |
| **Feature 6: User Role Management** | Lets admins assign different access levels — regular users can only submit/view their own reports, while admins have full system control. |
| **Feature 7: Dashboard and Analysis** | Displays an overview of total reports, status distribution, common issue types, and activity trends for administrators. |
| **Feature 8: Report Archiving** | Automatically stores resolved reports in an archive for future reference, history tracking, and data review. |

## Team Responsibilities

| Member | Assigned Tasks |
| :--- | :--- |
| **Plata, Greizel I.** | Team Leader / Documentation |
| **Lucero, Reinier Isaac A.** | Lead Programmer |
| **Tordecilla, Prince Jon S.** | Documentation |
| **Fallurin, Fritz Andrew** | Design Programmer |

## Java and OOP Concepts

Explain how the project will use the concepts learned in OOP 101.

| OOP Concept | How It Will Be Used in the Project |
| :--- | :--- |
| **Encapsulation** | Item information, such as the name and stock quantity, can be grouped inside the `Item` class for organized data management. |
| **Inheritance** | This concept can be applied in future improvements by creating subclasses for different types of supplies, such as `Office Supplies` and `School Supplies`. |
| **Polymorphism** | This can be applied in future improvements by allowing different supply types to have their own versions of a common method. |
| **Abstraction** | The system simplifies inventory management by providing menus and options so users can perform tasks without dealing with complex program operations. |

## Sample Screenshots

| Screenshot | Function Name |
| :--- | :--- |
| ![Main Menu and Staff Admin Login](screenshots/Screenshot%202026-11-27%20095356.png) | **Main Menu & Staff Admin Login** (`mainMenu()` / `adminLogin()`) |
| ![Add New Supply Item](screenshots/Screenshot%202026-11-27%20100203.png) | **Add New Item** (`addNewItem()`) |
| ![Supply Release Slip](screenshots/Screenshot%202026-11-27%20100522.png) | **Supply Release Slip** (`printReleaseSlip()`) |
| ![Get Supplies and Supply Release Slip](screenshots/Screenshot%202026-11-27%20100533.png) | **Get Supplies (Employee Requisition & Release Slip)** (`getSupplies()`) |
| ![Main Menu](screenshots/Screenshot%202026-11-27%20102256.png) | **Stock & Supply Monitoring System Main Menu** (`displayMainMenu()`) |
| ![Admin Login to Staff Menu](screenshots/Screenshot%202026-11-27%20102329.png) | **Admin Login & Staff Menu Navigation** (`staffMenu()`) |
| ![Add New Supply Item with Category](screenshots/Screenshot%202026-11-27%20102413.png) | **Add New Item (With Category & Loop Prompt)** (`addNewItem()`) |
| ![Add Stock Replenish](screenshots/Screenshot%202026-11-27%20102443.png) | **Add Stock / Replenish** (`addStock()`) |
| ![Edit Supply Item](screenshots/Screenshot%202026-11-27%20102513.png) | **Edit Item** (`editItem()`) |
| ![View Active Inventory](screenshots/Screenshot%202026-11-27%20102531.png) | **View Inventory** (`viewInventory()`) |
```[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

