// this file is @generated
use serde::{Deserialize, Serialize};

/// Literal bytes stored inline in the spec. Per-file cap 8 KiB; total
/// cap across all file mounts on the app is 32 KiB.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct FileMountSourceInputInlineVariant {
    pub content: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountSourceInputInlineVariant {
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
