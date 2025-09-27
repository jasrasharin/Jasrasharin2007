import java.util.*;
public class Positive 
{
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    if(num1>0 && num2>0){
        if (num1>num2){
            System.out.println("The number "+num1+" is a large number..");
        }
        else{
            System.out.println("The number "+num2+" is a large number..");
        }
        
    }
    }
}