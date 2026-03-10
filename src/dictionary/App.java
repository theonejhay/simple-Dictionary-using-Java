package dictionary;

import java.util.Scanner;
public class App {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Dictionary dictionary = new Dictionary();
        int choice;
        
        do {
            System.out.println("Karlo's Dictionary");
            System.out.println("-----------------------");
            System.out.println("Type 1 to Search a Word");
            System.out.println("Type 2 to Display All Words");
            System.out.println("Type 3 to Add a Word");
            System.out.println("Type 4 to Update a Word");
            System.out.println("Type 5 to Remove a Word");
            System.out.println("Type 0 to Exit Application");
            System.out.println("-----------------------");
            System.out.print("Choice: ");
            choice = input.nextInt();
       
            if (choice == 2) {
                dictionary.displayWords();
            } else if (choice == 3) {
                String word, definition, example;
                System.out.print("Enter word: ");
                word = input.next();
                System.out.print("Enter definition: ");
                definition = input.next();
                System.out.print("Enter example: ");
                example = input.next();
                Word w = new Word(word, definition, example);
                dictionary.addWord(w);
                System.out.println("New word added to dictionary.");
                System.out.println("--------------------------");
                System.out.println();
            } else if (choice == 5) {
                String word;
                System.out.print("Enter word: ");
                word = input.next();
                dictionary.removeWord(word);
                System.out.println("Word removed from the dictionary.");
                System.out.println("--------------------------");
                System.out.println();
            } 
            
            if (choice == 0) {
                System.exit(0);
            }
            
        } while (choice != 0);
        
    }
    
}
