// this file is @generated
use serde::{Deserialize, Serialize};

/// One Iceberg table, in the data container its catalog belongs to.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineFieldReferenceTableVariant {
    pub data_container_id: uuid::Uuid,

    pub kind: String,

    pub schema: String,

    pub table: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineFieldReferenceTableVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_container_id: uuid::Uuid,
        schema: impl Into<String>,
        table: impl Into<String>,
    ) -> Self {
        Self {
            data_container_id,
            kind: "table".into(),
            schema: schema.into(),
            table: table.into(),
            extra: serde_json::Map::new(),
        }
    }
}
