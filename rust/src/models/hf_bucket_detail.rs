// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_origin::ResourceOrigin;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HfBucketDetail {
    /// Tenant-prefixed bucket name materialized by the operator on RGW
    /// (i.e. `.status.bucket_name`). Equals `name` for non-prefixed
    /// deployments; surfaced separately so the UI can show what the
    /// underlying object store actually sees. `None` while the operator
    /// has not yet stamped the status field.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bucket_name: Option<String>,

    pub created_at: String,

    /// External HTTPS S3 endpoint URL clients use to reach this bucket.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint: Option<String>,

    /// True when writes are administratively frozen on this bucket.
    pub freeze_writes: bool,

    pub harbor_name: String,

    pub name: String,

    /// Object count. `None` if storage stats are temporarily unavailable.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub object_count: Option<i64>,

    /// Effective per-bucket quota in GB actually enforced on RGW: an explicit
    /// `spec.quotaGb` override if set, otherwise the org-wide default. `None`
    /// means no quota is enforced (genuinely unlimited).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub quota_gb: Option<i32>,

    /// True when `quota_gb` reflects the org-wide default rather than an
    /// explicit per-bucket override (the bucket has no `spec.quotaGb` and
    /// inherits `OrgStorage.defaultPerBucketQuotaGb`). Lets the UI show the
    /// inherited value without pinning it as an override on save.
    pub quota_is_default: bool,

    pub ready: bool,

    /// S3-protocol region clients must sign with. This is the RGW zonegroup
    /// `api_name` the backend signs SigV4 against (`"default"`), **not** a
    /// physical location — surfaced so SDKs can be configured correctly.
    pub region: String,

    /// True when this bucket's zone runs an S3 gateway, i.e. when a session
    /// could actually be minted for it. Resolved with the SAME predicate the
    /// session endpoint enforces, so the console cannot offer a credential the
    /// server would refuse — nor hide one it would grant.
    pub s3_gateway_enabled: bool,

    /// Cumulative size in bytes. `None` if storage stats are temporarily
    /// unavailable.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub size_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<ResourceOrigin>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status_message: Option<String>,

    /// Storage zone the bucket lives in (`"default"` for the primary).
    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfBucketDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: impl Into<String>,
        freeze_writes: bool,
        harbor_name: impl Into<String>,
        name: impl Into<String>,
        quota_is_default: bool,
        ready: bool,
        region: impl Into<String>,
        s3_gateway_enabled: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: None,
            created_at: created_at.into(),
            endpoint: None,
            freeze_writes,
            harbor_name: harbor_name.into(),
            name: name.into(),
            object_count: None,
            quota_gb: None,
            quota_is_default,
            ready,
            region: region.into(),
            s3_gateway_enabled,
            size_bytes: None,
            source: None,
            status_message: None,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
