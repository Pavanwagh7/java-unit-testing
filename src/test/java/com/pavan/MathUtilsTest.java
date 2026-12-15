package com.pavan;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;

/*
 * @TestInstance(TestInstance.Lifecycle.PER_METHOD) 
 * The default behavior of Test Class is 'JUnit creates new instance of Test class
 * for each test method'.
 * 
 * @TestInstance(TestInstance.Lifecycle.PER_CLASS)
 * To change the default behavior of JUnit use @TestInstance(TestInstance.Lifecycle.PER_CLASS) enum,
 * In this case JUnit creates only one test class instance,no matters how many 
 * test methods the same class has.
 * Here you can use non static @BeforeAll and @AfterAll methods.
 * 
 * */
// @TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestInstance(TestInstance.Lifecycle.PER_METHOD) // This is default Behavior of JUnit. No need to explicitly write
@DisplayName("When running MathUtils")
public class MathUtilsTest {
	
	private MathUtils m;
	private TestInfo testInfo;
	private TestReporter testReporter;
	
//	@Test
//	void test () {
//		fail("not implemented yet");
//	}
	
	
	/*
	 * non static @BeforeAll method can be used
	 * if @TestInstance(TestInstance.Lifecycle.PER_CLASS) is used
	 * */
//	@BeforeAll 
//	void beforeAllInit () {
//		System.out.println("This method runs before JUnit even created the instance of Test class. Hence, @BeforeAll method must be static");
//	} 
	
	@BeforeAll
	static void beforeAllInit () {
		System.out.println("This method runs before JUnit even created the instance of Test class. Hence, @BeforeAll method must be static");
	} 
	
	@BeforeEach
	void init (TestInfo testInfo,TestReporter testReporter) {
		this.testInfo = testInfo;
		this.testReporter = testReporter;
		
		System.out.println("This method runs before each test method.");
		m = new MathUtils();
		
		/* Report in JUnit window */
		testReporter.publishEntry("Running " + testInfo.getDisplayName() + " with tags " + testInfo.getTags());
	}
	
	@AfterEach
	void cleanAfterEach () {
		System.out.println("This method runs after each test method.");
	}
	
	/*
	 * non static @AfterAll method can be used
	 * if @TestInstance(TestInstance.Lifecycle.PER_CLASS) is used
	 * */
//	@AfterAll
//	void clean () {
//		System.out.println("This method Runs after all the test methods are executed. Hence, @AfterAll method must be static");
//	}
	
	@AfterAll
	static void clean () {
		System.out.println("This method Runs after all the test methods are executed. Hence, @AfterAll method must be static");
	}
	
	@Nested
	@DisplayName("add method")
	@Tag("Math")
	class AddTest {
		@Test
		@DisplayName("when adding two positive numbers")
		void addPositiveTest() {
			int result = m.add(3, 3);
			assertEquals(6, result,"should return right sum");
		}
		
		@Test
		@DisplayName("when adding two negative numbers")
		void addNegativeTest() {
			int expected = -6;
			int result = m.add(-3, -3);
			assertEquals(expected, result,() -> "should return sum = " + expected + " but returned " + result);
											// Supplier						
		}
	}
	
	@Test
//	@EnabledOnOs(OS.LINUX) // This test will be disabled if the OS is other than LINUX
	@DisplayName("Should throw ArithmeticException when divided by zero")
	@Tag("Math")
	void divisionWithZeroTest () {
//		boolean isServerUp = false; // Say there is some implementation and we get the result if server is up or down
//		// If server is down or isServerUp = false, JUnit skips the test
//		assumeTrue(isServerUp);
		assertThrows(ArithmeticException.class, () -> m.division(1, 0),"ArithmeticException must be thrown, cannot divide by zero") ;
	}
	
	@Test 
	@DisplayName("Should return area of the circle when radius is passed")
	@Tag("Circle")
	void calculateCircleAreaTest () {
		assertEquals(314.1592653589793, m.calculateCircleArea(10),"Should return the Area of circle");
	}
	
	@Test
	@DisplayName("Subtract method")
	@Tag("Math")
	void subtractionTest() {
		/* Prints message in the console */
		//System.out.println("Running " + testInfo.getDisplayName() + " with tags " + testInfo.getTags());
		
		assertAll (
				() -> assertEquals(3,m.subtraction(5, 2)),
				() -> assertEquals(0,m.subtraction(0, 0)),
				() -> assertEquals(-5,m.subtraction(-10, -5))
				);
		assertEquals (4,m.subtraction(8, 4),"this method subtracts two numbers.");
	}
	
	@Test
	@DisplayName("multiplly method")
	@Tag("Math")
	void multiplicationTest() {
		// assertEquals (32,m.multiplication(8, 4),"this method multiplies two numbers.");
		
		/* When we have to run multiple assertions use assertAll */
		assertAll(
				() -> assertEquals(10,m.multiplication(5, 2)),
				() -> assertEquals(0,m.multiplication(5, 0)),
				() -> assertEquals(-5,m.multiplication(5, -1))
				);
	}
	
	@RepeatedTest(5)
	@DisplayName("Division")
	@Tag("Math")
	void divisionTest(RepetitionInfo repetitionInfo) {
		if (repetitionInfo.getCurrentRepetition() == 3) {
			// Do this
		}
		else {
			assertEquals (2,m.division(8, 4),"this method performs division.");
		}
		// You can have your own login according to the needs of the project
	}
	
	@Test
	@Disabled // It is used to skip the test from being executed by JUnit
	@DisplayName("TDD(Test Driven Development method) should not run.")
	void testDisabled () {
		// fail() method is used to deliberately fail this test method.
		fail("This test should be disabled."); 
	}
}