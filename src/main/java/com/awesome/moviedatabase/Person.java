
package com.awesome.moviedatabase;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Person")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "P_ID")
    private int id;

    @Column(name = "P_Name", nullable = false, length = 100)
    private String name;

    @Column(name = "gender", length = 50)
    private String gender;

    @Column(name = "birthDate")
    private LocalDate birthDate;

    @Column(name = "birthPlace", length = 100)
    private String birthPlace;

    @Column(name = "biography", nullable = false, columnDefinition = "MEDIUMTEXT")
    private String biography;

    public Person() {
    }

    public Person(String name, String gender, LocalDate birthDate,
            String birthPlace, String biography) {
        this.name = name;
        this.gender = gender;
        this.birthDate = birthDate;
        this.birthPlace = birthPlace;
        this.biography = biography;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public String getBiography() {
        return biography;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }
}
