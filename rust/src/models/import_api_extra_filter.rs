// this file is @generated
use serde::{Deserialize, Serialize};

/// Filter on a field within the `extra` JSON object returned by the Import API.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ImportApiExtraFilter {
    /// Key within `extra` to filter on (e.g. "rubrique_parent_title")
    pub field: String,

    /// Expected string value
    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImportApiExtraFilter {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(field: impl Into<String>, value: impl Into<String>) -> Self {
        Self {
            field: field.into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}
