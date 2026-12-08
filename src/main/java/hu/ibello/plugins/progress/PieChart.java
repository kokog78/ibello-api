package hu.ibello.plugins.progress;

public interface PieChart {

	String getTitle();
	
	PieChart withDescription(String description);
	
	String getDescription();
	
	PieChart withValue(String name, double value, String color);
	
	PieChart withValue(String name, int value, String color);
	
}
