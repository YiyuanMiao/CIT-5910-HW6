import org.junit.jupiter.api.Test;

import java.io.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
class EvilSolitionTest{
    private EvilSolution evilSolution;
    // ByteArrayOutputStream: assign a bucket to store the output to console
    // PrintStream: the pipeline of output stream System.out
    private ByteArrayOutputStream baos = new ByteArrayOutputStream();
    private PrintStream originalOut = System.out; // System.out is an object of PrintStream, which is a Byte Stream

    public void setUpStreams() {
        System.setOut(new PrintStream(baos));
    } // redirect the stream pipeline to ByteArrayOutputStream
    public void restoreStreams() {
        System.setOut(originalOut);
    } // recover the original direction, System.out

    // test for constructor
    @Test
    public void testConstructor() {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("cat", "cot", "can"));
        evilSolution = new EvilSolution(wordList, 3);
        // examine the initial state of three fields
        // test for missingchars
        assertFalse(evilSolution.isSolved());
        // test for target
        assertEquals(wordList, evilSolution.getTarget());
    }

    // test for getTarget
    @Test
    public void testGetTarget() {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("kite", "high", "sigh"));
        evilSolution = new EvilSolution(wordList, 4);
        assertEquals(wordList, evilSolution.getTarget());
    }

    // test for isSolved
    @Test
    public void testIsSolved() {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("hello"));
        evilSolution = new EvilSolution(wordList, 5);
        assertFalse(evilSolution.isSolved());
    }

    @Test
    public void testIsSolved_0Length() {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("hello"));
        evilSolution = new EvilSolution(wordList, 0);
        assertTrue(evilSolution.isSolved());
    }

    // test for print progess
    @Test
    public void testPrintProgress() {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("cat", "cot", "can"));
        evilSolution = new EvilSolution(wordList, 3);
        setUpStreams();
        evilSolution.printProgress();
        assertEquals("_ _ _ \n", baos.toString());
        restoreStreams();
    }

    // test for addGuess
    @Test
    void testAddGuess_EvilLogic_ChoosesIncorrect() {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("echo", "heal", "belt", "peel", "hazy"));
        evilSolution = new EvilSolution(wordList, 4);

        // guess 'z'. should find the largest family "----"
        boolean result = evilSolution.addGuess('z');
        assertFalse(result);
        assertFalse(evilSolution.isSolved());
        assertEquals(new ArrayList<>(Arrays.asList("echo", "heal", "belt", "peel")), evilSolution.getTarget());

        setUpStreams();
        evilSolution.printProgress();
        assertEquals("_ _ _ _ \n", baos.toString());
        restoreStreams();
    }

    @Test
    void testAddGuess_EvilLogic_ChoosesCorrect() {
        ArrayList<String> wordList = new ArrayList<>(Arrays.asList("echo", "heal", "belt", "peel", "hazy"));
        evilSolution = new EvilSolution(wordList, 4);

        // guess 'z'. should find the largest family "-e--"
        boolean result = evilSolution.addGuess('e');
        assertTrue(result);
        assertFalse(evilSolution.isSolved());
        assertEquals(new ArrayList<>(Arrays.asList("heal", "belt")), evilSolution.getTarget());
        setUpStreams();
        evilSolution.printProgress();
        assertEquals("_ e _ _ \n", baos.toString());
        restoreStreams();
    }










}



