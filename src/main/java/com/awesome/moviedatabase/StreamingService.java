
package com.awesome.moviedatabase;

import jakarta.persistence.*;

@Entity
@Table(name = "StreamingService")
public class StreamingService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "S_ID")
    private int id;

    @Column(name = "S_Name", nullable = false, length = 100)
    private String name;

    @Column(name = "companyOwner", nullable = false, length = 100)
    private String companyOwner;

    @Column(name = "S_Description", columnDefinition = "MEDIUMTEXT")
    private String description;

    public StreamingService() {
    }

    public StreamingService(String name, String companyOwner, String description) {
        this.name = name;
        this.companyOwner = companyOwner;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompanyOwner() {
        return companyOwner;
    }

    public void setCompanyOwner(String companyOwner) {
        this.companyOwner = companyOwner;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
