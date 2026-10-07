// this file is @generated
use serde::{Deserialize, Serialize};

use super::imported_column::ImportedColumn;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SheetPreview {
    /// The columns the table would get.
    pub columns: Vec<ImportedColumn>,

    /// Why this sheet cannot be imported (empty, header row out of range…).
    /// The other fields are empty when set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    /// 1-based rows spanned by the sheet: the valid values of `header_row`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub first_row: Option<i32>,

    /// 1-based row number of the header, detected or as sent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub header_row: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_row: Option<i32>,

    /// The sheet name; `null` for a CSV.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// The first data rows, one value per column, as displayed text.
    pub rows: Vec<Vec<Option<String>>>,

    /// Data rows in total.
    pub total_rows: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SheetPreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<ImportedColumn>,
        rows: Vec<Vec<Option<String>>>,
        total_rows: i64,
    ) -> Self {
        Self {
            columns,
            error: None,
            first_row: None,
            header_row: None,
            last_row: None,
            name: None,
            rows,
            total_rows,
            extra: serde_json::Map::new(),
        }
    }
}
