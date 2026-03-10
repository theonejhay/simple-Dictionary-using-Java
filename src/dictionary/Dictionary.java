package dictionary;

import java.util.HashMap;

public class Dictionary {
    
    HashMap<String, Word> dictionary = new HashMap<>();

    public Dictionary() {}
    public Dictionary(Word[] words) {
        for (Word word: words) {
            dictionary.put(word.word, word);
        }
    }
    
    public void addWord(Word word) {
        dictionary.put(word.word, word);
    }
    
    public void updateWord() {
        //
    }
    
    public void removeWord(String word) {
        dictionary.remove(word);
    }
   
    public void displayWords() {
        if (dictionary.size() < 1) {
            System.out.println("Dictionary is Empty");
        } else {
            System.out.println("Words in the Dictionary");
            System.out.println("--------------------------");
            for (Word word: dictionary.values()) {
                System.out.println(word.toString());
                System.out.println();
            }
        }
        System.out.println("--------------------------");
        System.out.println();
    }
    
    
}
