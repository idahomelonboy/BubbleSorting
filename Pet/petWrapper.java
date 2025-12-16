// computer dev 3.2
import java.util.ArrayList;
import java.util.Collections;

public class petWrapper {

   static public void main(String [] args){
   
   Pet pet1=new Pet ("Tim", "Dog",5);
   Snake pet2=new Snake( "Slinky", 2);
   Fish pet3=new Fish( "Bubbles", 1);
System.out.println(pet1);  
System.out.println(pet2);
System.out.println(pet3);
   ArrayList<Pet> zoo =new ArrayList();
   zoo.add(pet1);
   zoo.add(pet2);
   zoo.add(pet3);
   System.out.println(zoo);
   Collections.sort(zoo);
   System.out.println(zoo);
}
}