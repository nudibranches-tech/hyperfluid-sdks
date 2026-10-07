// this file is @generated
use serde::{Deserialize, Serialize};

use super::identity_provider_kind::IdentityProviderKind;

/// A brokered identity provider as returned to API callers. The client secret
/// is deliberately absent — it is write-only and lives only in Keycloak.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IdentityProvider {
    /// Stable identifier and Keycloak alias (e.g. `github`).
    pub alias: String,

    pub client_id: String,

    pub display_name: String,

    pub enabled: bool,

    pub kind: IdentityProviderKind,

    /// Issuer/base URL, present only for a custom OIDC provider.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oidc_base_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IdentityProvider {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        alias: impl Into<String>,
        client_id: impl Into<String>,
        display_name: impl Into<String>,
        enabled: bool,
        kind: IdentityProviderKind,
    ) -> Self {
        Self {
            alias: alias.into(),
            client_id: client_id.into(),
            display_name: display_name.into(),
            enabled,
            kind,
            oidc_base_url: None,
            extra: serde_json::Map::new(),
        }
    }
}
