// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_ref::SecretRef;

/// [`SharePointSourceConfig`], loosened for an update: the credential pair is
/// optional (omit both to keep the existing one) instead of exactly one being
/// required.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateSharePointSourceConfig {
    /// Application (client) ID of the app registration.
    pub client_id: String,

    /// A new client secret, as a literal. Mutually exclusive with
    /// `client_secret_secret`; omit both to keep the credential this
    /// connector already has.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_secret: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_secret_secret: Option<SecretRef>,

    /// Document library to ingest. Omit for the site's default library.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub drive_name: Option<String>,

    /// Folder path within the library. Omit for the whole library.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    /// The site to read, as its browser URL.
    pub site_url: String,

    /// Entra ID tenant, as a GUID or a verified domain.
    pub tenant_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSharePointSourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client_id: impl Into<String>,
        site_url: impl Into<String>,
        tenant_id: impl Into<String>,
    ) -> Self {
        Self {
            client_id: client_id.into(),
            client_secret: None,
            client_secret_secret: None,
            drive_name: None,
            prefix: None,
            site_url: site_url.into(),
            tenant_id: tenant_id.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_secret`.
    #[must_use]
    pub fn client_secret(mut self, client_secret: impl Into<String>) -> Self {
        self.client_secret = Some(client_secret.into());
        self
    }

    /// Sets `client_secret_secret`.
    #[must_use]
    pub fn client_secret_secret(mut self, client_secret_secret: impl Into<SecretRef>) -> Self {
        self.client_secret_secret = Some(client_secret_secret.into());
        self
    }

    /// Sets `drive_name`.
    #[must_use]
    pub fn drive_name(mut self, drive_name: impl Into<String>) -> Self {
        self.drive_name = Some(drive_name.into());
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }
}
