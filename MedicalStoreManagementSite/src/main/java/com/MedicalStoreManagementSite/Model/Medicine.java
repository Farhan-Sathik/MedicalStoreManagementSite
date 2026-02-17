package com.MedicalStoreManagementSite.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int stock;

    private LocalDateTime addedTime;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    public Medicine() {
    }

    public Medicine(String name, int stock, LocalDateTime addedTime, User user) {
        this.name = name;
        this.stock = stock;
        this.addedTime = addedTime;
        this.user = user;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getStock() {
        return stock;
    }

    public LocalDateTime getAddedTime() {
        return addedTime;
    }

    public User getUser() {
        return user;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setAddedTime(LocalDateTime addedTime) {
        this.addedTime = addedTime;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
