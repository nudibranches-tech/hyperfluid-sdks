// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_reply::PermissionReply;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PermissionReplyRequest {
    /// Optional human note forwarded to opencode (e.g. a reject reason).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub reply: PermissionReply,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionReplyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(reply: PermissionReply) -> Self {
        Self {
            message: None,
            reply,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `message`.
    #[must_use]
    pub fn message(mut self, message: impl Into<String>) -> Self {
        self.message = Some(message.into());
        self
    }
}
