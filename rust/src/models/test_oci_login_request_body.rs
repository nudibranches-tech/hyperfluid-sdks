// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TestOciLoginRequestBody {
    pub password: String,

    /// Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`.
    pub registry_url: String,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestOciLoginRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        password: impl Into<String>,
        registry_url: impl Into<String>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            password: password.into(),
            registry_url: registry_url.into(),
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}
