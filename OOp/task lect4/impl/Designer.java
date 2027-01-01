package impl;

public class Designer extends Employee{

    private double projectBonus;


    public Designer(int id, String name, double basicSalary , double projectBonus) {
        super(id, name, basicSalary);
        this.projectBonus = projectBonus;
    }



    @Override
    public double calculateSalary()
    {
        return basicSalary + projectBonus;
    }
}
