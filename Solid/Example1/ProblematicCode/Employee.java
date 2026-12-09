package Solid.Example1.ProblematicCode;

public class Employee{
    private int id;
    private String name;
    private String address;
    public Employee(int id , String name , String address ){
        this.id = id;
        this.name = name;
        this.address = address;
    }
    public void printPerformaceReport(){
        System.out.println("performace report of employee: " + name);
    }
    public double computeSalary(){
        return 1000.0;
    }
    public void updateEmployee(){
        System.out.println("Employee data updated successfully!! ");
    }
    public void fetchEmplopyeeData(){
        System.out.println("Employ , data fetched !! ");
    }
}

//above class is trying to do too many things and the problem of doing too many things if you try to do too many things  in same piece of code you have too many resasons to change same piece of code
//compute salary -> if taxation changes we might need to update this function
//updaseEmplyee() -> if data storge options changes ( excel -> db) then this function needs  to change
//printperformacne() -> if report format changes we might need to updat thhis function

// because the above class is doing too many things there are too many reasons to update a code , and this is bad .
// thi violates single responsiblity principle ,

//. SRP -> States that there should be one and only one reaason to change a class / piece of code .
