// this file is @generated
use serde::{Deserialize, Serialize};

/// The assistant's grounded answer plus machine-usable pointers the UI turns
/// into one-click chips: `suggested_object_types`/`suggested_actions` are
/// `api_name`s that MUST exist in the model (the server drops any the LLM
/// invents before returning — same defence-in-depth posture as
/// `sanitize_proposal`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AssistantAnswer {
    pub answer: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub suggested_actions: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub suggested_object_types: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AssistantAnswer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(answer: impl Into<String>) -> Self {
        Self {
            answer: answer.into(),
            suggested_actions: None,
            suggested_object_types: None,
            extra: serde_json::Map::new(),
        }
    }
}
