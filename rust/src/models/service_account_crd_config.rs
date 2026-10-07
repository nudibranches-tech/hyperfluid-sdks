// this file is @generated
use serde::{Deserialize, Serialize};

/// Keycloak-client settings read back from the `ServiceAccount` CRD, for the
/// console's configuration screen. These live only on the CRD — the console
/// database row carries identity and credentials, not client settings.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ServiceAccountCrdConfig {
    pub client_id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub direct_access_grants_enabled: bool,

    pub enabled: bool,

    /// `true` means a browser-flow (public) client that authenticates without a
    /// secret. Such an account has no downloadable credentials.
    pub public_client: bool,

    /// `true` once the operator has reconciled the spec into Keycloak.
    pub ready: bool,

    pub redirect_uris: Vec<String>,

    /// Set while a requested secret rotation has not been applied yet.
    pub secret_rotation_pending: bool,

    pub service_accounts_enabled: bool,

    pub web_origins: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountCrdConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client_id: impl Into<String>,
        direct_access_grants_enabled: bool,
        enabled: bool,
        public_client: bool,
        ready: bool,
        redirect_uris: Vec<String>,
        secret_rotation_pending: bool,
        service_accounts_enabled: bool,
        web_origins: Vec<String>,
    ) -> Self {
        Self {
            client_id: client_id.into(),
            description: None,
            direct_access_grants_enabled,
            enabled,
            public_client,
            ready,
            redirect_uris,
            secret_rotation_pending,
            service_accounts_enabled,
            web_origins,
            extra: serde_json::Map::new(),
        }
    }
}
