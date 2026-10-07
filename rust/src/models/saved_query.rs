// this file is @generated
use serde::{Deserialize, Serialize};

use super::schedule_state::ScheduleState;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SavedQuery {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    pub data_dock_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub schedule: Option<ScheduleState>,

    pub sql_text: String,

    pub tags: Vec<String>,

    pub title: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub visibility: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SavedQuery {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        sql_text: impl Into<String>,
        tags: Vec<String>,
        title: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        visibility: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            created_by,
            data_dock_id,
            description: None,
            id,
            organization_id,
            schedule: None,
            sql_text: sql_text.into(),
            tags,
            title: title.into(),
            updated_at,
            visibility: visibility.into(),
            extra: serde_json::Map::new(),
        }
    }
}
