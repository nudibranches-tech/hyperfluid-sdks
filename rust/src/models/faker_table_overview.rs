// this file is @generated
use serde::{Deserialize, Serialize};

use super::faker_table_fields::FakerTableFields;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FakerTableOverview {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_container_id: uuid::Uuid,

    pub fields: Vec<FakerTableFields>,

    pub id: uuid::Uuid,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub raw_sql: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        data_container_id: uuid::Uuid,
        fields: Vec<FakerTableFields>,
        id: uuid::Uuid,
        name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            data_container_id,
            fields,
            id,
            name: name.into(),
            raw_sql: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
