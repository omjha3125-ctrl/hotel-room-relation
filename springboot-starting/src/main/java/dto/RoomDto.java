package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class RoomDto {
    private Long id;
    
    @NotBlank(message = "Room number cannot be blank")
    private String roomnumber;
    
    @NotNull(message = "Price cannot be null")
    private BigDecimal price;
    
    @NotBlank(message = "Room type cannot be blank")
    private String roomtype;
    
    private boolean available;
    
    @NotNull(message = "Hotel ID cannot be null")
    private Long hotelId;

    // Constructors
    public RoomDto() {}

    public RoomDto(String roomnumber, BigDecimal price, String roomtype, boolean available, Long hotelId) {
        this.roomnumber = roomnumber;
        this.price = price;
        this.roomtype = roomtype;
        this.available = available;
        this.hotelId = hotelId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    @Override
    public String toString() {
        return "RoomDto{" +
                "id=" + id +
                ", roomnumber='" + roomnumber + '\'' +
                ", price=" + price +
                ", roomtype='" + roomtype + '\'' +
                ", available=" + available +
                ", hotelId=" + hotelId +
                '}';
    }
}