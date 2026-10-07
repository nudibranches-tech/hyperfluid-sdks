// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_ref::SecretRef;

/// GDrive source configuration
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GDriveSourceConfig {
    /// Optional folder prefix within the bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    /// The service account's PEM-encoded private key, as a literal.
    ///
    /// Optional since #4002: a caller may send `private_key_secret` instead, and
    /// exactly one of the two is required. It stays a plain string so every
    /// client written before the secret form keeps working unchanged — and it
    /// remains the only form an already-created pipeline has.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub private_key: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub private_key_secret: Option<SecretRef>,

    /// Service account email for GDrive connector authentication
    pub service_account_email: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub shared_drive_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GDriveSourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(service_account_email: impl Into<String>) -> Self {
        Self {
            prefix: None,
            private_key: None,
            private_key_secret: None,
            service_account_email: service_account_email.into(),
            shared_drive_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
