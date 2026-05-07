package br.unesp.cine.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Cellphone {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;

    private String number;

    @ManyToOne(optional=false)
    @JoinColumn(
        name="user_id",
        nullable=false
    )
    @JsonIgnore
    private User user;

    public Cellphone() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
