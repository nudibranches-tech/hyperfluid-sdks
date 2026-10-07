// this file is @generated
use serde::{Deserialize, Serialize};

use super::import_column_type::ImportColumnType;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImportedColumn {
    pub data_type: ImportColumnType,

    /// The column name in the table.
    pub name: String,

    /// The header as it reads in the file.
    pub source_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImportedColumn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_type: ImportColumnType,
        name: impl Into<String>,
        source_name: impl Into<String>,
    ) -> Self {
        Self {
            data_type,
            name: name.into(),
            source_name: source_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
