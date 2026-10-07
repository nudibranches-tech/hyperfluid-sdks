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
    pub client_id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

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
            enabled: None,
            public_client: None,
            redirect_uris: None,
            web_origins: None,
            extra: serde_json::Map::new(),
        }
    }
}
