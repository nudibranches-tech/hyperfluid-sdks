// this file is @generated
use serde::{Deserialize, Serialize};

use super::{secret_scope::SecretScope, secret_type::SecretType};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecretMetadataResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub name: String,

    /// Set only for user-scoped secrets: the owning principal's oidc sub, which
    /// is also the second segment of `name` (`users/<owner_user_id>/<leaf>`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub owner_user_id: Option<uuid::Uuid>,

    pub scope: SecretScope,

    pub secret_path: String,

    pub secret_type: SecretType,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretMetadataResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        scope: SecretScope,
        secret_path: impl Into<String>,
        secret_type: SecretType,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            created_by,
            description: None,
            id,
            name: name.into(),
            owner_user_id: None,
            scope,
            secret_path: secret_path.into(),
            secret_type,
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
