package May30;

public abstract class Vehicle{
      double speed;

    public Vehicle(double speed) {
    }



    public void speed(double speed){
          this .speed=speed;
      }
    void fuel(){//concrete
        System.out.println("fuel");
    }

     abstract void move();//abstract
}