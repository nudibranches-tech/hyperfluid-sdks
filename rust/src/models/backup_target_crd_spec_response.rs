// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BackupTargetCrdSpecResponse {
    pub access_key_secret_name: String,

    pub destination_path: String,

    pub endpoint_url: String,

    /// Effective retention window in days — the spec value, or the platform
    /// default when the spec leaves it unset.
    pub retention_days: i32,

    pub secret_access_key_secret_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_secret_name: impl Into<String>,
        destination_path: impl Into<String>,
        endpoint_url: impl Into<String>,
        retention_days: i32,
        secret_access_key_secret_name: impl Into<String>,
    ) -> Self {
        Self {
            access_key_secret_name: access_key_secret_name.into(),
            destination_path: destination_path.into(),
            endpoint_url: endpoint_url.into(),
            retention_days,
            secret_access_key_secret_name: secret_access_key_secret_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
