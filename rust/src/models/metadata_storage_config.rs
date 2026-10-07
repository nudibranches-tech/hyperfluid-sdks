// this file is @generated
use serde::{Deserialize, Serialize};

/// Metadata storage configuration (Trino/Iceberg for document metadata)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct MetadataStorageConfig {
    /// Data Container ID for the Iceberg catalog (DataDock is resolved automatically)
    pub data_container_id: uuid::Uuid,

    /// Trino schema name
    pub schema_name: String,

    /// Trino table name
    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MetadataStorageConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_container_id: uuid::Uuid,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            data_container_id,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
