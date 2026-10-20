// this file is @generated
use serde::{Deserialize, Serialize};

use super::identity_provider_kind::IdentityProviderKind;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateIdentityProviderRequest {
    pub alias: String,

    pub client_id: String,

    /// Required on create; pushed to Keycloak and never stored console-side.
    pub client_secret: String,

    pub display_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    pub kind: IdentityProviderKind,

    /// Required when `kind` is `oidc`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oidc_base_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateIdentityProviderRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        alias: impl Into<String>,
        client_id: impl Into<String>,
        client_secret: impl Into<String>,
        display_name: impl Into<String>,
        kind: IdentityProviderKind,
    ) -> Self {
        Self {
            alias: alias.into(),
            client_id: client_id.into(),
            client_secret: client_secret.into(),
            display_name: display_name.into(),
            enabled: None,
            kind,
            oidc_base_url: None,
            extra: serde_json::Map::new(),
        }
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
