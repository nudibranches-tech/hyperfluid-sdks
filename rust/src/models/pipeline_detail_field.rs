// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_field_reference::PipelineFieldReference;

/// A single labeled field shown on a connector detail page.
/// Sensitive fields are masked in the UI; copyable fields show a copy button.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineDetailField {
    pub copyable: bool,

    pub label: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub reference: Option<PipelineFieldReference>,

    pub sensitive: bool,

    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineDetailField {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        copyable: bool,
        label: impl Into<String>,
        sensitive: bool,
        value: impl Into<String>,
    ) -> Self {
        Self {
            copyable,
            label: label.into(),
            reference: None,
            sensitive,
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}
