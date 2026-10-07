// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CloneIcebergTableRequestBody {
    pub source_schema_name: String,

    pub source_table_name: String,

    pub target_schema_name: String,

    pub target_table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CloneIcebergTableRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        source_schema_name: impl Into<String>,
        source_table_name: impl Into<String>,
        target_schema_name: impl Into<String>,
        target_table_name: impl Into<String>,
    ) -> Self {
        Self {
            source_schema_name: source_schema_name.into(),
            source_table_name: source_table_name.into(),
            target_schema_name: target_schema_name.into(),
            target_table_name: target_table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
