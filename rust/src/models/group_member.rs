// this file is @generated
use serde::{Deserialize, Serialize};

/// One member of a [`Group`]: a polymorphic principal (a user or a service
/// account), keyed the same way `grants` keys a principal. Carries the
/// principal's human-readable name so the management UI can list members without
/// an N+1 lookup.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GroupMember {
    pub principal_id: uuid::Uuid,

    /// A user's email or a service account's name (falls back to the id).
    pub principal_name: String,

    /// `"user"` | `"service_account"`.
    pub principal_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GroupMember {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        principal_id: uuid::Uuid,
        principal_name: impl Into<String>,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            principal_id,
            principal_name: principal_name.into(),
            principal_type: principal_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
