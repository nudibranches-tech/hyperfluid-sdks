// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OciRegistryAuth {
    pub auth: String,

    pub password: String,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OciRegistryAuth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        auth: impl Into<String>,
        password: impl Into<String>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            auth: auth.into(),
            password: password.into(),
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}
