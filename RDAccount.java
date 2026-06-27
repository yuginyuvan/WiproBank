package com.wipro.bank.acc;

public class RDAccount extends Account {

	public RDAccount(int tenure, float principal) {
		this.tenure = tenure;
		this.principal = principal;
	}
	@Override

	public float calculateAmountDeposited() {
		return tenure * principal*12;
	}

	@Override
	public float calculateInterest() {
		float totalDeposited = calculateAmountDeposited();
        return (float) (totalDeposited * (Math.pow(1 + ((this.rateOfInterest / 100.0) / 4), 4 * this.tenure) - 1));
		
	}

}