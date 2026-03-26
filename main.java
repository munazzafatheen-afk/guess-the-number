import java.util.Scanner;
import java.util.scanner;
public class main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(system.in);
    int mynumber = (int)(Math.random()*100);
    int usernumber = 0;
    do{
        System.out.println("guess my number :");
        usernumber = sc.nextInt();
        if(usernumber == mynumber){
            System.out.println("wow .. correct number!!");
            break;
        }
        else if(usernumber > mynumber) {
            System.out.println("ohh no ... your number is too large");
        }
        else{
            System.out.println("offfoo your number is too small");
        }
    }while(usernumber >=0);
    System.out.println("my number was :");
    System.out.println(mynumber);
    }
}