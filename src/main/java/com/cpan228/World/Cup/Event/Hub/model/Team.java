package com.cpan228.World.Cup.Event.Hub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String country;

    private String confederation;

    private int rank;

    private String flagUrl;


    // Required by JPA
    public Team() {
    }


    // Constructor without ID (used when saving new records)
    public Team(String name, String country, String confederation, int rank, String flagUrl) {
        this.name = name;
        this.country = country;
        this.confederation = confederation;
        this.rank = rank;
        this.flagUrl = flagUrl;
    }


    // Constructor with ID (fixes your TeamService.java error)
    public Team(Long id, String name, String country, String confederation, int rank, String flagUrl) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.confederation = confederation;
        this.rank = rank;
        this.flagUrl = flagUrl;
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


    public String getCountry() {
        return country;
    }


    public void setCountry(String country) {
        this.country = country;
    }


    public String getConfederation() {
        return confederation;
    }


    public void setConfederation(String confederation) {
        this.confederation = confederation;
    }


    public int getRank() {
        return rank;
    }


    public void setRank(int rank) {
        this.rank = rank;
    }


    public String getFlagUrl() {
        return flagUrl;
    }


    public void setFlagUrl(String flagUrl) {
        this.flagUrl = flagUrl;
    }
}