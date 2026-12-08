TRAINING INSTITUTE MANAGEMENT SYSTEM

1. Extract this ZIP file.
2. Open training_institute_db.sql in MySQL Workbench and run it.
3. Open DBConnection.java and replace "your_password" with your MySQL root password.
4. Put mysql-connector-j-9.5.0.jar in this project folder.
5. Open CMD in this folder and run:

javac -cp ".;mysql-connector-j-9.5.0.jar" *.java
java -cp ".;mysql-connector-j-9.5.0.jar" Main

Files:
DBConnection.java       - MySQL connection
Student.java            - Student model
Course.java             - Course model
Enrollment.java         - Enrollment model
InstituteDAO.java       - JDBC database operations
InstituteService.java   - Business logic
Main.java               - Console menu
training_institute_db.sql - Database and table creation

Text input uses Scanner.next(), so enter multiword names with underscores,
for example Java_Full_Stack.
