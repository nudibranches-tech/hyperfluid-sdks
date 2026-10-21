// this file is @generated
use serde::{Deserialize, Serialize};

/// The person behind a decision, when its `oauth_id` resolved to a console user.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditActor {
    pub email: String,

    pub first_name: String,

    pub id: uuid::Uuid,

    pub last_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditActor {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        email: impl Into<String>,
        first_name: impl Into<String>,
        id: uuid::Uuid,
        last_name: impl Into<String>,
    ) -> Self {
        Self {
            email: email.into(),
            first_name: first_name.into(),
            id,
            last_name: last_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
