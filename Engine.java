interface Engine1 {
void start();
void stop();
}
interface Body{
void design();
void color();
}
class Car implements Engine1,Body{
public void start(){
System.out.println("Car engine started");

}
public void stop(){

System.out.println("Car engine stopped");
}

public void design(){
System.out.println("Car design is sleek and modern");
}
public void color(){

System.out.println("Car color is red");
}}

 public class Engine {
public static void main(String args[]){
Car myCar=new Car();

myCar.start();
myCar.design();     

myCar.color();
myCar.stop();
}
 }
