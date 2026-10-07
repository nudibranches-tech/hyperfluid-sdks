// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AtlasSearchRequest {
    /// Filter before ranking and limiting results.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub limit: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub locale: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub persona: Option<String>,

    pub query: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub service: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSearchRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(query: impl Into<String>) -> Self {
        Self {
            kind: None,
            limit: None,
            locale: None,
            persona: None,
            query: query.into(),
            service: None,
            extra: serde_json::Map::new(),
        }
    }
}
