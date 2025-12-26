package person;

public class Address {
    private String streetName;
    private String nearbyLocation;
    private int pinCode;
    private String city;
    private String country;

    public Address(){}

    public Address(String streetName,String nearbyLocation,int pinCode,String city,String country){
        this.streetName = streetName;
        this.nearbyLocation = nearbyLocation;
        this.pinCode = pinCode;
        this.city = city;
        this.country = country;
    }

    // Setters

    public void setStreetName(String streetName){
        this.streetName = streetName;
    }

    public void setNearbyLocation(String nearbyLocation){
        this.nearbyLocation = nearbyLocation;
    }


    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    public void setCity(String city){
        this.city = city;
    }

    public void setCountry(String country){
        this.country = country;
    }

    // Getters

    public String getNearbyLocation(){
        return nearbyLocation;
    }

    public String getStreetName(){
        return streetName;
    }


    public int getPinCode(){
        return pinCode;
    }


    public String getCity(){
        return city;
    }

    public String getCountry(){
        return country;
    }
    // toString() method - THIS IS WHERE IT BELONGS!
    // This method is at the class level, not inside any other method

    @Override
    public String toString(){
        return "Address{" +
        "Street Name is '" + streetName + '\'' +
                ", nearby Location is '" + nearbyLocation + '\'' +
                ", City is '" + city + '\'' +
                ", Country is '" + country + '\'' +
                ", Pin Code is " + pinCode + '}';
    }
}
