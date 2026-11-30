package phones;
import java.util.Scanner;

public class Phone {

    protected String brand;
    protected String model;

    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public void Call(String tlfnumb) {
        System.out.println("Calling to number: " +tlfnumb);
    }
}
