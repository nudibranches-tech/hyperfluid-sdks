// this file is @generated
use serde::{Deserialize, Serialize};

/// `api_name` is deliberately absent — see [`ObjectType::api_name`].
///
/// PATCH semantics are COALESCE-based: a field that is absent (or `null`) in
/// the request body is left unchanged, and a nullable column can therefore
/// NOT be cleared back to `NULL` via PATCH — grounding
/// (`data_dock_id`/`backing_*`/`primary_key_column`) is effectively one-way
/// for now (ungrounding would be delete+recreate).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateObjectTypeRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub backing_catalog: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub backing_schema: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub backing_table: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub color: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub data_dock_id: Option<Option<uuid::Uuid>>,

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
    pub icon: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub plural_display_name: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub primary_key_column: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateObjectTypeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            backing_catalog: None,
            backing_schema: None,
            backing_table: None,
            color: None,
            data_dock_id: None,
            description: None,
            display_name: None,
            icon: None,
            plural_display_name: None,
            primary_key_column: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backing_catalog`.
    #[must_use]
    pub fn backing_catalog(mut self, backing_catalog: impl Into<String>) -> Self {
        self.backing_catalog = Some(Some(backing_catalog.into()));
        self
    }

    /// Sends `backing_catalog` as `null`, clearing it.
    #[must_use]
    pub fn clear_backing_catalog(mut self) -> Self {
        self.backing_catalog = Some(None);
        self
    }

    /// Sets `backing_schema`.
    #[must_use]
    pub fn backing_schema(mut self, backing_schema: impl Into<String>) -> Self {
        self.backing_schema = Some(Some(backing_schema.into()));
        self
    }

    /// Sends `backing_schema` as `null`, clearing it.
    #[must_use]
    pub fn clear_backing_schema(mut self) -> Self {
        self.backing_schema = Some(None);
        self
    }

    /// Sets `backing_table`.
    #[must_use]
    pub fn backing_table(mut self, backing_table: impl Into<String>) -> Self {
        self.backing_table = Some(Some(backing_table.into()));
        self
    }

    /// Sends `backing_table` as `null`, clearing it.
    #[must_use]
    pub fn clear_backing_table(mut self) -> Self {
        self.backing_table = Some(None);
        self
    }

    /// Sets `color`.
    #[must_use]
    pub fn color(mut self, color: impl Into<String>) -> Self {
        self.color = Some(Some(color.into()));
        self
    }

    /// Sends `color` as `null`, clearing it.
    #[must_use]
    pub fn clear_color(mut self) -> Self {
        self.color = Some(None);
        self
    }

    /// Sets `data_dock_id`.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(Some(data_dock_id.into()));
        self
    }

    /// Sends `data_dock_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_data_dock_id(mut self) -> Self {
        self.data_dock_id = Some(None);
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

    /// Sets `icon`.
    #[must_use]
    pub fn icon(mut self, icon: impl Into<String>) -> Self {
        self.icon = Some(Some(icon.into()));
        self
    }

    /// Sends `icon` as `null`, clearing it.
    #[must_use]
    pub fn clear_icon(mut self) -> Self {
        self.icon = Some(None);
        self
    }

    /// Sets `plural_display_name`.
    #[must_use]
    pub fn plural_display_name(mut self, plural_display_name: impl Into<String>) -> Self {
        self.plural_display_name = Some(Some(plural_display_name.into()));
        self
    }

    /// Sends `plural_display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_plural_display_name(mut self) -> Self {
        self.plural_display_name = Some(None);
        self
    }

    /// Sets `primary_key_column`.
    #[must_use]
    pub fn primary_key_column(mut self, primary_key_column: impl Into<String>) -> Self {
        self.primary_key_column = Some(Some(primary_key_column.into()));
        self
    }

    /// Sends `primary_key_column` as `null`, clearing it.
    #[must_use]
    pub fn clear_primary_key_column(mut self) -> Self {
        self.primary_key_column = Some(None);
        self
    }
}
