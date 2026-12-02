package com.proptrust.dto;

public class AmenityDto {
    private Long id;
    private String name;
    private String iconClass;
    private String category;

    public AmenityDto() {}

    public AmenityDto(Long id, String name, String iconClass, String category) {
        this.id = id;
        this.name = name;
        this.iconClass = iconClass;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIconClass() {
        return iconClass;
    }

    public void setIconClass(String iconClass) {
        this.iconClass = iconClass;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
