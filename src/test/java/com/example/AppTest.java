package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class AppTest {
    
    @Test
    public void testMainWithMessageOption() {
        String input = "1\nCustom Test Message\n3\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        
        App.main(new String[]{});
        
        String outputString = output.toString();
        assertTrue(outputString.contains("Custom Test Message"));
    }
    
    @Test
    public void testMainWithExitOption() {
        String input = "3\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        
        App.main(new String[]{});
        
        String outputString = output.toString();
        assertTrue(outputString.contains("Exiting..."));
    }
}