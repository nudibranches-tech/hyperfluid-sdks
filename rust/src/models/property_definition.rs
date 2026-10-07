// this file is @generated
use serde::{Deserialize, Serialize};

/// A typed attribute of an Object Type, optionally mapped to a physical
/// column of the backing table. `data_type` is a free-form semantic type
/// (string/integer/double/boolean/date/timestamp/geo/array/struct/...),
/// intentionally not a Rust enum — same posture as the migration's own
/// comment: the vocabulary must evolve without a schema migration.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PropertyDefinition {
    pub api_name: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_type: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    pub id: uuid::Uuid,

    pub is_primary_key: bool,

    pub is_title: bool,

    pub object_type_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_column: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PropertyDefinition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        data_type: impl Into<String>,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        is_primary_key: bool,
        is_title: bool,
        object_type_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            created_at,
            data_type: data_type.into(),
            description: None,
            display_name: display_name.into(),
            id,
            is_primary_key,
            is_title,
            object_type_id,
            source_column: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
