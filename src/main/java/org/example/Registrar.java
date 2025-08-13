package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "Registrars")
public class Registrar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int registrar_id;

    @Column(nullable = false)
    private String full_name;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getRegistrar_id() {
        return registrar_id;
    }

    public void setRegistrar_id(int registrar_id) {
        this.registrar_id = registrar_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    private String email;

    // Getters and Setters
}
