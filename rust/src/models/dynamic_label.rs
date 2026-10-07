// this file is @generated
use serde::{Deserialize, Serialize};

use super::dynamic_label_placeholder::DynamicLabelPlaceholder;

/// Dynamic label configuration with format string and placeholders.
/// The format string contains placeholders like {year}, {date}, {name} that
/// get replaced with extracted values.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DynamicLabel {
    /// Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")
    pub format: String,

    /// Placeholders to extract from the document
    pub placeholders: Vec<DynamicLabelPlaceholder>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DynamicLabel {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(format: impl Into<String>, placeholders: Vec<DynamicLabelPlaceholder>) -> Self {
        Self {
            format: format.into(),
            placeholders,
            extra: serde_json::Map::new(),
        }
    }
}
