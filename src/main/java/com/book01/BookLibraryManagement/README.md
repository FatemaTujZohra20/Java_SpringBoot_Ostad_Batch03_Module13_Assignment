## 📘 Database Verification Guide (H2 Console)
After running the application and posting the sample data via Postman, 
please navigate to the H2 Console to verify data persistence and logic accuracy.

URL: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:librarydb

Credentials: sa / password

1. Basic Data Integrity
   Use these queries to verify that all records were mapped correctly from the Java Entity to the BOOKS table.

SQL

-- View all records to verify @Entity mapping

`SELECT * FROM BOOKS;`

-- Verify total count of successfully migrated records

`SELECT COUNT(*) AS Total_Records FROM BOOKS;`
2. Business Logic Verification (Advanced Enum)
   These queries verify that the Genre Enum and the Loan Period logic are functioning at the database level.

SQL

-- Check distribution of books by Genre (Stored as Enum Strings)

`SELECT GENRE, COUNT(*) AS Count
FROM BOOKS
GROUP BY GENRE;`

-- Find books with specific lending terms (e.g., Fantasy books with 30-day loans)

-- Note: Loan period is calculated in Java but can be verified by Genre type here.

`SELECT TITLE, AUTHOR, GENRE FROM BOOKS WHERE GENRE = 'FANTASY';`
3. Aggregate Requirements (Task 9)
   This query verifies the logic for the Publication Summary requirement using SQL aggregates, 
which should match the output of the /summary API endpoint.

SQL

-- Verify Summary Logic: Count and Sum of Available Copies per Publisher

`SELECT PUBLICATION,
COUNT(*) AS Total_Books,
SUM(AVAILABLE_COPIES) AS Total_Available_Stock
FROM BOOKS
WHERE PUBLICATION = 'Penguin'
GROUP BY PUBLICATION;`

4. Schema Constraint Validation
   Verify that the @Size, @ValidYear, and @Column constraints are reflected in the table structure.

SQL

-- Inspect the schema metadata

`SHOW COLUMNS FROM BOOKS;`

-- Verify that no publication year exceeds the current year (Constraint: @ValidYear)

`SELECT TITLE, PUBLICATION_YEAR FROM BOOKS
ORDER BY PUBLICATION_YEAR DESC;`

Technical Note:

In-Memory Storage: The database is currently configured in mem mode for performance during evaluation. 
Data will reset upon application restart.

Case Sensitivity: JPQL queries in the service layer handle case-insensitivity (using LOWER()), 
but raw SQL queries in the H2 console are case-sensitive regarding the column data.