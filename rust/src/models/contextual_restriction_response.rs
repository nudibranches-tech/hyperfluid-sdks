// this file is @generated
use serde::{Deserialize, Serialize};

/// Response for a contextual restriction.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContextualRestrictionResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<uuid::Uuid>,

    pub data_selector: serde_json::Value,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub enabled: bool,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub priority: i32,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub user_requirement: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContextualRestrictionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        data_selector: serde_json::Value,
        enabled: bool,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        priority: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
        user_requirement: serde_json::Value,
    ) -> Self {
        Self {
            created_at,
            data_dock_id: None,
            data_selector,
            description: None,
            enabled,
            id,
            name: name.into(),
            organization_id,
            priority,
            updated_at,
            user_requirement,
            extra: serde_json::Map::new(),
        }
    }
}
