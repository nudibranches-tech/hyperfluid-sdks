// this file is @generated
use serde::{Deserialize, Serialize};

/// A `(schema, table)` pair in a catalog's exposure allowlist.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ExposedTableRef {
    pub schema_name: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExposedTableRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schema_name: impl Into<String>, table_name: impl Into<String>) -> Self {
        Self {
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
