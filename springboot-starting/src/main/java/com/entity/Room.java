package com.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @Column(name = "room_number", nullable = false)
    private String roomnumber;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "room_type", nullable = false)
    private String roomtype;

    @Column(nullable = false)
    private boolean available = true;

    // Constructors
    public Room() {}

    public Room(String roomnumber, BigDecimal price, String roomtype, boolean available, Hotel hotel) {
        this.roomnumber = roomnumber;
        this.price = price;
        this.roomtype = roomtype;
        this.available = available;
        this.hotel = hotel;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public String getRoomnumber() {
        return roomnumber;
    }

    public void setRoomnumber(String roomnumber) {
        this.roomnumber = roomnumber;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getRoomtype() {
        return roomtype;
    }

    public void setRoomtype(String roomtype) {
        this.roomtype = roomtype;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", roomnumber='" + roomnumber + '\'' +
                ", price=" + price +
                ", roomtype='" + roomtype + '\'' +
                ", available=" + available +
                ", hotelId=" + (hotel != null ? hotel.getId() : null) +
                '}';
    }
}