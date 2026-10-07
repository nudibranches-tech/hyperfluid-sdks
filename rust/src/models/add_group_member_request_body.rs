// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AddGroupMemberRequestBody {
    pub principal_id: uuid::Uuid,

    /// `user` | `service_account`.
    pub principal_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AddGroupMemberRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(principal_id: uuid::Uuid, principal_type: impl Into<String>) -> Self {
        Self {
            principal_id,
            principal_type: principal_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
