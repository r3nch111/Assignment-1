package hotel;
public class Room {
    private int number;
    private String type;
    private boolean isAvailable;
    private double price;
    private final int overall;

    //constructors
    public Room() {
        this.number = 0;
        this.type = "non-typed";
        this.isAvailable = false;
        this.price = 0;
        overall = 250;
    }

    public Room(int number, String type, boolean isAvailable, double price, int overall){
        setNumber(number);
        setType(type);
        this.isAvailable = isAvailable;
        setPrice(price);
        this.overall = overall;
    }

    //methods
    public String getRoomInfo() {
        return "Room number: " + number +
                ", Type: " + type +
                ", Available: " + isAvailable +
                ", Price: $" + price;
    }
    public void bookRoom() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Room " + this.number + " successfully booked!");
        } else System.out.println("Room " + this.number + " is already occupied!");
    }

    //setter getter

    public void setNumber (int number){
        if(number>0 && number<251) this.number = number;
        else System.out.println("Room " + this.number + " is not exist");
    }
    public int getNumber (){
        return this.number;
    }
    public void setType (String type){
        if("single".equals(type)  || "double".equals(type) || "triple".equals(type) ) this.type = type;
        else System.out.println("incorrect room type");
    }
    public String getType (){
        return this.type;
    }
    public void setIsAvailable (boolean isAvailable){
        this.isAvailable = isAvailable;
    }
    public boolean getIsAvailable(){
        return this.isAvailable;
    }
    public void setPrice(double price){
        if(price >= 0) this.price = price;
        else System.out.println("price cannot be negative");

    }
    public double getPrice(){
        return this.price;
    }
    public int getOverall(){
        return this.overall;
    }

}

