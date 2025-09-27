import java.util.*;
class Info
{
    public static void main(String arg[])
    {
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
    int age =sc.nextInt();
    float gpa = sc.nextFloat();
    String g = sc.next();
    System.out.println("Name:"+ name);
    System.out.println("Age:"+ age);
    System.out.println("CGPA:"+ gpa);
    System.out.println("Grade:"+ g);
    }
}