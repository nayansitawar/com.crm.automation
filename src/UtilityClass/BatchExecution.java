package UtilityClass;

public class BatchExecution {
public static void main(String[] args) throws InterruptedException {
	FunctionalTesting.testCase1();
	Thread.sleep(1000);
	FunctionalTesting.testCase2();
	Thread.sleep(1000);
	FunctionalTesting.testCase3();
	Thread.sleep(1000);
	FunctionalTesting.testCase4();
	Thread.sleep(1000);
	FunctionalTesting.testCase5();
}
}
