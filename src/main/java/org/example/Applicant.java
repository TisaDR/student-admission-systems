package org.example;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "Applicants")
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int applicant_id;

    @Column(nullable = false)
    private String full_name;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    private String phone_number;
    private String email;

    @Lob
    private byte[] photo;

    @Enumerated(EnumType.STRING)
    private Status status = Status.Pending;

    @Column(nullable = false)
    private String program_1;
    private String program_2;
    private String program_3;

    private boolean submitted = false;

    private Timestamp created_at;

    public int getApplicant_id() {
        return applicant_id;
    }

    public void setApplicant_id(int applicant_id) {
        this.applicant_id = applicant_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getProgram_1() {
        return program_1;
    }

    public void setProgram_1(String program_1) {
        this.program_1 = program_1;
    }

    public String getProgram_2() {
        return program_2;
    }

    public void setProgram_2(String program_2) {
        this.program_2 = program_2;
    }

    public String getProgram_3() {
        return program_3;
    }

    public void setProgram_3(String program_3) {
        this.program_3 = program_3;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public void setSubmitted(boolean submitted) {
        this.submitted = submitted;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }

    public Timestamp getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Timestamp updated_at) {
        this.updated_at = updated_at;
    }

    private Timestamp updated_at;


    // Add this field at the top with the others
    @Column(name = "photo_path")
    private String photoPath;

    // Add getter and setter
    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }


    public enum Status {
        Pending,
        Under_process,
        Accepted,
        Rejected,
        Conditionally_accepted
    }

    // Getters and Setters
}
