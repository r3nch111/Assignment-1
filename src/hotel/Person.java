package hotel;
public class Person {
    private String name;
    private int id;
    private int roomNumber;
    private static int count = 0;

    //constructor
    public Person(){
        this.name = "";
        this.id = 0;
        this.roomNumber = 0;
        count++;
    }
    public Person(String name, int id, int roomNumber){
        this.name = name;
        this.id = id;
        setRoomNumber(roomNumber);
        count++;
    }

    //methods
    public String getPersonInfo() {
        return "Name: " + name +
                ", ID: " + id +
                ", Room Number: " + roomNumber;
    }
    public void changeRoom(int newRoomNumber) {
        if (newRoomNumber > 0 && newRoomNumber < 251) {
            this.roomNumber = newRoomNumber;
            System.out.println(name + " moved to room " + newRoomNumber);
        } else System.out.println("Invalid room number!");
    }

    //setter getter
    public void setName (String name){
        this.name = name;
    }
    public String getName (){
        return this.name;
    }
    public void setId (int id){
        this.id = id;
    }
    public int getId(){
        return this.id;
    }
    public void setRoomNumber(int roomNumber){
        if(roomNumber>0 && roomNumber<251) this.roomNumber = roomNumber;
        else System.out.println("This room is not exist");
    }
    public int getRoomNumber(){
        return this.roomNumber;
    }
    public static int getCount(){
        return Person.count;
    }
}
