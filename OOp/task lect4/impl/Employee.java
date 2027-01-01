package impl;

public  abstract class Employee {

    public int id;
    public String name;
    public double basicSalary;


    public Employee(int id , String name , double basicSalary)
    {
        this.id = id ;
        this.name = name ;
        this.basicSalary = basicSalary;
    }



    public void displayinfo()
    {
        System.out.println("your id is : " + id + " your name is : " + name + " basicSalary is : " + basicSalary);
    }




    abstract public double calculateSalary();


}
