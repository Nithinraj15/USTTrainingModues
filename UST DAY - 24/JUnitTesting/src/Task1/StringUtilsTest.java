package Task1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StringUtilsTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testReverseString() {
		assertEquals("olleH", StringUtils.reverseString("Hello"));
		assertEquals("avaJ", StringUtils.reverseString("Java"));
		assertEquals("a",StringUtils.reverseString("a"));
		assertEquals("", StringUtils.reverseString("")); 
        assertNull(StringUtils.reverseString(null));
	}

	@Test
	void testIsPalindrome() {
		assertTrue(StringUtils.isPalindrome("Racecar"));
		assertTrue(StringUtils.isPalindrome("A man a plan a canal Panama"));
		assertFalse(StringUtils.isPalindrome("Hello")); 
        assertFalse(StringUtils.isPalindrome(null)); 
        assertTrue(StringUtils.isPalindrome(""));
        assertFalse(StringUtils.isPalindrome("hello world")); 
        assertFalse(StringUtils.isPalindrome("This is not a palindrome")); 
        assertFalse(StringUtils.isPalindrome("Java")); 
        assertFalse(StringUtils.isPalindrome("abC"));
	}

}
