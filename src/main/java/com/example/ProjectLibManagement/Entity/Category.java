package com.example.ProjectLibManagement.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Integer categoryid;

    @Column(name = "category_name", nullable = false, length = 50)
    private String categoryName;

    @Column(nullable = false, length = 50)
    private String department;

    @Column(name = "shelf_no", nullable = false, length = 10)
    private String shelfNo;

    @Column(name = "floor")
    private Integer floor=1;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Books> books = new ArrayList<>();

    public Category() {
    }

    public Category(Integer categoryid, String categoryName, String department, String shelfNo, Integer floor) {
        this.categoryid = categoryid;
        this.categoryName = categoryName;
        this.department = department;
        this.shelfNo = shelfNo;
        this.floor = floor;
    }

    public Integer getCategoryid() {
        return categoryid;
    }

    public void setCategoryid(Integer categoryid) {
        this.categoryid = categoryid;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getShelfNo() {
        return shelfNo;
    }

    public void setShelfNo(String shelfNo) {
        this.shelfNo = shelfNo;
    }

    public Integer getFloor() {
        return floor;
    }

    public void setFloor(Integer floor) {
        this.floor = floor;
    }
}

