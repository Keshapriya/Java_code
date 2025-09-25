package Hierarchical_Inheritance;

	public class Dept implements Comparable<Dept> {
	Double examFee;

	  Dept(Double examFee)
	  {
		  this.examFee=examFee;
	  }
	  
	  
	  public void conductInternal()
	  {
		  System.out.println("conducting internal....");
	  }
	  
	@Override
	public String toString() {
		return "Department [examFee=" + examFee + "]";
	}
	  @Override
	  public int compareTo(Dept d) {
		  return this.examFee.compareTo(d.examFee);
	  }
	}
