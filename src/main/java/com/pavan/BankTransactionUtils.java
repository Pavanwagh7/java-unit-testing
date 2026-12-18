package com.pavan;

import java.util.List;

public class BankTransactionUtils {

    public enum AccountType {
        SAVINGS, CURRENT, SALARY
    }

    // for @ValueSource + @NullAndEmptySource
    public boolean isValidPhoneNumber(String phone) {
        if (phone == null) {
            return false;
        }
        return phone.matches("^[6-9]\\d{9}$");
    }

    // for @CsvSource (valid cases) + @ValueSource with assertThrows (invalid amounts)
    public double withdraw(double currentBalance, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }
        if (amount > currentBalance) {
            throw new IllegalStateException("Insufficient balance");
        }
        return currentBalance - amount;
    }

    // for @EnumSource (all values + INCLUDE / EXCLUDE modes)
    public double getDailyLimit(AccountType type) {
        if (type == null) {
            throw new IllegalArgumentException("AccountType cannot be null");
        }
        switch (type) {
            case SAVINGS:
                return 50000.0;
            case CURRENT:
                return 200000.0;
            case SALARY:
                return 100000.0;
            default:
                throw new IllegalArgumentException("Unknown AccountType: " + type);
        }
    }

    public boolean requiresMinimumBalance(AccountType type) {
        return type == AccountType.SAVINGS || type == AccountType.CURRENT;
    }

    // for @MethodSource (passing List<Double> via Stream<Arguments>)
    public double applyDeposits(double initialBalance, List<Double> deposits) {
        if (deposits == null) {
            throw new IllegalArgumentException("Deposits list cannot be null");
        }
        double total = initialBalance;
        for (Double amount : deposits) {
            if (amount == null || amount <= 0) {
                throw new IllegalArgumentException("Each deposit must be positive");
            }
            total += amount;
        }
        return total;
    }
}