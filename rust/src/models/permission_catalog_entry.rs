// this file is @generated
use serde::{Deserialize, Serialize};

/// A row of the permission catalog, as exposed to the management UI.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PermissionCatalogEntry {
    pub action: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    /// `<resource_type>:<action>`, e.g. `secret:create`.
    pub key: String,

    pub resource_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        id: uuid::Uuid,
        key: impl Into<String>,
        resource_type: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            description: None,
            id,
            key: key.into(),
            resource_type: resource_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
