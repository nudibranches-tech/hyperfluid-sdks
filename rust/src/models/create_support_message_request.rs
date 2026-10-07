// this file is @generated
use serde::{Deserialize, Serialize};

/// A tenant reply. Deliberately just a body: there is no field a tenant could
/// set that would make this message invisible to themselves.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSupportMessageRequest {
    pub body_markdown: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSupportMessageRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(body_markdown: impl Into<String>) -> Self {
        Self {
            body_markdown: body_markdown.into(),
            extra: serde_json::Map::new(),
        }
    }
}
