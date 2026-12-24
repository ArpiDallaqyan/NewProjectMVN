package javaStreams;

public class Apartment {
    private String address;
    private int numberOfRooms;
    private boolean isBalconyPresence;

    public Apartment(String address, int numberOfRooms, boolean isBalconyPresence) {
        this.address = address;
        this.numberOfRooms = numberOfRooms;
        this.isBalconyPresence = isBalconyPresence;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public boolean isBalconyPresence() {
        return isBalconyPresence;
    }

    public void setBalconyPresence(boolean balconyPresence) {
        isBalconyPresence = balconyPresence;
    }
}
