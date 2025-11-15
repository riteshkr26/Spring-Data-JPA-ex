package com.example.Spring_Data_JPA_ex;

public class SprinhJPANotes {

    /*
Spring Data JPA Notes:

1. Introduction:
   - Spring Data JPA simplifies database operations in Spring Boot.
   - It uses ORM (Object Relational Mapping) to map Java objects to database tables.
   - JPA (Java Persistence API) is the specification, Spring Data JPA provides implementation.

2. Entity Creation:
   - Use @Entity annotation to mark a class as a database table.
   - Use @Id for primary key.
   - Define fields as table columns.
   - Example: Student class with RollNo, name, marks.

3. Repository:
   - Use JpaRepository interface for CRUD operations.
   - No need to write SQL manually for basic operations.
   - Example methods:
       findAll() → get all records
       findById(id) → get record by id
       save(entity) → insert or update record
       delete(entity) → delete record
       Custom queries using method naming:
           findByName(name)
           findByMarks(marks)
           findByMarksGreaterThan(marks)

4. Application Workflow:
   - Create ApplicationContext using SpringApplication.run().
   - Get beans for Entity and Repository.
   - Set data in Entity objects.
   - Save, update, delete, or fetch data using Repository methods.

5. Insert Data:
   - Create entity objects and set values.
   - repo.save(entity) → inserts data in table.

6. Fetch Data:
   - repo.findAll() → returns all records.
   - repo.findById(id) → returns record by id.
   - repo.findByName("name") → returns records matching name.
   - repo.findByMarksGreaterThan(value) → filter by condition.

7. Update Data:
   - Set new values in existing entity object.
   - repo.save(entity) → updates record if primary key exists.

8. Delete Data:
   - repo.delete(entity) → deletes record from table.

9. Search / Query DSL:
   - Use method naming conventions in Repository to create queries.
   - Example: findByMarksGreaterThan, findByName, etc.

10. JPA in JobApp Project:
    - Could use similar pattern for storing JobPost entities in database.
    - Mapping JobPost fields to table columns.
    - Use JobRepo as JpaRepository.

11. Loading Data and Entities:
    - Entities can be loaded via repo.findAll() or repo.findById().
    - Optional is used to handle null results safely.


*/

}
