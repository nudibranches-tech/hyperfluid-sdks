// this file is @generated
use serde::{Deserialize, Serialize};

/// Caller supplies a fully-formed S3 endpoint and pre-existing
/// control-plane secrets. Used for external backends (AWS, etc.).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct BackupTargetSourceRequestExternalVariant {
    /// Name of the control-plane secret holding the S3 access key id.
    pub access_key_secret_name: String,

    /// Bucket + prefix (e.g. "s3://backups/").
    pub destination_path: String,

    /// S3-compatible endpoint URL (e.g. "https://s3.eu-west-3.amazonaws.com").
    pub endpoint_url: String,

    pub mode: String,

    /// Name of the control-plane secret holding the S3 secret access key.
    pub secret_access_key_secret_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetSourceRequestExternalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_secret_name: impl Into<String>,
        destination_path: impl Into<String>,
        endpoint_url: impl Into<String>,
        secret_access_key_secret_name: impl Into<String>,
    ) -> Self {
        Self {
            access_key_secret_name: access_key_secret_name.into(),
            destination_path: destination_path.into(),
            endpoint_url: endpoint_url.into(),
            mode: "external".into(),
            secret_access_key_secret_name: secret_access_key_secret_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
