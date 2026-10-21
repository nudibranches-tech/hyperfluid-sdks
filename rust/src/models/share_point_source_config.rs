// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_ref::SecretRef;

/// SharePoint source configuration.
///
/// The connector authenticates as an Entra ID (Azure AD) **application**, not as
/// a user: the client-credentials grant against the tenant's token endpoint,
/// exchanged for a Microsoft Graph token. That is the only shape that survives
/// an unattended nightly run, since it involves no refresh token to expire and
/// no user whose password rotation stops the pipeline.
///
/// The app registration needs the `Sites.Read.All` application permission with
/// tenant admin consent — or, better scoped, `Sites.Selected` plus a per-site
/// grant on just the libraries being ingested.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SharePointSourceConfig {
    /// Application (client) ID of the app registration.
    pub client_id: String,

    /// The application's client secret, as a literal.
    ///
    /// Optional, and mutually exclusive with `client_secret_secret`: exactly one
    /// of the two is required. Present at all only so a caller with no secret
    /// manager entry can still create a connector; the reference form is the one
    /// the console sends, and the only one that keeps the credential out of the
    /// pipeline document.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_secret: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_secret_secret: Option<SecretRef>,

    /// Document library to ingest, by its display name ("Documents", "Dossiers
    /// patients"). Omit it for the site's default library.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub drive_name: Option<String>,

    /// Folder path within the library, e.g. `"Imagerie/2026"`. Omit it for the
    /// whole library.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    /// The site to read, as its browser URL:
    /// `https://contoso.sharepoint.com/sites/Documents`.
    ///
    /// Taken as a URL rather than a Graph site id because the URL is what a user
    /// can copy out of their address bar, and the id is what no one can find.
    /// The connector resolves one to the other at run time.
    pub site_url: String,

    /// Entra ID tenant, as a GUID or a verified domain (`contoso.onmicrosoft.com`).
    pub tenant_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SharePointSourceConfig {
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
