import java.util.Scanner;
public class ascedingordercheckarry {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int size = sc.nextInt();
    int number[] =new int[size];
    for(int i=0;i<size;i++){
        number[i]=sc.nextInt();
    }
    boolean isAScending = true;
    for(int i=0;i<number.length-1;i++){
if(number[i]>number[i+1]){
    isAScending = false;
        }
    }
    if(isAScending){
        System.out.println("this arry is AScendign order:");
    }
    else{
        System.out.println("this arry is not AScendign order:");
    }
    sc.close();
    }
}
