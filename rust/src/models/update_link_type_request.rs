// this file is @generated
use serde::{Deserialize, Serialize};

/// The two endpoints (`source_object_type_id`/`target_object_type_id`) are
/// absent — like `ObjectType::api_name`, they are the link's structural
/// identity; retargeting a link is modelled as delete+recreate.
///
/// PATCH semantics are COALESCE-based: an absent/`null` field is left
/// unchanged, and the nullable join columns (`source_property`/
/// `target_property`) cannot be cleared back to `NULL` via PATCH.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateLinkTypeRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub cardinality: Option<Option<String>>,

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
    pub source_property: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub target_property: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateLinkTypeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cardinality: None,
            description: None,
            display_name: None,
            source_property: None,
            target_property: None,
            extra: serde_json::Map::new(),
        }
    }
}
