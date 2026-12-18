package com.pavan;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import com.pavan.BankTransactionUtils.AccountType;

class BankTransactionUtilsTest {
	private BankTransactionUtils bankTransactionUtils;
	
	@BeforeEach
	void init (TestInfo testInfo, TestReporter testReporter) {
		bankTransactionUtils = new BankTransactionUtils();
		
		testReporter.publishEntry("Running " + testInfo.getDisplayName() + " " + testInfo.getTags());
	}
	
	@ParameterizedTest
	@ValueSource(strings = {"9876543210","8123456789","7012345678","6987654321"})
	@Tag("validation")
	void shouldAcceptValidPhoneNumbers (String phoneNumber) {
		assertTrue (bankTransactionUtils.isValidPhoneNumber(phoneNumber),"Phone Number Validation");
	}
	
	@ParameterizedTest
	@CsvSource(
		{
				"9022+60727, false",
				"600000114, false",
				"a855929214, false",
				"0000123445, false",
				"132324uio9, false",
				"0000000000, false",
				"asgdahfgak, false",
				"==-=--=123, false"
		}
	)
	@Tag("validation")
	void shouldRejectInvalidPhoneNumbers (String invalidPhoneNumber,boolean expected) {
		assertEquals(expected, bankTransactionUtils.isValidPhoneNumber(invalidPhoneNumber)); 
	}
	
	
	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = {" ", "9087654321455"})
	@Tag("validation")
	void shouldRejectNullEmptyAndBoundryPhoneNumbers (String invalidPhoneNumber) {
		assertFalse(bankTransactionUtils.isValidPhoneNumber(invalidPhoneNumber),
				() -> "Expected False for the input [" + invalidPhoneNumber + "]"
				); 
	}
	
	@ParameterizedTest
	@NullAndEmptySource
	@CsvFileSource (resources = "/phoneNumbers.csv")
	void shouldRejectInvalidPhoneNumbersUsingCsvFIleSource (String phoneNumber) {
		assertFalse(bankTransactionUtils.isValidPhoneNumber(phoneNumber),
				() -> "Expected False for the input." 
				);
	}
	
	@ParameterizedTest
	@CsvSource({
		"5000.0, 0.0",    // currentBalance, amount
	    "5000.0, -10.0",
	    "100.0, -500.50"
	})
	@DisplayName("should throw IllegalArgumentException for invalid amount")
	void withdrawInvalidAmountTest (double currentBalance,double amount) {
		assertThrows (
				IllegalArgumentException.class,
				() -> bankTransactionUtils.withdraw(currentBalance, amount),
				() -> "Expected IllegalArgumentException for ["+ amount +"]"
		);
	}
	
	@ParameterizedTest
	@CsvSource({
		"5000.0, 5600.56",
		"100.0, 100.01",
		"0.0, 1.0"
	})
	@DisplayName("should throw IllegalStateException when amount exceeds balance")
	void withdrawInsufficientBalanceTest (double currentBalance, double amount) {
		assertThrows(
				IllegalStateException.class,
				() -> bankTransactionUtils.withdraw(currentBalance, amount),
				() -> "Expected IllegalStateException for balance [" + currentBalance + "] and amount [" + amount + "]"
		);
	}
	
	@ParameterizedTest
	@CsvSource({
	    "4500.0,  5000.0, 500.0",
	    "4900.0,  5000.0, 100.0",
	    "4999.5,  5000.0, 0.5",
	    "2500.0,  5000.0, 2500.0",
	    "1.0,     5000.0, 4999.0",
	    "1500.25, 2000.75, 500.50",
	    "750.0,   1000.0, 250.0",
	    "50.0,    100.0,  50.0",
	    "25.5,    100.0,  74.5",
	    "0.01,    10.0,   9.99"
	})
	@DisplayName("should return current correct balance after withdrawal")
	void withdrawValidBalanceTest (double expected,double currentBalance,double amount) {
		double result  = bankTransactionUtils.withdraw(currentBalance, amount);
		assertEquals(expected,result, 0.001,
				() -> "should return [" + expected + "] for [" + amount + "] but it was " + result
				);
	}	
	
	@ParameterizedTest
	@CsvSource(
			{
				"SAVINGS, 50000.0",
			    "CURRENT, 200000.0",
			    "SALARY,  100000.0"
			}
	)
	@DisplayName("should return correct daily limit different account types") 
	void getDailyLimitTest (AccountType type,double limit) {
		double result = bankTransactionUtils.getDailyLimit(type);
		assertEquals(limit, result); 
	}
	
	@ParameterizedTest
	@EnumSource(value = AccountType.class, mode = EnumSource.Mode.EXCLUDE, names = "SALARY")
	@DisplayName("SAVINGS and CURRENT accounts should require minimum balance")
	void requiresMinimumBalanceTest(AccountType type) {
	    assertTrue(bankTransactionUtils.requiresMinimumBalance(type));
	}
	
	@ParameterizedTest
	@NullSource
	@DisplayName("Should throw IllegalArgumentException when AccountType is null")
	void getDailyLimitNullTest(AccountType type) {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> bankTransactionUtils.getDailyLimit(type)
	    );
	}
	
	@ParameterizedTest
	@NullSource
	@EnumSource(value = AccountType.class, mode = EnumSource.Mode.INCLUDE, names = "SALARY")
	@DisplayName("SALARY and null AccountType should not require minimum balance")
	void requiresNoMinimumBalanceTest(AccountType type) {
	    assertFalse(bankTransactionUtils.requiresMinimumBalance(type));
	}
	
	
	@ParameterizedTest
	@DisplayName("Should return updated balance for valid deposits")
	@MethodSource("provideValidDeposits")
	void applyDepositsValidTest(double initialBalance, List<Double> deposits, double expectedTotal) {
	    assertEquals(
	        expectedTotal,
	        bankTransactionUtils.applyDeposits(initialBalance, deposits),
	        0.001
	    );
	}

	static Stream<Arguments> provideValidDeposits() {
	    return Stream.of(
	        Arguments.of(5000.0, Arrays.asList(10.5, 20.5, 30.5), 5061.5),
	        Arguments.of(5000.0, Arrays.asList(5.5, 15.5), 5021.0),
	        Arguments.of(5000.0, Collections.emptyList(), 5000.0)
	    );
	}
	
	@ParameterizedTest
	@DisplayName("Should throw IllegalArgumentException when deposits list or any amount is null/non-positive")
	@NullSource
	@MethodSource("provideInvalidDeposits")
	void applyDepositsInvalidTest(List<Double> deposits) {
	    assertThrows(
	        IllegalArgumentException.class,
	        () -> bankTransactionUtils.applyDeposits(5000.0, deposits)
	    );
	}

	static Stream<List<Double>> provideInvalidDeposits() {
	    return Stream.of(
	        Collections.<Double>singletonList(null),
	        Arrays.asList(10.0, null),
	        Arrays.asList(0.0, 25.0),
	        Arrays.asList(-5.5, 20.0)
	    );
	}	
}