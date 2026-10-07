// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TransferDashboardRequest {
    /// OIDC user id of the new owner.
    pub new_owner_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TransferDashboardRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(new_owner_id: uuid::Uuid) -> Self {
        Self {
            new_owner_id,
            extra: serde_json::Map::new(),
        }
    }
}
