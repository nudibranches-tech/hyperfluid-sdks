// this file is @generated
use serde::{Deserialize, Serialize};

use super::ref_status::RefStatus;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct CountRefRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub key: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub locked: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pipeline_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<RefStatus>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at_after: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at_before: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CountRefRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            key: None,
            locked: None,
            pipeline_id: None,
            status: None,
            updated_at_after: None,
            updated_at_before: None,
            extra: serde_json::Map::new(),
        }
    }
}
