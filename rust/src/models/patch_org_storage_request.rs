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
}
