package com.example.ProjectLibManagement.Entity;

import jakarta.persistence.*;

@Entity
@Table(name ="books")
public class Books {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Integer id;

     @Column(name = "books_name", nullable = false, length = 100)
     private String bookName;

     @Column(nullable = false, length = 50)
     private String author;

     @ManyToOne(fetch=FetchType.EAGER)
     @JoinColumn(name = "category_id")
     private Category category;

     @Column(nullable = false)
     private Double price;

     @Column(nullable = false)
     private Integer quantity;

    public Books() {
    }

    public Books(Integer id, String bookName, String author, Category category, Double price, Integer quantity) {
        this.id = id;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
