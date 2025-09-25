package Hierarchical_Inheritance;

public class CS extends Dept{
Double csdptfee;

	public CS(Double examFee, Double csdptfee) {
	super(examFee);
	this.csdptfee = csdptfee;
}

	@Override
	public String toString() {
		return "CS [csdptfee=" + csdptfee + ", examFee=" + examFee + "]";
	}

	public void conductPgmLab() {
		System.out.println("Pgm Lab...\n");
	}
}
