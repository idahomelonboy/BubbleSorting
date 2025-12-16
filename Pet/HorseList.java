import java.util.ArrayList;
//By Ryker Pettit
//Software dev1 2.3
public class HorseList {
  public static void main(String[] args){

    ArrayList<Horse> Barn=new ArrayList<Horse>();

    Horse horse1=new Horse ("Dave",  2023);
    Horse horse2=new Horse("David",  2024);
    Horse horse3=new Horse("Thomas", 2024);
    System.out.println(horse1);
    System.out.println(horse2);
    System.out.println(horse3);
    Barn.add(horse1);
    Barn.add(horse2);
    Barn.add(horse3);

  }

}    