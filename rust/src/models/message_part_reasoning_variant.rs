// this file is @generated
use serde::{Deserialize, Serialize};

/// Model reasoning / thinking trace.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MessagePartReasoningVariant {
    /// opencode part id (`prt_...`); see `Text::id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<String>,

    pub kind: String,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartReasoningVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(text: impl Into<String>) -> Self {
        Self {
            id: None,
            kind: "reasoning".into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}
