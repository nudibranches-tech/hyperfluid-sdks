// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_key::PermissionKey;

/// The verdict for one checked pair (echoed back so the client can map results).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AccessCheckResult {
    pub action: PermissionKey,

    pub allowed: bool,

    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessCheckResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: PermissionKey, allowed: bool, resource_id: impl Into<String>) -> Self {
        Self {
            action,
            allowed,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
