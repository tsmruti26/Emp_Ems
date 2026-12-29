package com.ems;

import java.time.LocalDate;
import javax.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dob;
    private String gender;
    private String address;
    private String city;
    private String state;
    @Column(unique = true, nullable = false)
    private String loginId;
    private String passwordHash;

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String v) { name = v; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate v) { dob = v; }
    public String getGender() { return gender; }
    public void setGender(String v) { gender = v; }
    public String getAddress() { return address; }
    public void setAddress(String v) { address = v; }
    public String getCity() { return city; }
    public void setCity(String v) { city = v; }
    public String getState() { return state; }
    public void setState(String v) { state = v; }
    public String getLoginId() { return loginId; }
    public void setLoginId(String v) { loginId = v; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String v) { passwordHash = v; }
}
