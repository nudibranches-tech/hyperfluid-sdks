// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostFeatureStatusResponse {
    pub full_text_search_enabled: bool,

    pub graphql_enabled: bool,

    pub mcp_enabled: bool,

    pub openapi_enabled: bool,

    pub postgresql_enabled: bool,

    pub vector_search_enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostFeatureStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        full_text_search_enabled: bool,
        graphql_enabled: bool,
        mcp_enabled: bool,
        openapi_enabled: bool,
        postgresql_enabled: bool,
        vector_search_enabled: bool,
    ) -> Self {
        Self {
            full_text_search_enabled,
            graphql_enabled,
            mcp_enabled,
            openapi_enabled,
            postgresql_enabled,
            vector_search_enabled,
            extra: serde_json::Map::new(),
        }
    }
}
