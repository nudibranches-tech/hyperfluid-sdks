// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_origin::ResourceOrigin;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HfBucketView {
    /// RFC 3339 timestamp of when the HFBucket CR was created in the cluster.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub created_at: Option<String>,

    /// True once the bucket is being deleted (the HFBucket has a
    /// `deletionTimestamp`) and the operator's finalizer has not let it go
    /// yet: whatever `ready` says, the bucket is on its way out.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub deleting: Option<bool>,

    pub harbor_name: String,

    pub name: String,

    pub namespace: String,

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

    /// True when the operator has marked the bucket as Ready in `.status`.
    pub ready: bool,

    /// The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
    /// `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
    /// bucket from one still provisioning.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ready_reason: Option<String>,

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

impl HfBucketView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_name: impl Into<String>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        ready: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            created_at: None,
            deleting: None,
            harbor_name: harbor_name.into(),
            name: name.into(),
            namespace: namespace.into(),
            read_only: None,
            read_only_reason: None,
            read_only_reason_code: None,
            ready,
            ready_reason: None,
            source: None,
            status_message: None,
            zone_id: zone_id.into(),
            zone_name: None,
            zone_tier: None,
            extra: serde_json::Map::new(),
        }
    }
}
