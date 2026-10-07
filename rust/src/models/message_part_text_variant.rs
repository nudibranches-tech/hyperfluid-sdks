// this file is @generated
use serde::{Deserialize, Serialize};

/// Prose (markdown).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MessagePartTextVariant {
    /// opencode part id (`prt_...`). Optional for back-compat: rows from an
    /// older BFF omit it and the reducer falls back to append-only ordering.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<String>,

    pub kind: String,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartTextVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(text: impl Into<String>) -> Self {
        Self {
            id: None,
            kind: "text".into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}
