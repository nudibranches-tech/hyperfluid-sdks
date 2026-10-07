// this file is @generated
use serde::{Deserialize, Serialize};

/// Replace a role's whole permission bundle in one request. The role editor
/// stages adds/removes locally and saves the final set here, so a save is one
/// round-trip + one projection refresh instead of one per toggle.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SetRolePermissionsRequestBody {
    /// The complete set of permission ids the role should hold after the save.
    pub permission_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetRolePermissionsRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permission_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            permission_ids,
            extra: serde_json::Map::new(),
        }
    }
}
