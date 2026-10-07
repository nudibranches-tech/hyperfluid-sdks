// this file is @generated
use serde::{Deserialize, Serialize};

use super::context_provider_response::ContextProviderResponse;

/// Response for list of context providers.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListContextProvidersResponse {
    pub providers: Vec<ContextProviderResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListContextProvidersResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(providers: Vec<ContextProviderResponse>) -> Self {
        Self {
            providers,
            extra: serde_json::Map::new(),
        }
    }
}
