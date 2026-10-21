// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchHfBucketRequest {
    /// Toggle write freeze. Reads stay unaffected.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub freeze_writes: Option<Option<bool>>,

    /// New per-bucket quota in GB. `Some(0)` clears the quota (admins only).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub quota_gb: Option<Option<i32>>,

    /// Raise or lower the data classification (ADR-0048 D3, decision 13).
    /// Raising to `High` is refused when the bucket's zone resolves to a
    /// backend whose perimeter is `Outside` the customer's certified
    /// perimeter.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub sensitivity: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchHfBucketRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            freeze_writes: None,
            quota_gb: None,
            sensitivity: None,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `quota_gb`.
    #[must_use]
    pub fn quota_gb(mut self, quota_gb: impl Into<i32>) -> Self {
        self.quota_gb = Some(Some(quota_gb.into()));
        self
    }

    /// Sends `quota_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_quota_gb(mut self) -> Self {
        self.quota_gb = Some(None);
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<String>) -> Self {
        self.sensitivity = Some(Some(sensitivity.into()));
        self
    }

    /// Sends `sensitivity` as `null`, clearing it.
    #[must_use]
    pub fn clear_sensitivity(mut self) -> Self {
        self.sensitivity = Some(None);
        self
    }
}
