// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateApiKeyResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub key: String,

    pub key_prefix: String,

    pub name: String,

    pub scopes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateApiKeyResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        key: impl Into<String>,
        key_prefix: impl Into<String>,
        name: impl Into<String>,
        scopes: Vec<String>,
    ) -> Self {
        Self {
            created_at,
            expires_at: None,
            id,
            key: key.into(),
            key_prefix: key_prefix.into(),
            name: name.into(),
            scopes,
            extra: serde_json::Map::new(),
        }
    }
}
