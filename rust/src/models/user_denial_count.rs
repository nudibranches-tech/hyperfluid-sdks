// this file is @generated
use serde::{Deserialize, Serialize};

/// Count of denials for a user.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UserDenialCount {
    pub count: i64,

    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserDenialCount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, user_id: impl Into<String>) -> Self {
        Self {
            count,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
