/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");

		
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		
	}

	public static void printArray(String[] arr){
		for(int i = 0; i<arr.length; i++){
			if(i == arr.length-1){
				System.out.print(arr[i]);
			}
			else{
				System.out.print(arr[i]+", ");
			}
		}

	}

	public static void leftShift(String [] arr){
		int x = arr.length;
		String fred ="";
		String steve = "";
		for(int i = 0; i < arr.length; i++){
			if(i<=0){
				fred = arr[i];
				steve = arr[x-1];
				arr[x-1]=fred;
				arr[i]=steve;

			}
			else{
				fred =arr[i];
				steve = arr[i-1];
				arr[i-1]=fred;
				arr[i]=steve;
			}
		}

	}

	public static void leftShift(String [] arr, int num){
		for (int y = 0; y < num; y++){
			int x = arr.length;
			String fred ="";
			String steve = "";
			for(int i = 0; i<arr.length; i++){
				if(i<=0){
					fred= arr[i];
					steve = arr[x-1];
					arr[x-1]=fred;
					arr[i]=steve;
					}
				else{
					fred =arr[i];
					steve = arr[i-1];
					arr[i-1]=fred; 
					arr[i]=steve;
				}
				
			}
		}	
	}
}
	