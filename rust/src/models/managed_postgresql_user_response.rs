// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlUserResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub observed_permission_level: Option<String>,

    pub organization_id: uuid::Uuid,

    pub permission_level: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlUserResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        permission_level: impl Into<String>,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            conditions: None,
            created_at,
            description: None,
            id,
            managed_postgresql_id,
            observed_permission_level: None,
            organization_id,
            permission_level: permission_level.into(),
            phase: None,
            slug: slug.into(),
            tags,
            updated_at,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}
