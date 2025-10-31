package kingdom;

import java.lang.RuntimeException;

public class BudgetExceededException extends RuntimeException {
	public BudgetExceededException(float total) {
		super("Budget Exceeded by "+total);
	}
}