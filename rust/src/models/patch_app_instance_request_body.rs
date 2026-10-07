// this file is @generated
use serde::{Deserialize, Serialize};

/// PATCH body for updating an app instance's DB-only metadata. Does NOT touch
/// the CRD — use `PATCH .../crd` for spec changes (parameters).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchAppInstanceRequestBody {
    /// Optional free-text description. Pass `null` to clear an existing description.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    /// Replacement tag list. Pass an empty array to clear all tags.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchAppInstanceRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }
}
