// this file is @generated
use serde::{Deserialize, Serialize};

use super::{import_file_format::ImportFileFormat, sheet_preview::SheetPreview};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FilePreview {
    pub format: ImportFileFormat,

    /// CSV only: the delimiter used — the one sent, or the one guessed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub separator: Option<String>,

    /// One entry per worksheet, in workbook order; a single entry, with no
    /// name, for a CSV.
    pub sheets: Vec<SheetPreview>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FilePreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(format: ImportFileFormat, sheets: Vec<SheetPreview>) -> Self {
        Self {
            format,
            separator: None,
            sheets,
            extra: serde_json::Map::new(),
        }
    }
}
