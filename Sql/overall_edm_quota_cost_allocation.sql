create table if not exists overall_edm_quota_cost_allocation(
cost_allocation_id bigint not null,
quota_id bigint null,
repository_id bigint null,
business_unit varchar(255) null,
cost_center varchar(255) null,
storage_tier varchar(255) null,
allocated_storage_gb bigint null,
consumed_storage_gb bigint null,
cost_per_gb bigint null,
monthly_storage_cost bigint null,
archive_storage_cost bigint null,
constraint overall_edm_quota_cost_allocation_pk primary key(cost_allocation_id));