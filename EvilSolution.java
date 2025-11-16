import java.util.ArrayList;
import java.util.HashMap;


public class EvilSolution {
    private ArrayList<String> target;
    private ArrayList<Character> partialSolution;
    private int missingChars;

    // constructor
    public EvilSolution(ArrayList<String> target, int wordLength) {
        this.target = target;
        this.missingChars = wordLength;
        this.partialSolution = new ArrayList<>(missingChars);
        for (int i = 0; i < wordLength; i++) {
            partialSolution.add('_');
        }
    }

    public boolean isSolved() {
        return missingChars == 0;
    }

    public void printProgress() {
        for (char c : partialSolution) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public ArrayList<String> getTarget() {
        return target;
    }

    private void setTarget(ArrayList<String> newTarget) {
       this.target = newTarget;
    }

    // passing a char guess, what we should do:
    // 1. according to char guess, put strings in target list into a new hashmap, key = specific word family's pattern, value = ArrayList of words
    // 2. traverse this hashmap, and find the largest ArrayList, which will then become the new target list
    // note: the above processes should be conducted when size of target > 1

    public boolean addGuess(char guess) { // generate the trickiest pattern and return correctness
        boolean guessCorrect = false;
        String bestPattern = generateNewTarget(guess); // find the evilest pattern
        // from now on the bestPattern for this round has been determined, which corresponds to the "target" of original version
        // traverse the bestPattern to see whether it contains any char guess
        for (int i = 0; i < bestPattern.length(); i++) {
            if (bestPattern.charAt(i) == guess) {
                partialSolution.set(i, guess);
                missingChars--;
                guessCorrect = true;
            }
        }
        return guessCorrect;
    }

    public String generateNewTarget(char guess) {
        HashMap<String, ArrayList<String>> wordFamilies = new HashMap<>();
        for (String word: target) {
            // this string will be used to storing word pattern
            String prototype = "";
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    prototype += guess;
                } else{
                    prototype += "-";
                }
            }
            // adding the value into hashmap
            if (!wordFamilies.containsKey(prototype)) {
                wordFamilies.put(prototype, new ArrayList<>());
            }
            wordFamilies.get(prototype).add(word);
        }
        // traverse the hashmap to find the largest word families
        String bestPattern = null;
        int maxSize = 0;
        for (HashMap.Entry<String, ArrayList<String>> entry: wordFamilies.entrySet()) {
            if (entry.getValue().size() > maxSize) {
                maxSize = entry.getValue().size();
                bestPattern = entry.getKey();
            }
        }
        setTarget(wordFamilies.get(bestPattern)); // set the new target list
        return bestPattern;
    }


}
