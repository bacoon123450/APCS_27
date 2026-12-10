import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int p = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[p] = line;
			p++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        int amt1 = 0;
        int amt2 = 0;
        int amt3 = 0;
        int amt4 =0;
        
        for(int i = 0; i < passwords.length-1; i++ ){
            int z =0;
            boolean lvl1  = false;
            boolean lvl2  = false;
            boolean lvl3  = false;
            // ! @ # $ % ^ & *

            if(passwords[i].indexOf("!")!=-1){
                z++;
                lvl1 = true;
            }
            else if(passwords[i].indexOf("@")!=-1){
                z++;
                lvl1 = true;
            }
            else if(passwords[i].indexOf("#")!=-1){
                z++;
                lvl1 = true;
            }
            else if(passwords[i].indexOf("$")!=-1){
                z++;
                lvl1 = true;
            }
            else if(passwords[i].indexOf("%")!=-1){
                z++;
                lvl1 = true;
            }
            else if(passwords[i].indexOf("^")!=-1){
                z++;
                lvl1 = true;
            }
            else if(passwords[i].indexOf("&")!=-1){
                z++;
                lvl1 = true;
            }
            else if(passwords[i].indexOf("*")!=-1){
                z++;
                lvl1 = true;
            }
            else{
                lvl1=false;

            }
            if((passwords[i].length()>8)){
                z++;
                lvl2 = true;
            }
            if(z == 2){
                lvl3 = true;
            }
            if ((lvl1 == false)&&(lvl2 == false)){
                amt4++;
            }
            else if((lvl1 == true)&&(lvl2 == false)){
                amt1++;
            }
            else if((lvl2 == true)&&(lvl1 == false)){
                amt2++;
            }
            else if((lvl1 == true)&&(lvl2 == true)){
                amt3++;
            }

        }
        System.out.println("there are "+amt4+ " with level 0 protection");
        System.out.println("there are "+amt1+" with level 1 protection");
        System.out.println("there are "+amt2+" with level 2 protection");
        System.out.println("there are "+amt3+" with level 3 protection");

	}
}
