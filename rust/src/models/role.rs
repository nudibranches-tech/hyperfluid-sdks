// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Role {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub is_system: bool,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Role {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        is_system: bool,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            color: None,
            created_at,
            description: None,
            id,
            is_system,
            name: name.into(),
            organization_id,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
