// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiEditResponse {
    /// The rewritten selection — what the editor diffs against the original.
    pub edited_code: String,

    /// The model that produced it.
    pub model: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiEditResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(edited_code: impl Into<String>, model: impl Into<String>) -> Self {
        Self {
            edited_code: edited_code.into(),
            model: model.into(),
            extra: serde_json::Map::new(),
        }
    }
}
