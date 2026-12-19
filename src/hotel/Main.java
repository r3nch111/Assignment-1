package hotel;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("====== ROOMS ======");

        Room room1 = new Room();
        Room room2 = new Room(240,"single",false,150.99, room1.getOverall());
        Room room3 = new Room(98,"triple",true,390.99, room1.getOverall());

        System.out.println("Default: " + room1.getRoomInfo());
        System.out.println("Room 2: " + room2.getRoomInfo());
        System.out.println("Room 3: " + room3.getRoomInfo());
        room3.bookRoom();

        System.out.println("Room number before " + room1.getNumber());
        room1.setNumber(187);
        room1.setType("double");
        room1.setIsAvailable(false);
        room1.setPrice(240.99);
        System.out.println("Room number after " + room1.getNumber());

        System.out.println("Room type: " + room1.getType());
        System.out.println("Availability: " + room1.getIsAvailable());
        System.out.println("Price: " + room1.getPrice());
        System.out.println("Overall capacity: " + room1.getOverall());

        System.out.println("===== ALL HOTEL ROOMS =====");

        Room[] rooms = {room1, room2, room3};

        for (int i = 0; i < rooms.length; i++) {
            System.out.println("Room " + (i + 1) + ":");
            System.out.println(rooms[i].getRoomInfo());
        }

        System.out.println("====== PERSONS ======");

        Person person1 = new Person();
        Person person2 = new Person("Alex", 1, 108);
        System.out.println("Current amount of guests " + Person.getCount());

        System.out.println("Default person: " + person1.getPersonInfo());
        System.out.println("Person 2: " + person2.getPersonInfo());

        System.out.println("Name before: " + person1.getName());

        person1.setName("John");
        person1.setId(2);
        person1.setRoomNumber(98);

        System.out.println("Name after: " + person1.getName());
        System.out.println("Person ID: " + person1.getId());
        System.out.println("Person room: " + person1.getRoomNumber());

        Person person3 = new Person("Victor", 3, 67);
        System.out.println("Current amount of guests " + Person.getCount());

        person2.changeRoom(246);
        System.out.println(person2.getPersonInfo());


        System.out.println("====== EMPLOYEES ======");

        Employee employee1 = new Employee();

        System.out.println("Default employee: " + employee1.getEmployeeInfo());

        // Scanner input
        System.out.println("Enter employee name:");
        String name = scanner.nextLine();

        System.out.println("Enter employee job (receptionist, doorman, chambermaid, maintenance worker):");
        String job = scanner.nextLine();

        System.out.println("Enter employee salary:");
        int salary = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter employee shift (morning, day, evening, night):");
        String shift = scanner.nextLine();

        Employee employee2 = new Employee(name, job, salary, true, shift);

        System.out.println("Added employee:");
        System.out.println("Employee name: " + employee2.getName());
        System.out.println("Employee job: " + employee2.getJob());
        System.out.println("Employee working: " + employee2.isWorking());
        System.out.println("Employee shift: " + employee2.getShift());

        System.out.println("Salary before: $" + employee2.getSalary());

        employee2.setSalary(2500);

        System.out.println("Salary after: $" + employee2.getSalary());

        employee2.finishWork();
        System.out.println(employee2.getEmployeeInfo());

        scanner.close();
    }
}