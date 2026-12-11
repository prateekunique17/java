package day8_java;

public class InsufficientFundsException extends RuntimeException {
	InsufficientFundsException(String message) {
		super(message);
	}

	void Withdrow(int amount, int balance) {
		if (amount > balance) {
			throw new InsufficientFundsException("Insufficient balance");
		}
	}
}
