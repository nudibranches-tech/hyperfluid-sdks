// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateHfBucketRequest {
    /// On an `s3`-driver zone this is the suffix only: the console prepends
    /// the organization's prefix (ADR-0048 D6) before anything is created.
    pub name: String,

    /// Per-bucket quota in GB, at least 1. Omit it to take the organization's
    /// default per-bucket quota on the zone. A quota above the ceiling of the
    /// organization's grant on the zone's backend is refused (403), never
    /// lowered (ADR-0048 D4).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub quota_gb: Option<i32>,

    /// Data classification (ADR-0048 D3, decision 13). `High` is refused when
    /// the zone's resolved backend perimeter is `Outside` the customer's
    /// certified perimeter. `None` means "unset / low default".
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sensitivity: Option<String>,

    /// Storage zone the bucket lands in; omit for the primary. A non-default
    /// value must be a zone the org has enabled.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub zone_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateHfBucketRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            quota_gb: None,
            sensitivity: None,
            zone_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `quota_gb`.
    #[must_use]
    pub fn quota_gb(mut self, quota_gb: impl Into<i32>) -> Self {
        self.quota_gb = Some(quota_gb.into());
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<String>) -> Self {
        self.sensitivity = Some(sensitivity.into());
        self
    }

    /// Sets `zone_id`.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(zone_id.into());
        self
    }
}
