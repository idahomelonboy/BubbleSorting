public class Snake extends Pet{
    int numberOfMolts=0;



    public Snake(String name, int age){

        super(name,"Snake",age);

    }
    public boolean molt() {
        numberOfMolts++;
        System.out.println(name+"is trying to molt");
        System.out.println(name+"molting failed");
        return false; 
    }
}