// this file is @generated
use serde::{Deserialize, Serialize};

/// PATCH semantics are COALESCE-based: an absent/`null` field is left
/// unchanged, and a nullable field (`description`, `source_column`) cannot be
/// cleared back to `NULL` via PATCH — remapping a property away from a
/// physical column is delete+recreate for now.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdatePropertyDefinitionRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub data_type: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub display_name: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub is_primary_key: Option<Option<bool>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub is_title: Option<Option<bool>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub source_column: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePropertyDefinitionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            data_type: None,
            description: None,
            display_name: None,
            is_primary_key: None,
            is_title: None,
            source_column: None,
            extra: serde_json::Map::new(),
        }
    }
}
