
package com.spb.dto;

public class JobResponse {

    private Long id;
    private String title;
    private String company;
    private String location;
    private String category;
    private boolean isActive;

    public JobResponse() {
    }

    public JobResponse(Long id, String title, String company,
                       String location, String category,
                       boolean isActive) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.location = location;
        this.category = category;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public String getCategory() {
        return category;
    }

    public boolean isActive() {
        return isActive;
    }
}
