## 2.Association Mapping (1...1/1...*/*...1/*...*) and Joins (multiple tables)

```
IS-A |  HAS-A

 1. Employee IS-A Person

 2. Car HAS-A Engine

 3. Book HAS-A Author

 4. Product HAS-A Model

 5. Department HAS-A Employee

 6. Car IS-A Vehicle

 7. Country HAS-A State

 IS-A : extends / implements
 HAS-A : Association Mapping
```

- implemting HAS-A Relation between two or more entites is called as Association Mapping

```
1...1 / 1...* /*...1 / *...*

        1...1
   Car HAS-A Engine

         1...*
  Department HAS-A Employee

         1...*
   Country HAS-A State

            1...1
    IdCard  HAS-A  Employee

           *....*
    Student HAS-A Course
      1...* + *...1 = *...*
```

- Here two tables are created and connected. One Table PK is connected with another table FK.
- based on relation FK column is created at selected table

```
 -----------------------------------------------------
      Non-Collection                 Collection-Type
 -----------------------------------------------------
							1...1				              1...*

							*...1				              *...*
```

### Association Mapping
				                 (HAS-A Relation)

```
=> Multiplicity (Relations)
   1...1
   1...*
   *...1
   *...*
 ------------------------------------------------	
   Non Collection                 Collection
 ------------------------------------------------
     1...1                         1...*
     *...1                         *...*
=> two tables are connected using PK-FK concept.
  ie one table PK connected with another table FK.
```

<img src="./src/main/resources/images/note.png" alt="association-mapping" style="zoom: 50%;" />

## **NOTE :**

📌***Coding steps :***

1. Define two classes
2. Create HAS-A variable in Parent class
3. Check for Collection or Non-Collection
4. Apply Multiplicity Annotation at HAS-A variable
   1...1      @OneToOne

   1...*      @OneToMany
   *...1      @ManyToOne
   *.…*      @ManyToMany

5. Add JoinColumn / JoinTable[*...*] at Has-A Variable  *** check output with tables

<img src="./src/main/resources/images/4types.png" alt="association-mapping" style="zoom: 50%;" />

## 1) MANY TO ONE EXAMPLE

<img src="./src/main/resources/images/manytoone.png" alt="association-mapping" style="zoom: 50%;" />

- Step 1: ENTITY :

```java
package com.yog.test.springbootdatajpamanytooneex.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "emptab")
public class Employee {
    @Id
    @Column(name = "eid")
    private Integer empId;
    @Column(name = "ename")
    private String empName;

    @ManyToOne
    @JoinColumn(name = "didFk")
    private Department dob; //HAS-A

}

```

```java
package com.yog.test.springbootdatajpamanytooneex.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "depttab")
public class Department {
    @Id
    @Column(name = "did")
    private Integer deptId;
    @Column(name = "dname")
    private String deptName;

}
```

- Step 2: Repository :

```java
package com.yog.test.springbootdatajpamanytooneex.repository;

import com.yog.test.springbootdatajpamanytooneex.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {

}

```

```java
package com.yog.test.springbootdatajpamanytooneex.repository;

import com.yog.test.springbootdatajpamanytooneex.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
```

- Step 3:  Runner Class :

```java
package com.yog.test.springbootdatajpamanytooneex.runners;

import com.yog.test.springbootdatajpamanytooneex.entity.Department;
import com.yog.test.springbootdatajpamanytooneex.entity.Employee;
import com.yog.test.springbootdatajpamanytooneex.repository.DepartmentRepository;
import com.yog.test.springbootdatajpamanytooneex.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

public class TestAppRunners {
    @Component
    public class TestDataInsertRunner implements CommandLineRunner {

        @Autowired
        private DepartmentRepository drepo;

        @Autowired
        private EmployeeRepository erepo;

        public void run(String... args) throws Exception {
            Department d1 = new Department(1501, "DEV");
            Department d2 = new Department(1502, "QA");

            drepo.save(d1);
            drepo.save(d2);

            Employee e1 = new Employee(10, "AJAY", d1);
            Employee e2 = new Employee(11, "SYED", d1);
            Employee e3 = new Employee(12, "SAM", d2);
            Employee e4 = new Employee(13, "RAM", d2);

            erepo.save(e1);
            erepo.save(e2);
            erepo.save(e3);
            erepo.save(e4);
        }

    }
}

```

- Step 4: application.properties:

```java
spring.application.name=SpringBootDataJpaManyToOneEx

# Server Config
server.port=9992

# Database Config
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/SpringBootDataJpaManyToOneEx
spring.datasource.username=root
spring.datasource.password=Meow@123456

#DDL-auto
spring.jpa.hibernate.ddl-auto=update
# you can have create(creates schema and tables fr you),update (updates if any changes on schema or table configured),none

# ORM Config --> which converts ur method into a Query based on ur DB Drivers.
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect

# to see queries on console
spring.jpa.show-sql=true
#format sql
spring.jpa.properties.hibernate.format_sql=true

# Note : if you are using camelCasing in ur entity then it will add "_" by default while creation of schema to overcome this we can add below prop
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
# example if my entity has private String productDescription without above prop in schema it will create product_description as column by default
# if u add above prop then it will create column as defined on entity
# other workaround is using @Column on entity class on top of ur parameter.

#after spring 2.5 version you have to tel spring to load this file
#spring.sql.init.mode=embedded
#ALWAYS,Always initialize the database.
#EMBEDDED, Only initialize an embedded database.
#NEVER Never initialize the database.
spring.jpa.defer-datasource-initialization=true

```
