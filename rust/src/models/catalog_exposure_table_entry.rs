// this file is @generated
use serde::{Deserialize, Serialize};

/// One table of the catalog as seen by the curation page: present in the
/// introspected Trino metadata, flagged with its current Bifrost visibility.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CatalogExposureTableEntry {
    pub column_count: i32,

    pub exposed: bool,

    pub schema_name: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogExposureTableEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        column_count: i32,
        exposed: bool,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            column_count,
            exposed,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
