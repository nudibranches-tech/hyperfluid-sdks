// this file is @generated
use serde::{Deserialize, Serialize};

/// Antivirus scanning configuration. Disabled by default; ClamAV slot for future use.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct AntivirusConfig {
    /// Enable AV scanning. Requires `endpoint` to be set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    /// ClamAV clamd endpoint, e.g. `"tcp://clamav:3310"` or `"unix:///var/run/clamav/clamd.sock"`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint: Option<String>,

    /// S3 prefix for quarantined attachments.
    /// Defaults to `"<destination_prefix>/quarantine/"` when not set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub quarantine_prefix: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AntivirusConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            enabled: None,
            endpoint: None,
            quarantine_prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `endpoint`.
    #[must_use]
    pub fn endpoint(mut self, endpoint: impl Into<String>) -> Self {
        self.endpoint = Some(endpoint.into());
        self
    }

    /// Sets `quarantine_prefix`.
    #[must_use]
    pub fn quarantine_prefix(mut self, quarantine_prefix: impl Into<String>) -> Self {
        self.quarantine_prefix = Some(quarantine_prefix.into());
        self
    }
}
