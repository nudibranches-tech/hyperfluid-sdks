// this file is @generated
use serde::{Deserialize, Serialize};

/// Resolved OAuth credentials for a service account, plus the contextual
/// fields (`org`, `org_id`, `api_url`) required by
/// `hfctl auth login --service-account`.
///
/// This is the ONE wire shape for service-account credentials in this crate —
/// shared, verbatim, by two handlers:
/// - `download_service_account_handler` (user-facing, `GET
///   /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`)
/// - `dev_workstations::internal_handlers::get_workstation_service_account_credentials`
///   (operator-only, `GET
///   /internal/orgs/{organization_id}/service-accounts/{service_account_id}/credentials`)
///
/// Both routes appear in different OpenAPI documents (external vs internal)
/// but reference this same Rust type, so their schemas can never drift from
/// each other. `hf_bin_cli::commands::auth::ServiceAccountFile` is the CLI's
/// parse target for the JSON this struct serializes to (either downloaded by
/// hand from the console, or materialized into a dev workstation by the
/// operator) — see the compile-time shape guard next to that struct.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DownloadServiceAccountResponse {
    /// Console API base URL the CLI should target (same value used to generate
    /// the install script).
    pub api_url: String,

    pub auth_uri: String,

    pub client_id: String,

    pub client_secret: String,

    pub issuer: String,

    /// Organization slug — lets `hfctl auth login --service-account` configure
    /// the org automatically, no manual `hfctl config set` needed.
    pub org: String,

    /// Organization UUID — cached client-side so hfctl skips the slug→id lookup.
    pub org_id: uuid::Uuid,

    pub token_uri: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DownloadServiceAccountResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_url: impl Into<String>,
        auth_uri: impl Into<String>,
        client_id: impl Into<String>,
        client_secret: impl Into<String>,
        issuer: impl Into<String>,
        org: impl Into<String>,
        org_id: uuid::Uuid,
        token_uri: impl Into<String>,
    ) -> Self {
        Self {
            api_url: api_url.into(),
            auth_uri: auth_uri.into(),
            client_id: client_id.into(),
            client_secret: client_secret.into(),
            issuer: issuer.into(),
            org: org.into(),
            org_id,
            token_uri: token_uri.into(),
            extra: serde_json::Map::new(),
        }
    }
}
