// this file is @generated
use serde::{Deserialize, Serialize};

use super::{import_file_format::ImportFileFormat, imported_column::ImportedColumn};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FileImportResult {
    /// `true` if the rows were appended to a table that already existed.
    pub appended: bool,

    pub columns: Vec<ImportedColumn>,

    pub format: ImportFileFormat,

    pub rows_imported: i64,

    /// `catalog.schema` the table lives in.
    pub schema_full_name: String,

    /// The sheet imported, for a workbook.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sheet: Option<String>,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileImportResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        appended: bool,
        columns: Vec<ImportedColumn>,
        format: ImportFileFormat,
        rows_imported: i64,
        schema_full_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            appended,
            columns,
            format,
            rows_imported,
            schema_full_name: schema_full_name.into(),
            sheet: None,
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
