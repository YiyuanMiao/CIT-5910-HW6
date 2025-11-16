import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class EvilHangman {

    private ArrayList<String> wordList;
    private HashSet<Character> previousGuesses;
    private TreeSet<Character> incorrectGuesses; // behaves like a hash set, but orders the entries!
    private EvilSolution evilSolution;
    private Scanner inputReader;

    // this constructor is only for test use
    // since it depends on random numbers, and users' input, we have to simulate this process when testing start()
    // the EvilSolution should be manually constructed with an assigned length
    // scanner should be reading a manually constructed String
    // a smaller dict used for testing
    public EvilHangman(String filename, int testLength, Scanner sc){
        this.inputReader = sc;
        try {
            wordList = dictionaryToList(filename);
        } catch (IOException e) {
            System.out.printf(
                    "Couldn't read from the file %s. Verify that you have it in the right place and try running again.",
                    filename);
            e.printStackTrace();
            System.exit(0); // stop the program--no point in trying if you don't have a dictionary
        }

        previousGuesses = new HashSet<>();
        incorrectGuesses = new TreeSet<>();

        // in order to know the range of word length in the dict, create a hashmap, key =  word length, value = array list of words
        HashMap<Integer, ArrayList<String>> wordLengthGroups = new HashMap<>();
        int maxLength = 0;
        for (String word : wordList) {
            int wordLength = word.length();
            if (wordLength > maxLength) {
                maxLength = wordLength;
            }
            if (!wordLengthGroups.containsKey(wordLength)) {
                wordLengthGroups.put(wordLength, new ArrayList<>());
            }
            wordLengthGroups.get(wordLength).add(word);
        }

        ArrayList<String> target = wordLengthGroups.get(testLength);
        evilSolution = new EvilSolution(target, testLength);
    }

    // these are normal constructors
    public EvilHangman() {
        this("engDictionary.txt");
    }

    public EvilHangman(String filename) {
        try {
            wordList = dictionaryToList(filename);
        } catch (IOException e) {
            System.out.printf(
                    "Couldn't read from the file %s. Verify that you have it in the right place and try running again.",
                    filename);
            e.printStackTrace();
            System.exit(0); // stop the program--no point in trying if you don't have a dictionary
        }

        previousGuesses = new HashSet<>();
        incorrectGuesses = new TreeSet<>();

        // in order to know the range of word length in the dict, create a hashmap, key =  word length, value = array list of words
        HashMap<Integer, ArrayList<String>> wordLengthGroups = new HashMap<>();
        int maxLength = 0;
        for (String word : wordList) {
            int wordLength = word.length();
            if (wordLength > maxLength) {
                maxLength = wordLength;
            }
            if (!wordLengthGroups.containsKey(wordLength)) {
                wordLengthGroups.put(wordLength, new ArrayList<>());
            }
            wordLengthGroups.get(wordLength).add(word);
        }

        //int randomLength = new Random().nextInt(maxLength) + 1;
        ArrayList keyList = new ArrayList(wordLengthGroups.keySet());
        int randomIndex = new Random().nextInt(keyList.size());
        int randomLength = (int) keyList.get(randomIndex);
        ArrayList<String> target = wordLengthGroups.get(randomLength);

        evilSolution = new EvilSolution(target, randomLength);
        inputReader = new Scanner(System.in);

    }

    public void start() {
        while (!evilSolution.isSolved()) {
            char guess = promptForGuess();
            recordGuess(guess);
        }
        printVictory();
    }

    private char promptForGuess() {
        while (true) {
            System.out.println("Guess a letter.\n");
            evilSolution.printProgress();
            System.out.println("Incorrect guesses:\n" + incorrectGuesses.toString());
            String input = inputReader.next();
            if (input.length() != 1) {
                System.out.println("Please enter a single character.");
            } else if (previousGuesses.contains(input.charAt(0))) {
                System.out.println("You've already guessed that.");
            } else if (!Character.isAlphabetic(input.charAt(0))) {
                System.out.println("Please enter an alphabetic character.");
            } else {
                return input.charAt(0);
            }
        }
    }

    private void recordGuess(char guess) {
        previousGuesses.add(guess);
        boolean isCorrect = evilSolution.addGuess(guess);
        if (!isCorrect) {
            incorrectGuesses.add(guess);
        }
    }

    private void printVictory() {
        System.out.printf("Congrats! The word was %s%n", evilSolution.getTarget().get(0));
    }

    private static ArrayList<String> dictionaryToList(String filename) throws IOException {
        FileInputStream fileInput = new FileInputStream(filename);
        Scanner fileReader = new Scanner(fileInput);

        ArrayList<String> wordList = new ArrayList<>();

        while (fileReader.hasNext()) {
            wordList.add(fileReader.next());
        }

        return wordList;
    }
}
