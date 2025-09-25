package com.rc.sorting;
import java.util.Comparator;
public class SortbyId implements Comparator<Emp>{
	
@Override
public int compare(Emp e1,Emp e2) {
	return e1.id.compareTo(e2.id);
}
}
