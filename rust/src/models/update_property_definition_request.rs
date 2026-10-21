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

    /// Sets `data_type`.
    #[must_use]
    pub fn data_type(mut self, data_type: impl Into<String>) -> Self {
        self.data_type = Some(Some(data_type.into()));
        self
    }

    /// Sends `data_type` as `null`, clearing it.
    #[must_use]
    pub fn clear_data_type(mut self) -> Self {
        self.data_type = Some(None);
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

    /// Sets `is_primary_key`.
    #[must_use]
    pub fn is_primary_key(mut self, is_primary_key: impl Into<bool>) -> Self {
        self.is_primary_key = Some(Some(is_primary_key.into()));
        self
    }

    /// Sends `is_primary_key` as `null`, clearing it.
    #[must_use]
    pub fn clear_is_primary_key(mut self) -> Self {
        self.is_primary_key = Some(None);
        self
    }

    /// Sets `is_title`.
    #[must_use]
    pub fn is_title(mut self, is_title: impl Into<bool>) -> Self {
        self.is_title = Some(Some(is_title.into()));
        self
    }

    /// Sends `is_title` as `null`, clearing it.
    #[must_use]
    pub fn clear_is_title(mut self) -> Self {
        self.is_title = Some(None);
        self
    }

    /// Sets `source_column`.
    #[must_use]
    pub fn source_column(mut self, source_column: impl Into<String>) -> Self {
        self.source_column = Some(Some(source_column.into()));
        self
    }

    /// Sends `source_column` as `null`, clearing it.
    #[must_use]
    pub fn clear_source_column(mut self) -> Self {
        self.source_column = Some(None);
        self
    }
}
