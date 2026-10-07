// this file is @generated
use serde::{Deserialize, Serialize};

/// Iceberg table metadata stored in Hyperfluid
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergTableMetadata {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub ddl_statement: String,

    pub id: uuid::Uuid,

    pub schema_id: uuid::Uuid,

    pub table_name: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergTableMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        ddl_statement: impl Into<String>,
        id: uuid::Uuid,
        schema_id: uuid::Uuid,
        table_name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            creator_id,
            ddl_statement: ddl_statement.into(),
            id,
            schema_id,
            table_name: table_name.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
