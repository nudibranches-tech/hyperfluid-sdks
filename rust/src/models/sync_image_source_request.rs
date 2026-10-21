// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct SyncImageSourceRequest {
    /// Deploy the highest matching tag even when it is lower than the running
    /// one: the explicit click a downgrade needs.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allow_downgrade: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SyncImageSourceRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allow_downgrade: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_downgrade`.
    #[must_use]
    pub fn allow_downgrade(mut self, allow_downgrade: impl Into<bool>) -> Self {
        self.allow_downgrade = Some(allow_downgrade.into());
        self
    }
}
