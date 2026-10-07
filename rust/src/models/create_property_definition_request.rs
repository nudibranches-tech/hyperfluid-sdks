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
}
