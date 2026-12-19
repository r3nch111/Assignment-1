package hotel;
public class Employee {
    private String name;
    private String job;
    private int salary;
    private boolean isWorking;
    private String shift;

    //constructor
    public Employee(){
        this.name = "";
        this.job = "undefined";
        this.salary = 0;
        this.isWorking = false;
        this.shift = "undefined";
    }
    public Employee(String name, String job, int salary, boolean isWorking, String shift){
        this.name = name;
        setJob(job);
        setSalary(salary);
        this.isWorking = isWorking;
        setShift(shift);
    }

    //methods
    public String getEmployeeInfo() {
        return "Name: " + name +
                ", Job: " + job +
                ", Salary: $" + salary +
                ", Shift: " + shift +
                ", Working: " + isWorking;
    }
    public void finishWork() {
        if (isWorking) {
            isWorking = false;
            System.out.println(name + " has finished work.");
        } else {
            System.out.println(name + " is not working right now.");
        }
    }

    //setter getter
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void setJob(String job){
        if("receptionist".equals(job)  || "doorman".equals(job) || "chambermaid".equals(job) || "maintenance worker".equals(job) ){
            this.job = job;
        } else System.out.println("incorrect job type");
    }
    public String getJob() {
        return this.job;
    }
    public void setSalary(int salary) {
        if(salary >= 0) this.salary = salary;
        else System.out.println("salary cannot be negative");
    }
    public int getSalary() {
        return this.salary;
    }
    public void setWorking(boolean working) {
        this.isWorking = working;
    }
    public boolean isWorking() {
        return this.isWorking;
    }
    public void setShift(String shift) {
        if("morning".equals(shift)  || "day".equals(shift) || "evening".equals(shift) || "night".equals(shift) ){
            this.shift = shift;
        } else System.out.println("incorrect shift time");
    }
    public String getShift() {
        return this.shift;
    }
}
