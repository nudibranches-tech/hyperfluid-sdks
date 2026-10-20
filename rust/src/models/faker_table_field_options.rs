// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct FakerTableFieldOptions {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub blank: Option<f32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableFieldOptions {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            blank: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `blank`.
    #[must_use]
    pub fn blank(mut self, blank: impl Into<f32>) -> Self {
        self.blank = Some(blank.into());
        self
    }
}
