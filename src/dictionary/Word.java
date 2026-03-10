package dictionary;

public class Word {
    
    String word;
    String definition;
    String example;

    public Word(
            String word, 
            String definition, 
            String example) {
        this.word = word;
        this.definition = definition;
        this.example = example;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }
    
    @Override
    public String toString() {
        return "Word: "  + word + "\n" + 
               "Definition: " + definition + "\n" +
               "Example: " + example;
    }
    
    
}
