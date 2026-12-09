package Solid.Example1.BetterCode;
public class Employee{
    private int id;
    private String name;
    private String address;
    public Employee(int id , String name , String address){
        this.id = id;
        this.name = name;
        this.address = address;
    }
    public int getEmployeeIf(){
        return id;
    }
    public String getEmployeeName(){
        return name;
    }
    public String getEmployeeAddress(){
        return address;
    }
}