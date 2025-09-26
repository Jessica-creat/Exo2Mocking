

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HangmanTest {

    private WordGenerator wordGeneratorMock;
    private Hangman hangman;

    @BeforeEach
    public void setUp() {
        // On crée un mock de WordGenerator
        wordGeneratorMock = mock(WordGenerator.class);

        // On fixe le mot à deviner pour les tests
        when(wordGeneratorMock.getRandomWord()).thenReturn("JAVA");

        // Initialisation du jeu avec 5 tentatives
        hangman = new Hangman(wordGeneratorMock, 5);
    }

    @Test
    public void testMaskedWordInitial() {
        assertEquals("____", hangman.getMaskedWord());
    }

    @Test
    public void testCorrectGuess() {
        boolean result = hangman.guess('J');
        assertTrue(result);
        assertEquals("J___", hangman.getMaskedWord());
    }

    @Test
    public void testIncorrectGuess() {
        boolean result = hangman.guess('Z');
        assertFalse(result);
        assertEquals("____", hangman.getMaskedWord());
        assertEquals(4, hangman.getRemainingAttempts());
    }

    @Test
    public void testGameWon() {
        hangman.guess('J');
        hangman.guess('A');
        hangman.guess('V');
        assertTrue(hangman.isGameWon());
        assertFalse(hangman.isGameOver());
    }

    @Test
    public void testGameOverAfterWrongAttempts() {
        hangman.guess('Z');
        hangman.guess('X');
        hangman.guess('Y');
        hangman.guess('B');
        hangman.guess('C');
        assertTrue(hangman.isGameOver());
        assertFalse(hangman.isGameWon());
    }
}
