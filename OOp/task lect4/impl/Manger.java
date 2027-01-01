package impl;

public class Manger  extends Employee{

    public double allowance ;



    public Manger(int id , String name , double basicSalary , double allowance )
    {
        super(id, name, basicSalary);
        this.allowance = allowance;
    }


//
//    public void displayinfo()
//    {
//        System.out.printf("your id is : " + id + " your name is : " + name + " basicSalary is : " + allowance);
//    }



    @Override
    public double calculateSalary()
    {
        return basicSalary + allowance;
    }
}
