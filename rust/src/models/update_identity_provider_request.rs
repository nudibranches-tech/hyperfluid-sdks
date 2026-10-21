// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateIdentityProviderRequest {
    pub client_id: String,

    /// Optional on update — when omitted or empty, the secret already stored in
    /// Keycloak is left untouched.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_secret: Option<String>,

    pub display_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub oidc_base_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateIdentityProviderRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(client_id: impl Into<String>, display_name: impl Into<String>) -> Self {
        Self {
            client_id: client_id.into(),
            client_secret: None,
            display_name: display_name.into(),
            enabled: None,
            oidc_base_url: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_secret`.
    #[must_use]
    pub fn client_secret(mut self, client_secret: impl Into<String>) -> Self {
        self.client_secret = Some(client_secret.into());
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `oidc_base_url`.
    #[must_use]
    pub fn oidc_base_url(mut self, oidc_base_url: impl Into<String>) -> Self {
        self.oidc_base_url = Some(oidc_base_url.into());
        self
    }
}
