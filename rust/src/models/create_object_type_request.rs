// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateObjectTypeRequest {
    pub api_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backing_catalog: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backing_schema: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backing_table: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub icon: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub plural_display_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub primary_key_column: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateObjectTypeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(api_name: impl Into<String>, display_name: impl Into<String>) -> Self {
        Self {
            api_name: api_name.into(),
            backing_catalog: None,
            backing_schema: None,
            backing_table: None,
            color: None,
            data_dock_id: None,
            description: None,
            display_name: display_name.into(),
            icon: None,
            plural_display_name: None,
            primary_key_column: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backing_catalog`.
    #[must_use]
    pub fn backing_catalog(mut self, backing_catalog: impl Into<String>) -> Self {
        self.backing_catalog = Some(backing_catalog.into());
        self
    }

    /// Sets `backing_schema`.
    #[must_use]
    pub fn backing_schema(mut self, backing_schema: impl Into<String>) -> Self {
        self.backing_schema = Some(backing_schema.into());
        self
    }

    /// Sets `backing_table`.
    #[must_use]
    pub fn backing_table(mut self, backing_table: impl Into<String>) -> Self {
        self.backing_table = Some(backing_table.into());
        self
    }

    /// Sets `color`.
    #[must_use]
    pub fn color(mut self, color: impl Into<String>) -> Self {
        self.color = Some(color.into());
        self
    }

    /// Sets `data_dock_id`.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `icon`.
    #[must_use]
    pub fn icon(mut self, icon: impl Into<String>) -> Self {
        self.icon = Some(icon.into());
        self
    }

    /// Sets `plural_display_name`.
    #[must_use]
    pub fn plural_display_name(mut self, plural_display_name: impl Into<String>) -> Self {
        self.plural_display_name = Some(plural_display_name.into());
        self
    }

    /// Sets `primary_key_column`.
    #[must_use]
    pub fn primary_key_column(mut self, primary_key_column: impl Into<String>) -> Self {
        self.primary_key_column = Some(primary_key_column.into());
        self
    }
}
