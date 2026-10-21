// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchOrgStorageRequest {
    /// New default per-bucket quota in GB. Applied to *new* buckets.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub default_per_bucket_quota_gb: Option<Option<i32>>,

    /// Org-wide kill switch. `true` denies all mutating S3 ops across the org
    /// until flipped back. Reads stay unaffected.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub freeze_writes: Option<Option<bool>>,

    /// RGW gateway replicas.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub rgw_instances: Option<Option<i32>>,

    /// Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub storage_quota_gb: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchOrgStorageRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            default_per_bucket_quota_gb: None,
            freeze_writes: None,
            rgw_instances: None,
            storage_quota_gb: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `default_per_bucket_quota_gb`.
    #[must_use]
    pub fn default_per_bucket_quota_gb(
        mut self,
        default_per_bucket_quota_gb: impl Into<i32>,
    ) -> Self {
        self.default_per_bucket_quota_gb = Some(Some(default_per_bucket_quota_gb.into()));
        self
    }

    /// Sends `default_per_bucket_quota_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_default_per_bucket_quota_gb(mut self) -> Self {
        self.default_per_bucket_quota_gb = Some(None);
        self
    }

    /// Sets `freeze_writes`.
    #[must_use]
    pub fn freeze_writes(mut self, freeze_writes: impl Into<bool>) -> Self {
        self.freeze_writes = Some(Some(freeze_writes.into()));
        self
    }

    /// Sends `freeze_writes` as `null`, clearing it.
    #[must_use]
    pub fn clear_freeze_writes(mut self) -> Self {
        self.freeze_writes = Some(None);
        self
    }

    /// Sets `rgw_instances`.
    #[must_use]
    pub fn rgw_instances(mut self, rgw_instances: impl Into<i32>) -> Self {
        self.rgw_instances = Some(Some(rgw_instances.into()));
        self
    }

    /// Sends `rgw_instances` as `null`, clearing it.
    #[must_use]
    pub fn clear_rgw_instances(mut self) -> Self {
        self.rgw_instances = Some(None);
        self
    }

    /// Sets `storage_quota_gb`.
    #[must_use]
    pub fn storage_quota_gb(mut self, storage_quota_gb: impl Into<i32>) -> Self {
        self.storage_quota_gb = Some(Some(storage_quota_gb.into()));
        self
    }

    /// Sends `storage_quota_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage_quota_gb(mut self) -> Self {
        self.storage_quota_gb = Some(None);
        self
    }
}
