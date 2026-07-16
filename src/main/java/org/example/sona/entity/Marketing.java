package org.example.sona.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "marketers")
public class Marketing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String fullname;

    @Column(unique = true, nullable = false)
    private String email;

    @OneToOne
    @JoinColumn(
            name = "marketer_user_id",
            referencedColumnName = "id",
            unique = true,
            nullable = false
    )
    private Users user;



    public Marketing() {
    }

    public Marketing(String fullname, String email, Users user) {
        this.fullname = fullname;
        this.email = email;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }
}