/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your full name. (no middle)");
		String fred = sc.nextLine();
		System.out.print("your last name is:");
		System.out.println(fred.substring(fred.indexOf(" ")));


		
	}
}
