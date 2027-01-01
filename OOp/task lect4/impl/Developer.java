package impl;

public class Developer extends Employee {

    public double bonus ;

    public Developer(int id , String name , double bouns , double bonus) {
        super(id , name , bouns);
        this.bonus = bonus;
    }


//    public void displayinfo()
//    {
//        System.out.printf("your id is : " + id + " your name is : " + name + " basicSalary is : " + bouns);
//    }



    @Override
    public double calculateSalary()
    {
       return basicSalary + bonus;
    }
}
