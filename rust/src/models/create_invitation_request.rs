// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateInvitationRequest {
    pub email: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub role_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateInvitationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(email: impl Into<String>) -> Self {
        Self {
            email: email.into(),
            role_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `role_id`.
    #[must_use]
    pub fn role_id(mut self, role_id: impl Into<uuid::Uuid>) -> Self {
        self.role_id = Some(role_id.into());
        self
    }
}
