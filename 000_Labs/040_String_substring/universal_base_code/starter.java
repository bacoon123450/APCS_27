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
		System.out.println("Give me a sentance I will give you the letters");
		String fred = sc.nextLine();
		for (int i = 0; i < fred.length(); i++){
			System.out.println(fred.substring(i,i+1));
		}


		
	}
}
