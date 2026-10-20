// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_key::PermissionKey;

/// One `(action, resource)` pair to test for the caller.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AccessCheckItem {
    pub action: PermissionKey,

    /// Resource scope path / HRN id; empty for an org- or collection-level action.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessCheckItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: PermissionKey) -> Self {
        Self {
            action,
            resource_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `resource_id`.
    #[must_use]
    pub fn resource_id(mut self, resource_id: impl Into<String>) -> Self {
        self.resource_id = Some(resource_id.into());
        self
    }
}
