// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostEventDto {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bytes_scanned: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub duration_ms: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_type: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub principal_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub principal_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub principal_type: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub protocol: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_fingerprint: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rows_returned: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub table: Option<String>,

    /// RFC3339 timestamp.
    pub ts: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostEventDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ts: impl Into<String>) -> Self {
        Self {
            bytes_scanned: None,
            data_dock_id: None,
            duration_ms: None,
            error_type: None,
            principal_id: None,
            principal_name: None,
            principal_type: None,
            protocol: None,
            query_fingerprint: None,
            query_id: None,
            rows_returned: None,
            status: None,
            table: None,
            ts: ts.into(),
            extra: serde_json::Map::new(),
        }
    }
}
