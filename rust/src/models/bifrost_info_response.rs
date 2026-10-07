// this file is @generated
use serde::{Deserialize, Serialize};

/// Bifrost connection endpoints, resolved from the console's configured Bifrost
/// addresses (the external REST URL and pgwire endpoint).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostInfoResponse {
    /// GraphQL URL template — substitute a DataDock id for `{data_dock_id}`.
    pub graphql_url_template: String,

    /// PostgreSQL wire-protocol endpoint as `host:port`.
    pub pgwire_endpoint: String,

    /// REST / OpenAPI base URL (e.g. `https://bifrost.example.com`).
    pub rest_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostInfoResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        graphql_url_template: impl Into<String>,
        pgwire_endpoint: impl Into<String>,
        rest_url: impl Into<String>,
    ) -> Self {
        Self {
            graphql_url_template: graphql_url_template.into(),
            pgwire_endpoint: pgwire_endpoint.into(),
            rest_url: rest_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
