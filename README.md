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

## Known Limitations

* **Hardcoded Logins & Visible Passwords:** Admin (`admin`) and Employee (`staff101`) credentials are hardcoded in `StaffSession` and `RequesterSession`, and terminal input displays passwords in plain text.
* **Flat-File Storage:** Data is saved in local text files (`inventory.txt` and `history.txt`) instead of a database, restricting usage to single-terminal execution without concurrent multi-user support.
* **Fixed Units & Low-Stock Threshold:** All quantities are tracked strictly in pieces (`pcs`), and the low-stock alert is hardcoded globally to `<= 5 pcs`.
* **Single-Item Slips & Immediate Deduction:** Employees can only request one item type per **Supply Release Slip**, and stock is deducted automatically without an Admin approval step.
* **Console-Only & No File Export:** Lacks a Graphical User Interface (GUI), an undo/archive feature for deleted items, and CSV/PDF export options for reports and slips.

## Future Improvements

* **Database & Multi-User Support:** Migrate from `.txt` files to a relational database (MySQL or MariaDB) to support concurrent users, data integrity, and faster log queries.
* **Dynamic Accounts & Masked Passwords:** Replace hardcoded credentials with a user management system featuring encrypted passwords and hidden terminal/GUI password input.
* **Multi-Item Cart & Approval Flow:** Allow employees to bundle multiple items into one **Supply Release Slip** and add a `PENDING` / `APPROVED` status before deducting stock.
* **Custom Units, Thresholds & Archiving:** Support multiple units (e.g., boxes, reams, packs), item-specific low-stock thresholds, and soft-delete archiving for removed items.
* **GUI & Exportable Reports:** Build a Java Swing or JavaFX interface on top of the existing OOP classes and add CSV/PDF exporting for inventory reports and release slips.

* ## Project Contributors

| Name | GitHub |
| :--- | :--- |
| Lucero, Reinier Isaac A. | Reinier Lucero |
| Prince Jon Tordecilla | Princejon08 |
| Plata, Greizel I. | ixezelll |
| Fallurin, Fritz Andrew | fallurinf-sketch |


