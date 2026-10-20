// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateLinkTypeRequest {
    pub api_name: String,

    pub cardinality: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    pub source_object_type_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_property: Option<String>,

    pub target_object_type_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub target_property: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateLinkTypeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        cardinality: impl Into<String>,
        display_name: impl Into<String>,
        source_object_type_id: uuid::Uuid,
        target_object_type_id: uuid::Uuid,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            cardinality: cardinality.into(),
            description: None,
            display_name: display_name.into(),
            source_object_type_id,
            source_property: None,
            target_object_type_id,
            target_property: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `source_property`.
    #[must_use]
    pub fn source_property(mut self, source_property: impl Into<String>) -> Self {
        self.source_property = Some(source_property.into());
        self
    }

    /// Sets `target_property`.
    #[must_use]
    pub fn target_property(mut self, target_property: impl Into<String>) -> Self {
        self.target_property = Some(target_property.into());
        self
    }
}
