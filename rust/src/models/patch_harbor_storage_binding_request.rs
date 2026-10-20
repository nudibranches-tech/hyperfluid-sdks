// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchHarborStorageBindingRequest {
    /// New per-tenant storage quota in GB. Enforced by RGW on the tenant
    /// owner. Omit to leave the quota unchanged.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub quota_gb: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchHarborStorageBindingRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            quota_gb: None,
            extra: serde_json::Map::new(),
        }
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
}
