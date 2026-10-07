// this file is @generated
use serde::{Deserialize, Serialize};

/// Docker token-auth success body (returned by the real impl in #2294).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RegistryTokenResponse {
    pub access_token: String,

    pub expires_in: i64,

    pub issued_at: String,

    pub token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryTokenResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_token: impl Into<String>,
        expires_in: i64,
        issued_at: impl Into<String>,
        token: impl Into<String>,
    ) -> Self {
        Self {
            access_token: access_token.into(),
            expires_in,
            issued_at: issued_at.into(),
            token: token.into(),
            extra: serde_json::Map::new(),
        }
    }
}
