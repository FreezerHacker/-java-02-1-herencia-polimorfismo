package phones;


public class Smartphone extends Phone implements Camera, Clock {


 public Smartphone(String brand, String model) {

     super (brand, model);

 }
    @Override
    public void takePhoto() {

        System.out.println("Picture done");


    }

    @Override
    public void ringAlarm() {

     System.out.println("Ring Ring Alarms sounds");

    }
}