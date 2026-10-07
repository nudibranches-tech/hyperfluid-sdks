// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgRef {
    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub slug: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(organization_id: uuid::Uuid) -> Self {
        Self {
            organization_id,
            slug: None,
            extra: serde_json::Map::new(),
        }
    }
}
