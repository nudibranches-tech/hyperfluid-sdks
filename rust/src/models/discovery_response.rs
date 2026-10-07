// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DiscoveryResponse {
    #[serde(rename = "providers.v1")]
    pub providers_v1: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DiscoveryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(providers_v1: impl Into<String>) -> Self {
        Self {
            providers_v1: providers_v1.into(),
            extra: serde_json::Map::new(),
        }
    }
}
