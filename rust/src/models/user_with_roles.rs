// this file is @generated
use serde::{Deserialize, Serialize};

use super::role::Role;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UserWithRoles {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub email: String,

    pub first_name: String,

    pub id: uuid::Uuid,

    pub last_name: String,

    pub roles: Vec<Role>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserWithRoles {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        email: impl Into<String>,
        first_name: impl Into<String>,
        id: uuid::Uuid,
        last_name: impl Into<String>,
        roles: Vec<Role>,
    ) -> Self {
        Self {
            created_at,
            email: email.into(),
            first_name: first_name.into(),
            id,
            last_name: last_name.into(),
            roles,
            extra: serde_json::Map::new(),
        }
    }
}
