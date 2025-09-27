import java.util.*;
public class Positive 
{
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    if( num == 0)
    {
        System.out.println("The number "+num+" is zero..");
    }
    else if(num>0){
        System.out.println("The number "+num+" is a positive number..");
    }
    else{
        System.out.println("The number "+num+" is a negative number..");
    }
    }
}