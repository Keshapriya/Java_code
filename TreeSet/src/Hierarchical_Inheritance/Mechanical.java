package Hierarchical_Inheritance;

public class Mechanical extends Dept {
Double mdptfee;

public Mechanical(Double examFee, Double mdptfee) {
	super(examFee);
	this.mdptfee = mdptfee;
}

@Override
public String toString() {
	return "Mechanical [mdptfee=" + mdptfee + ", examFee=" + examFee + "]";
}

public void conductCNCLab(){
	System.out.println("CNC Lab...\n");
 }
}
