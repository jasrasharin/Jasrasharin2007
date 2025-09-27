/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class Reverse
{
	public static void main(String[] args)
	{
		Scanner sc =  new Scanner(System.in);
		String a = sc.nextLine();
		StringBuilder s = new StringBuilder(a);
		//int l = a.length();
		StringBuilder r = s.reverse();
		//for(int i = l-1;i>=0;i--){
		  // r=r+a.charAt(i);
		//}
		System.out.println("Reversed String: "+r);
	}
}
