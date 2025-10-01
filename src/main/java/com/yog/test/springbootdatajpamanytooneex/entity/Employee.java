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