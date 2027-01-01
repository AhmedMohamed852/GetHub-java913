import impl.Designer;
import impl.Developer;
import impl.Employee;
import impl.Manger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Employee developer = (Developer) new Developer(1 ,"Ahmed" , 15000 , 1000);
        developer.displayinfo();
        System.out.println(developer.calculateSalary());

        Employee manger = new Manger(2 , "Omar" , 20000 , 2000);
        manger.displayinfo();
        System.out.println(manger.calculateSalary());

        Employee designer  = new Designer(3 , "yaser" , 20000 , 3000);
        designer.displayinfo();
        System.out.println(designer.calculateSalary());







    }
}