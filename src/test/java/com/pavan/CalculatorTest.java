package com.pavan;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.params.Parameter;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.ValueSources;

class CalculatorTest {
	private Calculator cal;
	private TestInfo testInfo;
	private TestReporter testReporter;
		
	@BeforeEach
	void setUp(TestInfo info,TestReporter tr) throws Exception {
		this.testInfo = info;
		this.testReporter = tr;	
		
		cal = new Calculator ();
		
		System.out.println("Running " + info.getDisplayName() + " with tags " + info.getTags());
	}

	@AfterEach
	void tearDown() throws Exception {
		// Clean up
	}
	
	@Test
	@DisplayName("Should add two Integers")
	void addTest () {
		assertAll(
				() -> assertThat(cal.add(1, 2)).isEqualTo(3),
				() -> assertThat(cal.add(2, 2)).isEqualTo(4),
				() -> assertThat(cal.add(3, 2)).isEqualTo(5),
				() -> assertThat(cal.add(4, 2)).isEqualTo(6)
		);
	}
	
	@Test
	@DisplayName("should divide Two integers")
	void divideTest () {
		int result = cal.division(2, 2);
		assertThat(result).isEqualTo(1);
	}
	
	@Test
	@DisplayName("should throw arithmetic exception when divided by zero")
	void shouldThrowArithMeticException () {
		 assertThatThrownBy(() -> cal.division(1, 0))
		 	.isInstanceOf(ArithmeticException.class)
		 	.hasMessage("/ by zero");
	}
	
	@ParameterizedTest
	@DisplayName("should return multiplication of two integers")
	@CsvSource({
		"1,2,2",
		"0,0,0",
		"-1,-1,1",
		"2,2,4",
		"5,2,10",
		"0,1,0",
		"2,-2,-4",
		"-4,2,-8"
	})
	void MultiplicationTest (int a,int b,int product) {
		assertThat(cal.multiplication(a, b)).isEqualTo(product);
	}
	
	@Test
	@Tag("exception")
	void test() {
		ArithmeticException e = new ArithmeticException();
		NullPointerException n = new NullPointerException();		
		assertAll(
				() -> assertThat(e).isInstanceOf(ArithmeticException.class).hasMessage(null),
				() -> assertEquals(NullPointerException.class, n.getClass(), () -> "Should throw NullPointerException")
		);
	}
	
}
