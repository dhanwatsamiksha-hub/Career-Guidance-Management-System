package com.disha.model;
import jakarta.persistence.*;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false, unique=true) private String email;
 @Column(nullable=false) private String password;
 private String branch;
 private String yearOfStudy;
 private String role="STUDENT";
 public User() {}
 public User(String name,String email,String password){this.name=name;this.email=email;this.password=password;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getBranch(){return branch;} public void setBranch(String v){branch=v;}
 public String getYearOfStudy(){return yearOfStudy;} public void setYearOfStudy(String v){yearOfStudy=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
}
