package dto;

import jakarta.validation.constraints.NotBlank;

public class HotelDto {

    private Long id;

    @NotBlank(message = "Hotel name cannot be blank")
    private String name;
    
    @NotBlank(message = "Hotel address cannot be blank")
    private String address;
    
    @NotBlank(message = "Hotel state cannot be blank")
    private String state;
    
    @NotBlank(message = "Hotel city cannot be blank")
    private String city;  // Added to match entity and repository

    public HotelDto() {
    }

    public HotelDto(Long id, String name, String address, String state, String city) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.state = state;
        this.city = city;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}