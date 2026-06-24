# 🏋️ Gym Management System (Java)

A simple **Gym Management System** built using **Java** to manage gym members, trainers, payments, and schedules efficiently.

---

## 📌 Features

- Member registration & management  
- Trainer management  
- Membership plans  
- Payment tracking  
- Attendance records  
- Simple and user-friendly interface  

---

## 🛠️ Technologies Used

- **Java (JDK 8+)**
- **Swing / JavaFX** (GUI)
- **MySQL** (Database)
- **JDBC** (Database Connectivity)

---

## 📂 Project Structure

```
GymManagementSystem/ 
├── Main.java
├── image
├── model/ 
├── lib/ 
| └── mysql-connector-j-9.4.0.jar
├── database.sql
├── sampleData.sql
├── README.md 
```
---

## ⚙️ Setup Instructions

1. Clone the repository
   ``` bash
   git clone https://github.com/fahismkvakeri-cpu/gym-management-system.git
   ```
   
Create the MySQL database

Import database.sql into MySQL

Run the project using your IDE (IntelliJ / NetBeans / Eclipse)


▶️ How to Run
-Open the project in your Java IDE
-Set JDK version to 8 or above
-download mysql-connector-j-9.4.0.jar into lib
-Run the Main.java file


for complie 
```bash
 javac -cp ".;lib/mysql-connector-j-9.4.0.jar" view/*.java model/*.java Main.javac
 ```

 for run
 ```bash
java -cp ".;lib/mysql-connector-j-9.4.0.jar" Main      
```


### 🎯 Future Enhancements
- Role-based login (Admin / Trainer / Member)
- Email & SMS notifications
- Monthly reports
- Online payment integration


👨‍💻 Author
Fahis M K

📜 License
This project is for educational purposes only.
