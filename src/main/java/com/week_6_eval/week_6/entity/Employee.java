package com.week_6_eval.week_6.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

@Entity
@Table(name="employee")
public class Employee {
    @Id
    private long id;
    @Column(name="first_name")
    private String firstname;

    @Column(name="last_name")
    private String lastname;
    @Email
    private String email;
    private String department;
    private  double salary;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
