import java.io.File;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        double total = 0;
        Bottle water = new Bottle(1000.0);
        
        //Test cases, work one at a time
        //double amt = water.updateAmount(600.0);
        //System.out.println(amt);

        //double amt2 = water.updateAmount(500.0);
        //System.out.println(amt2);

        //double amt3 = water.updateAmount(00.0);
        //System.out.println(amt3);

        Bottle shampoo = new Bottle(40.0);

        //double amt4 = shampoo.updateAmount(10.0);
        //System.out.println(amt4);

        //double amt5 = shampoo.updateAmount(40.0);
        //System.out.println(amt5);

        File f = new File("bottles.txt");
        Scanner s = new Scanner(f);
        while (s.hasNextLine()) {
            Bottle cola = new Bottle(s.nextInt());
            total = cola.updateAmount(s.nextInt());
            total = cola.updateAmount(s.nextInt());
            total = cola.updateAmount(s.nextInt());
            total = cola.updateAmount(s.nextInt());
            total = cola.updateAmount(s.nextInt());
            total = cola.updateAmount(s.nextInt());
            total = cola.updateAmount(s.nextInt());
            System.out.println(total);
            }
    }
}