package com.example.web.jpa.concept.webapplication;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    /*@OneToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;*/
    
   /* @OneToMany(mappedBy = "user")
    private List<Order> orders;*/
    
    // getters & setters
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
  /*  @ManyToMany
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
   private List<Role> roles;*/
    
  
}