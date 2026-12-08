package com.disha.model;
import jakarta.persistence.*;
@Entity
public class Career {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String title; @Column(length=1500) private String description; private String skills; private String category;
 public Career() {}
 public Career(String t,String d,String s,String c){title=t;description=d;skills=s;category=c;}
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getSkills(){return skills;} public void setSkills(String v){skills=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
}
