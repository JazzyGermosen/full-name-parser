package com.pluralsight;

import java.util.Scanner;

public class fullNameParser {

    //creating a scanner outside in order to call for it at any time regardless of method
    public static Scanner nameScanner = new Scanner(System.in);

    public static void main(String[] args) {


        // user needs to enter name in 2 formats
        //first last  || first middle last
        // .trim() and trim the name in case there is whitespace
        // Show that if there is no middle name print out (none)

        //creating a print statement that will ask the user to print their full name
        //calling for the user to enter their name
        //having it so that it will have the user enter their name after the question
        // i needed to create a reuseable method so that i would be able to make it simpler
        String fullName = askQuestion("please enter your name: ");
        //adding trim so that it will cut out any whitespace
        //now that we have the users full name what i need to do next is print out each part of the name
        // print first name on one line, middle name on a new line, ect.

        System.out.print("the name provided was: " + fullName);

        // so i was kinda right to use split but i fot conffused on if i should use subtring as well
        // i could have used both but i just didnt understand what wouldve been the right way to write it
        String[] namePieces = fullName.split(" ");
        //switch statement is meant to be used so that i can look for stuff like length and what not
        switch (namePieces.length){
            case 2:
                System.out.println("First Name: " + namePieces[0]);
                System.out.println("Middle Name: " + "none");
                System.out.println("Last Name: " + namePieces[1]);
                break;
            case 3:
                System.out.println("First Name: " + namePieces[0]);
                System.out.println("Middle Name: " + namePieces[1]);
                System.out.println("Last Name: " + namePieces[2]);
                break;
            default:
                System.out.println("You provided an invalid name");
        }



    }

    public static String askQuestion (String theQuestion){
        System.out.println(theQuestion);
        String answer = nameScanner.nextLine();
        return answer.trim();

    }

}

}
