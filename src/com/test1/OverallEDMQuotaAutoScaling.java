package com.test1;

public class OverallEDMQuotaAutoScaling {
	private long autoScalingId;
	private long quotaId;
	private long repositoryId;
	private String scalingPolicyName;
	private long currentQuotaGB;
	private long minimumQuotaGB;
	private long maximumQuotaGB;
	private long scaleUpThresholdPercentage;
	private long scalDownThresholdPercentage;
	private long scaleIncrementGB;
	private long cooldownPeriodMinutes;
	private String lastScalingDate;
	private String scalingReason;

	public OverallEDMQuotaAutoScaling() {

	}

	public OverallEDMQuotaAutoScaling(long autoScalingId, long quotaId, long repositoryId, String scalingPolicyName,
			long currentQuotaGB, long minimumQuotaGB, long maximumQuotaGB, long scaleUpThresholdPercentage,
			long scalDownThresholdPercentage, long scaleIncrementGB, long cooldownPeriodMinutes, String lastScalingDate,
			String scalingReason) {
		super();
		this.autoScalingId = autoScalingId;
		this.quotaId = quotaId;
		this.repositoryId = repositoryId;
		this.scalingPolicyName = scalingPolicyName;
		this.currentQuotaGB = currentQuotaGB;
		this.minimumQuotaGB = minimumQuotaGB;
		this.maximumQuotaGB = maximumQuotaGB;
		this.scaleUpThresholdPercentage = scaleUpThresholdPercentage;
		this.scalDownThresholdPercentage = scalDownThresholdPercentage;
		this.scaleIncrementGB = scaleIncrementGB;
		this.cooldownPeriodMinutes = cooldownPeriodMinutes;
		this.lastScalingDate = lastScalingDate;
		this.scalingReason = scalingReason;
	}

	public long getAutoScalingId() {
		return autoScalingId;
	}

	public void setAutoScalingId(long autoScalingId) {
		this.autoScalingId = autoScalingId;
	}

	public long getQuotaId() {
		return quotaId;
	}

	public void setQuotaId(long quotaId) {
		this.quotaId = quotaId;
	}

	public long getRepositoryId() {
		return repositoryId;
	}

	public void setRepositoryId(long repositoryId) {
		this.repositoryId = repositoryId;
	}

	public String getScalingPolicyName() {
		return scalingPolicyName;
	}

	public void setScalingPolicyName(String scalingPolicyName) {
		this.scalingPolicyName = scalingPolicyName;
	}

	public long getCurrentQuotaGB() {
		return currentQuotaGB;
	}

	public void setCurrentQuotaGB(long currentQuotaGB) {
		this.currentQuotaGB = currentQuotaGB;
	}

	public long getMinimumQuotaGB() {
		return minimumQuotaGB;
	}

	public void setMinimumQuotaGB(long minimumQuotaGB) {
		this.minimumQuotaGB = minimumQuotaGB;
	}

	public long getMaximumQuotaGB() {
		return maximumQuotaGB;
	}

	public void setMaximumQuotaGB(long maximumQuotaGB) {
		this.maximumQuotaGB = maximumQuotaGB;
	}

	public long getScaleUpThresholdPercentage() {
		return scaleUpThresholdPercentage;
	}

	public void setScaleUpThresholdPercentage(long scaleUpThresholdPercentage) {
		this.scaleUpThresholdPercentage = scaleUpThresholdPercentage;
	}

	public long getScalDownThresholdPercentage() {
		return scalDownThresholdPercentage;
	}

	public void setScalDownThresholdPercentage(long scalDownThresholdPercentage) {
		this.scalDownThresholdPercentage = scalDownThresholdPercentage;
	}

	public long getScaleIncrementGB() {
		return scaleIncrementGB;
	}

	public void setScaleIncrementGB(long scaleIncrementGB) {
		this.scaleIncrementGB = scaleIncrementGB;
	}

	public long getCooldownPeriodMinutes() {
		return cooldownPeriodMinutes;
	}

	public void setCooldownPeriodMinutes(long cooldownPeriodMinutes) {
		this.cooldownPeriodMinutes = cooldownPeriodMinutes;
	}

	public String getLastScalingDate() {
		return lastScalingDate;
	}

	public void setLastScalingDate(String lastScalingDate) {
		this.lastScalingDate = lastScalingDate;
	}

	public String getScalingReason() {
		return scalingReason;
	}

	public void setScalingReason(String scalingReason) {
		this.scalingReason = scalingReason;
	}

}
