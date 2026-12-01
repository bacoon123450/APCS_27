/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] a = new int[100];
		for (int i = 0; i < a.length; i++){
			a[i] = (int)(Math.random()*101+1);
		}
		toStringArray(a);
		System.out.println(getArayAverage(a));
		System.out.println(getArrayMax(a));
		System.out.println(getArrayMin(a));


		
	}
	public static void toStringArray(int[] num){
		for (int i = 0; i< num.length-1; i++){
			System.out.print(num[i]+", ");
		}
		System.out.println(num[num.length-1]);

	}
	public static int getArayAverage(int[] num){
		int x =0;
		for (int i = 0; i<= num.length-1; i++){
			x = num[i]+x;
		}
		x = (x/num.length);
		return x;
	}
	public static int getArrayMax(int[] num){
		int x = 0;
		for (int i = 0; i<= num.length-1; i++){
			if(num[i]>x){
				x = num[i];
			}
		}
		return x;
	}
	public static int getArrayMin(int[] num){
		int x = num.length;
		for (int i = 0; i<= num.length-1; i++){
			if(num[i]<x){
				x = num[i];
			}
		}
		return x;
	}

}
