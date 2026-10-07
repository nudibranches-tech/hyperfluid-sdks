// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BucketCredentials {
    pub access_key: String,

    pub endpoint: String,

    pub secret_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketCredentials {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key: impl Into<String>,
        endpoint: impl Into<String>,
        secret_key: impl Into<String>,
    ) -> Self {
        Self {
            access_key: access_key.into(),
            endpoint: endpoint.into(),
            secret_key: secret_key.into(),
            extra: serde_json::Map::new(),
        }
    }
}
