package com.pavan;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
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
public class MathUtilsTest {
	
	private MathUtils m;
	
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
	void init () {
		System.out.println("This method runs before each test method.");
		m = new MathUtils();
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
		
	@Test
	@DisplayName("Should add two integer values")
	void addTest() {
		int result = m.add(3, 3);
		assertEquals(6, result,"add() method should add two integers");
	}
	
	@Test
//	@EnabledOnOs(OS.LINUX) // This test will be disabled if the OS is other than LINUX
	@DisplayName("Should throw ArithmeticException when divided by zero")
	void divisionWithZeroTest () {
//		boolean isServerUp = false; // Say there is some implementation and we get the result if server is up or down
//		// If server is down or isServerUp = false, JUnit skips the test
//		assumeTrue(isServerUp);
		assertThrows(ArithmeticException.class, () -> m.division(1, 0),"ArithmeticException must be thrown, cannot divide by zero") ;
	}
	
	@Test 
	@DisplayName("Should return area of the circle when radius is passed")
	void calculateCircleAreaTest () {
		assertEquals(314.1592653589793, m.calculateCircleArea(10),"Should return the Area of circle");
	}
	
	@Test
	@DisplayName("Should Subtract two integers")
	void subtractionTest() {
		assertEquals (4,m.subtraction(8, 4),"this method subtracts two numbers.");
	}
	
	@Test
	@DisplayName("Should multiply two integers")
	void multiplicationTest() {
		assertEquals (32,m.multiplication(8, 4),"this method multiplies two numbers.");
	}
	
	@Test
	@DisplayName("Division")
	void divisionTest() {
		assertEquals (2,m.division(8, 4),"this method performs division.");
	}
	
	@Test
	@Disabled // It is used to skip the test from being executed by JUnit
	@DisplayName("TDD(Test Driven Development method) should not run.")
	void testDisabled () {
		// fail() method is used to deliberately fail this test method.
		fail("This test should be disabled."); 
	}
}