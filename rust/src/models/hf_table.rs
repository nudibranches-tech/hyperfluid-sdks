// this file is @generated
use serde::{Deserialize, Serialize};

use super::hf_collumn::HfCollumn;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HfTable {
    pub catalog_name: String,

    pub columns: Vec<HfCollumn>,

    /// The relation is a view, not a base table.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub is_view: Option<bool>,

    pub schema_name: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfTable {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog_name: impl Into<String>,
        columns: Vec<HfCollumn>,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            columns,
            is_view: None,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
