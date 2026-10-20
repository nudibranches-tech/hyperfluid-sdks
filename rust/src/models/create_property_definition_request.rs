// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePropertyDefinitionRequest {
    pub api_name: String,

    pub data_type: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub is_primary_key: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub is_title: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_column: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePropertyDefinitionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        data_type: impl Into<String>,
        display_name: impl Into<String>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            data_type: data_type.into(),
            description: None,
            display_name: display_name.into(),
            is_primary_key: None,
            is_title: None,
            source_column: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `is_primary_key`.
    #[must_use]
    pub fn is_primary_key(mut self, is_primary_key: impl Into<bool>) -> Self {
        self.is_primary_key = Some(is_primary_key.into());
        self
    }

    /// Sets `is_title`.
    #[must_use]
    pub fn is_title(mut self, is_title: impl Into<bool>) -> Self {
        self.is_title = Some(is_title.into());
        self
    }

    /// Sets `source_column`.
    #[must_use]
    pub fn source_column(mut self, source_column: impl Into<String>) -> Self {
        self.source_column = Some(source_column.into());
        self
    }
}
