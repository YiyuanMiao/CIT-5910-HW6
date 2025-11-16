import org.junit.jupiter.api.Test;

import java.io.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class EvilHangmanTest {
    private ByteArrayOutputStream baos = new ByteArrayOutputStream();
    private PrintStream originalOut = System.out;
    public void setUpStreams() {
        System.setOut(new PrintStream(baos));
    } // redirect the stream pipeline to ByteArrayOutputStream
    public void restoreStreams() {
        System.setOut(originalOut);
    } // recover the original direction, System.out

    @Test
    public void testStart_GameWin() {
        setUpStreams();
        String simulatedInput = "d\nb\nt\nm\ne\na\n";
        Scanner sc = new Scanner(simulatedInput);
        EvilHangman evilHangman = new EvilHangman("testDictionary.txt", 4, sc);
        evilHangman.start();
        // test the console output
        String output = baos.toString();
        assertTrue(output.contains("Congrats! The word was team"));
        assertTrue(output.contains("Incorrect guesses:"));
        restoreStreams();
    }

    @Test
    public void testStart_DuplicateInput() {
        setUpStreams();
        String simulatedInput = "d\nc\na\na\nt\n"; // two a
        Scanner sc = new Scanner(simulatedInput);
        EvilHangman evilHangman = new EvilHangman("testDictionary.txt", 3, sc);
        evilHangman.start();
        // test the console output
        String output = baos.toString();
        assertTrue(output.contains("Congrats! The word was cat"));
        assertTrue(output.contains("Incorrect guesses:"));
        assertTrue(output.contains("You've already guessed that.")); // check whether there is an alert
        restoreStreams();
    }

    @Test
    public void testStart_InvalidInput() {
        setUpStreams();
        String simulatedInput = "d\nc\nasa\na\n1\nt\n"; // two a
        Scanner sc = new Scanner(simulatedInput);
        EvilHangman evilHangman = new EvilHangman("testDictionary.txt", 3, sc);
        evilHangman.start();
        // test the console output
        String output = baos.toString();
        assertTrue(output.contains("Please enter an alphabetic character."));
        assertTrue(output.contains("Please enter a single character."));
        restoreStreams();
    }


}
