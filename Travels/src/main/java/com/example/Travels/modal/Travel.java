package com.example.Travels.modal;

import jakarta.persistence.*;

@Entity
@Table(name = "Travel")
public class Travel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "name")
    private String name;

    @Column(name = "departure")
    private String departure;

    @Column(name = "destiny")
    private String destiny;

    @Column(name = "dep_time")
    private String depTime;

    @Column(name = "des_time")
    private String desTime;

    @Column(name = "price")
    private int price;

    public Travel() {
    }

    public Travel(String name, String departure, String destiny, int price, String depTime, String desTime) {
        this.name = name;
        this.departure = departure;
        this.destiny = destiny;
        this.price = price;
        this.depTime = depTime;
        this.desTime = desTime;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getDestiny() {
        return destiny;
    }

    public void setDestiny(String destiny) {
        this.destiny = destiny;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDepTime() {
        return depTime;
    }

    public void setDepTime(String depTime) {
        this.depTime = depTime;
    }

    public String getDesTime() {
        return desTime;
    }

    public void setDesTime(String desTime) {
        this.desTime = desTime;
    }

    @Override
    public String toString() {
        return "Travel [id=" + id +
               ", name=" + name +
               ", departure=" + departure +
               ", destiny=" + destiny +
               ", price=" + price +
               ", depTime=" + depTime +
               ", desTime=" + desTime + "]";
    }
}