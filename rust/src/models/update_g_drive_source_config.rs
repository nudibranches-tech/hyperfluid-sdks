// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_ref::SecretRef;

/// [`GDriveSourceConfig`], loosened for an update: the credential pair is
/// optional (omit both to keep the existing one) instead of exactly one being
/// required.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateGDriveSourceConfig {
    /// Optional folder prefix within the bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    /// A new private key, as a literal PEM. Mutually exclusive with
    /// `private_key_secret`; omit both to keep the key this connector already
    /// has.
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

impl UpdateGDriveSourceConfig {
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
