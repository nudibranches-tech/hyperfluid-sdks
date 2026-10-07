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
}
