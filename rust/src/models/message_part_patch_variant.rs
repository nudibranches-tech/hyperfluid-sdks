// this file is @generated
use serde::{Deserialize, Serialize};

/// A filesystem patch the agent applied; lists the changed files.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MessagePartPatchVariant {
    pub files: Vec<String>,

    /// opencode part id (`prt_...`); see `Text::id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<String>,

    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartPatchVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(files: Vec<String>) -> Self {
        Self {
            files,
            id: None,
            kind: "patch".into(),
            extra: serde_json::Map::new(),
        }
    }
}
