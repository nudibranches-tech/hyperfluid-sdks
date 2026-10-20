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

    /// Sets `cardinality`.
    #[must_use]
    pub fn cardinality(mut self, cardinality: impl Into<String>) -> Self {
        self.cardinality = Some(Some(cardinality.into()));
        self
    }

    /// Sends `cardinality` as `null`, clearing it.
    #[must_use]
    pub fn clear_cardinality(mut self) -> Self {
        self.cardinality = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `source_property`.
    #[must_use]
    pub fn source_property(mut self, source_property: impl Into<String>) -> Self {
        self.source_property = Some(Some(source_property.into()));
        self
    }

    /// Sends `source_property` as `null`, clearing it.
    #[must_use]
    pub fn clear_source_property(mut self) -> Self {
        self.source_property = Some(None);
        self
    }

    /// Sets `target_property`.
    #[must_use]
    pub fn target_property(mut self, target_property: impl Into<String>) -> Self {
        self.target_property = Some(Some(target_property.into()));
        self
    }

    /// Sends `target_property` as `null`, clearing it.
    #[must_use]
    pub fn clear_target_property(mut self) -> Self {
        self.target_property = Some(None);
        self
    }
}
