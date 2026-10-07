// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AirflowConnectionConditionResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub reason: Option<String>,

    pub status: String,

    #[serde(rename = "type_")]
    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowConnectionConditionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: impl Into<String>, r#type: impl Into<String>) -> Self {
        Self {
            message: None,
            reason: None,
            status: status.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
