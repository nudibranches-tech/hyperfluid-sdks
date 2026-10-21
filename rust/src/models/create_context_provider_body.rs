// this file is @generated
use serde::{Deserialize, Serialize};

/// Request to create a context provider.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateContextProviderBody {
    /// Configuration JSON based on provider type
    pub config: serde_json::Value,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    pub name: String,

    /// Provider type: "csv" or "http_api"
    pub provider_type: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub sync_interval_seconds: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateContextProviderBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: serde_json::Value,
        name: impl Into<String>,
        provider_type: impl Into<String>,
    ) -> Self {
        Self {
            config,
            enabled: None,
            name: name.into(),
            provider_type: provider_type.into(),
            sync_interval_seconds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `sync_interval_seconds`.
    #[must_use]
    pub fn sync_interval_seconds(mut self, sync_interval_seconds: impl Into<i32>) -> Self {
        self.sync_interval_seconds = Some(sync_interval_seconds.into());
        self
    }
}
