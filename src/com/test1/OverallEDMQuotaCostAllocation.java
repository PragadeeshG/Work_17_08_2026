package com.test1;

public class OverallEDMQuotaCostAllocation {
	private long costAllocationId;
	private long quotaId;
	private long repositoryId;
	private String businessUnit;
	private String costCenter;
	private String storageTier;
	private long allocatedStorageGB;
	private long consumedStorageGB;
	private long costPerGB;
	private long monthlyStorageCost;
	private long archiveStorageCost;

	public OverallEDMQuotaCostAllocation() {

	}

	public OverallEDMQuotaCostAllocation(long costAllocationId, long quotaId, long repositoryId, String businessUnit,
			String costCenter, String storageTier, long allocatedStorageGB, long consumedStorageGB, long costPerGB,
			long monthlyStorageCost, long archiveStorageCost) {
		super();
		this.costAllocationId = costAllocationId;
		this.quotaId = quotaId;
		this.repositoryId = repositoryId;
		this.businessUnit = businessUnit;
		this.costCenter = costCenter;
		this.storageTier = storageTier;
		this.allocatedStorageGB = allocatedStorageGB;
		this.consumedStorageGB = consumedStorageGB;
		this.costPerGB = costPerGB;
		this.monthlyStorageCost = monthlyStorageCost;
		this.archiveStorageCost = archiveStorageCost;
	}

	public long getCostAllocationId() {
		return costAllocationId;
	}

	public void setCostAllocationId(long costAllocationId) {
		this.costAllocationId = costAllocationId;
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

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getCostCenter() {
		return costCenter;
	}

	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}

	public String getStorageTier() {
		return storageTier;
	}

	public void setStorageTier(String storageTier) {
		this.storageTier = storageTier;
	}

	public long getAllocatedStorageGB() {
		return allocatedStorageGB;
	}

	public void setAllocatedStorageGB(long allocatedStorageGB) {
		this.allocatedStorageGB = allocatedStorageGB;
	}

	public long getConsumedStorageGB() {
		return consumedStorageGB;
	}

	public void setConsumedStorageGB(long consumedStorageGB) {
		this.consumedStorageGB = consumedStorageGB;
	}

	public long getCostPerGB() {
		return costPerGB;
	}

	public void setCostPerGB(long costPerGB) {
		this.costPerGB = costPerGB;
	}

	public long getMonthlyStorageCost() {
		return monthlyStorageCost;
	}

	public void setMonthlyStorageCost(long monthlyStorageCost) {
		this.monthlyStorageCost = monthlyStorageCost;
	}

	public long getArchiveStorageCost() {
		return archiveStorageCost;
	}

	public void setArchiveStorageCost(long archiveStorageCost) {
		this.archiveStorageCost = archiveStorageCost;
	}

}
