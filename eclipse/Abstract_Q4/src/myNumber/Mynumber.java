package myNumber;

import operations.AdvIntOpeartion;
import operations.BasicIntOperation;

public class Mynumber implements AdvIntOpeartion, BasicIntOperation {

	@Override
	public boolean isOdd(int num) {
		// TODO Auto-generated method stub
		if(num % 2 != 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean isEven(int num) {
		// TODO Auto-generated method stub
		if(num % 2 == 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean isPrime(int num) {
		// TODO Auto-generated method stub
		for(int i = 0;i * i < num ;i++) {
			if(num % 1 == 0) {
				return false;
			}
		}
		return true;
	}

	@Override
	public double calFactorial(int num) {
		// TODO Auto-generated method stub
		if(num == 0 || num == 1) {
			return 1;
		}
		int fact = 1;
		for(int i = num ; i > 1;i-- ) {
			fact = fact * i;
		}
		return fact;
	}

}
