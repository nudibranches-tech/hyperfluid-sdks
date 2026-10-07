// this file is @generated
use serde::{Deserialize, Serialize};

/// Content is stored inline in the spec.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FileMountSourceResponseInlineVariant {
    /// Literal file content. Empty string is valid (e.g. an intentionally
    /// empty config file).
    pub content: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountSourceResponseInlineVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            r#type: "Inline".into(),
            extra: serde_json::Map::new(),
        }
    }
}
