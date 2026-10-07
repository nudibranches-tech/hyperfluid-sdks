// this file is @generated
use serde::{Deserialize, Serialize};

/// One selectable choice of a question.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QuestionOption {
    /// Explanation of what choosing this option means.
    pub description: String,

    /// Display text (short, 1–5 words).
    pub label: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuestionOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(description: impl Into<String>, label: impl Into<String>) -> Self {
        Self {
            description: description.into(),
            label: label.into(),
            extra: serde_json::Map::new(),
        }
    }
}
