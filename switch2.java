import java.util.Scanner;
public class switch2 {
    public static void main(String[]args){
        Scanner userin = new Scanner(System.in);
        System.out.println("hello chaption:");
        String caption1 = userin.nextLine();
        String meneger = caption1;
        int simpole;
        switch (meneger) {
            case "+": 
                simpole=5*4;
                System.out.println("multipication is " + simpole);   
                          break;
        
            default:
            System.out.println("invailid command:");
                break;
        }
        userin.close();
    }
}
