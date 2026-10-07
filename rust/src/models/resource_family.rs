// this file is @generated
use serde::{Deserialize, Serialize};

/// One node of the resource hierarchy: a family and the family it nests under.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceFamily {
    /// Family key, e.g. `secret`, `data_dock`, `bucket`.
    pub family: String,

    /// The family this one nests under (ancestor grants cascade down), or `null`
    /// for a root / org-scoped family.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parent: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceFamily {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(family: impl Into<String>) -> Self {
        Self {
            family: family.into(),
            parent: None,
            extra: serde_json::Map::new(),
        }
    }
}
