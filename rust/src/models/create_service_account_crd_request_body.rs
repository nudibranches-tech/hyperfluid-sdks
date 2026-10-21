// this file is @generated
use serde::{Deserialize, Serialize};

/// The Keycloak client settings that can be chosen up front.
///
/// All of them are optional and fall back to the confidential-machine-account
/// defaults this endpoint has always applied, so a caller that only sends
/// `client_id` gets exactly the account it used to get.
///
/// `public_client` is worth setting here rather than editing afterwards:
/// switching a confidential client to public later destroys its stored secret
/// and there is no way to recover the old one.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateServiceAccountCrdRequestBody {
    /// The Keycloak client id, also the name of the `ServiceAccount` resource:
    /// lowercase letters, digits and hyphens. Clients usually derive it from
    /// `display_name` as a slug.
    pub client_id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Human-readable name shown in the console; any characters. Defaults to
    /// `client_id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub public_client: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub redirect_uris: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub web_origins: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateServiceAccountCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(client_id: impl Into<String>) -> Self {
        Self {
            client_id: client_id.into(),
            description: None,
            display_name: None,
            enabled: None,
            public_client: None,
            redirect_uris: None,
            web_origins: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(display_name.into());
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `public_client`.
    #[must_use]
    pub fn public_client(mut self, public_client: impl Into<bool>) -> Self {
        self.public_client = Some(public_client.into());
        self
    }

    /// Sets `redirect_uris`.
    #[must_use]
    pub fn redirect_uris(mut self, redirect_uris: impl Into<Vec<String>>) -> Self {
        self.redirect_uris = Some(redirect_uris.into());
        self
    }

    /// Sets `web_origins`.
    #[must_use]
    pub fn web_origins(mut self, web_origins: impl Into<Vec<String>>) -> Self {
        self.web_origins = Some(web_origins.into());
        self
    }
}
