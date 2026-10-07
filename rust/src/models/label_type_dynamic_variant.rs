// this file is @generated
use serde::{Deserialize, Serialize};

use super::dynamic_label_placeholder::DynamicLabelPlaceholder;

/// Dynamic label - category path with extracted placeholders
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct LabelTypeDynamicVariant {
    /// Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")
    pub format: String,

    /// Placeholders to extract from the document
    pub placeholders: Vec<DynamicLabelPlaceholder>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LabelTypeDynamicVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(format: impl Into<String>, placeholders: Vec<DynamicLabelPlaceholder>) -> Self {
        Self {
            format: format.into(),
            placeholders,
            r#type: "dynamic".into(),
            extra: serde_json::Map::new(),
        }
    }
}
