// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PrRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub body: Option<String>,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(title: impl Into<String>) -> Self {
        Self {
            body: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `body`.
    #[must_use]
    pub fn body(mut self, body: impl Into<String>) -> Self {
        self.body = Some(body.into());
        self
    }
}
