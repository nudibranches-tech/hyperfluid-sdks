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

    /// True once the bucket is being deleted (the HFBucket has a
    /// `deletionTimestamp`) and the operator's finalizer has not let it go
    /// yet: whatever `ready` says, the bucket is on its way out.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub deleting: Option<bool>,

    /// External HTTPS S3 endpoint URL clients use to reach this bucket.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint: Option<String>,

    /// True when writes are administratively frozen on this bucket.
    pub freeze_writes: bool,

    pub harbor_name: String,

    pub name: String,

    /// Object count from the same reading. `None` likewise.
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

    /// True when the bucket's grant on its backend is gone (ADR-0048 D4, the
    /// HFBucket's `GrantRevoked` condition): the bucket is kept and readable,
    /// but writes are refused and nothing new is created on it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub read_only: Option<bool>,

    /// Why the bucket is read-only: the `GrantRevoked` condition's message,
    /// in the operator's words (it names CRD fields). Secondary detail: a
    /// tenant-facing UI words `read_only_reason_code` instead.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub read_only_reason: Option<String>,

    /// The `GrantRevoked` condition's reason, a stable code for why the
    /// bucket is read-only: `NoGrant`, `HarborNotGranted`, `DuplicateGrant`,
    /// `BackendNotFound`, `PlatformBackend`, `SharedIsolationNotAccepted`
    /// (the operator's `GrantRefusal` reasons), or `GrantRevoked` when it
    /// gave none.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub read_only_reason_code: Option<String>,

    pub ready: bool,

    /// The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
    /// `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
    /// bucket from one still provisioning.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ready_reason: Option<String>,

    /// S3-protocol region clients must sign with. This is the RGW zonegroup
    /// `api_name` the backend signs SigV4 against (`"default"`), **not** a
    /// physical location — surfaced so SDKs can be configured correctly.
    pub region: String,

    /// True when this bucket's zone runs an S3 gateway, i.e. when a session
    /// could actually be minted for it. Resolved with the SAME predicate the
    /// session endpoint enforces, so the console cannot offer a credential the
    /// server would refuse — nor hide one it would grant.
    pub s3_gateway_enabled: bool,

    /// Bytes the bucket holds on its backend, unfinished multipart uploads
    /// and noncurrent versions included, as the platform's usage sweep last
    /// read it (every 15 minutes). `None` until the bucket has a reading less
    /// than an hour old.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub size_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<ResourceOrigin>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status_message: Option<String>,

    /// Storage zone the bucket lives in (`"default"` for the primary).
    pub zone_id: String,

    /// The zone's display name, from the backend catalogue — present even
    /// while the zone is not granted (and so absent from the zone list).
    /// `None` when no backend serves the zone any more.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub zone_name: Option<String>,

    /// The zone backend's free-form tier label (`spec.tier`), from the same
    /// catalogue; `None` when it has none or no backend serves the zone.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub zone_tier: Option<String>,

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
            deleting: None,
            endpoint: None,
            freeze_writes,
            harbor_name: harbor_name.into(),
            name: name.into(),
            object_count: None,
            quota_gb: None,
            quota_is_default,
            read_only: None,
            read_only_reason: None,
            read_only_reason_code: None,
            ready,
            ready_reason: None,
            region: region.into(),
            s3_gateway_enabled,
            size_bytes: None,
            source: None,
            status_message: None,
            zone_id: zone_id.into(),
            zone_name: None,
            zone_tier: None,
            extra: serde_json::Map::new(),
        }
    }
}
