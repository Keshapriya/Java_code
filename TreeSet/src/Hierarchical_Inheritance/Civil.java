package Hierarchical_Inheritance;

public class Civil extends Dept{
Double cvdeptfee;

public Civil(Double examFee, Double cvdeptfee) {
	super(examFee);
	this.cvdeptfee = cvdeptfee;
}

@Override
public String toString() {
	return "Civil [cvdeptfee=" + cvdeptfee + ", examFee=" + examFee + "]";
}

public void conductSurveyLab() {
	System.out.println("Survey Lab...\n");
}
}
