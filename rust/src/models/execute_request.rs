// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ExecuteRequest {
    pub data_dock_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub limit: Option<i64>,

    pub sql: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub timeout_seconds: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExecuteRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid, sql: impl Into<String>) -> Self {
        Self {
            data_dock_id,
            limit: None,
            sql: sql.into(),
            timeout_seconds: None,
            extra: serde_json::Map::new(),
        }
    }
}
