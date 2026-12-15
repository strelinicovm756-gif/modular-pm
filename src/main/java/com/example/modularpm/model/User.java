package com.example.modularpm.model;

import jakarta.persistence.*;


@Entity
@Table(name = "users")

public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;
    @Column(name = "email", nullable = false, unique = true, length = 50)
    private String email;
    @Column(name = "password", nullable = false,length = 60)
    private String password;

    public User() {
    }

    public Long getId() {
        return id;
    }
    public String getFirstName(){ return firstName;}
    public String getLastName(){return lastName;}
    public String getEmail() {
        return email;
    }
    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setFirstName(String firstName){this.firstName = firstName;}
    //Test
    public void setId(Long id){
        this.id = id;
    }
}
