package com.example.examLav.model;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "clienti")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nume;
    @Column(nullable = false)
    private String email;
    @OneToMany(mappedBy = "client",cascade = {CascadeType.ALL},orphanRemoval = true)
    private List<Comanda> comenzi;

    public Client(){
    }

    public Client(String nume, String email) {
        this.nume = nume;
        this.email = email;
    }

    public Long getId() {
        return id;
    }


    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Comanda> getComenzi() {
        return comenzi;
    }

    public void setComenzi(List<Comanda> comenzi) {
        this.comenzi = comenzi;
    }
}
