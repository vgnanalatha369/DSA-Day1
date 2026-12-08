ADVANCED JDBC - TRAINING INSTITUTE MANAGEMENT SYSTEM

1. Open database.sql in MySQL Workbench and execute it.
2. Open DBConnection.java.
3. Change PASSWORD to your MySQL root password.
4. Add MySQL Connector/J to the project's referenced libraries.
   Official download: https://dev.mysql.com/downloads/connector/j/
5. Keep all Java files in the same source folder (default package).
6. Run TrainingInstituteMain.java.

Files:
Student.java
Course.java
Enrollment.java
DBConnection.java
StudentDAO.java
CourseDAO.java
EnrollmentDAO.java
TrainingInstituteService.java
TrainingInstituteMain.java
database.sql

Note:
- Student deletion is prevented by the foreign key if enrollment rows exist.
- Pending fee = course fee - amount paid.
- Enrollment uses a database transaction with commit and rollback.
- This learning project uses double for money; BigDecimal is preferred
  for production financial applications.
