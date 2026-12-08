package hu.ibello.plugins.progress;

import java.util.function.Function;

import hu.ibello.plugins.PluginException;

public interface ProgressReport {
	
	public ProgressReport withTitle(String title);
	
	public String getTitle();

	public ProgressReport withDescription(String description);
	
	public String getDescription();
	
	public default ProgressReport withScoreCard(String title, int count) {
		return withScoreCard(title, count, null);
	}
	
	public ProgressReport withScoreCard(String title, int count, String description);
	
	public default ProgressReport withScoreCard(String title, int count, int maxCount) {
		return withScoreCard(title, ScoreCardKind.NEUTRAL, count, maxCount, null);
	}
	
	public default ProgressReport withScoreCard(String title, int count, int maxCount, String description) {
		return withScoreCard(title, ScoreCardKind.NEUTRAL, count, maxCount, description);
	}
	
	public default ProgressReport withScoreCard(String title, ScoreCardKind kind, int count, int maxCount) {
		return withScoreCard(title, kind, count, maxCount, null);
	}
	
	public ProgressReport withScoreCard(String title, ScoreCardKind kind, int count, int maxCount, String description);
	
	public default ProgressReport withScoreCard(String title, double percentage) {
		return withScoreCard(title, ScoreCardKind.NEUTRAL, percentage, null);
	}
	
	public default ProgressReport withScoreCard(String title, double percentage, String description) {
		return withScoreCard(title, ScoreCardKind.NEUTRAL, percentage, description);
	}
	
	public default ProgressReport withScoreCard(String title, ScoreCardKind kind, double percentage) {
		return withScoreCard(title, kind, percentage, null);
	}
	
	public ProgressReport withScoreCard(String title, ScoreCardKind kind, double percentage, String description);
	
	public PieChart pieChart(String title);
	
	public <E extends Enum<?>> ProgressReport registerStatus(E status, String htmlColor);

	public ProgressItem addItem(String id);
	
	public ProgressItem findItem(String id);
	
	public BugItem addBug(String id);
	
	public BugItem findBug(String id);
	
	public ProgressReport buildFunctionalityTree(Function<ProgressItem, Boolean> validator) throws PluginException;
	
	public ProgressReport buildRequirementTree(Function<ProgressItem, Boolean> validator) throws PluginException;
	
	public ProgressReport buildTestScenarios(Function<ProgressItem, Boolean> validator) throws PluginException;
	
}
