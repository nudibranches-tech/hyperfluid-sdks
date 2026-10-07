// this file is @generated
use serde::{Deserialize, Serialize};

/// One sweep of a catalog.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergHealthScan {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub data_container_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    pub id: uuid::Uuid,

    pub started_at: chrono::DateTime<chrono::Utc>,

    /// `running`, `Success`, `PartialFailure`, `Failed` or `Aborted`.
    pub status: String,

    pub tables_failed: i32,

    pub tables_scanned: i32,

    /// `None` until the sweep has finished listing the catalog.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables_total: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub triggered_by: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergHealthScan {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_container_id: uuid::Uuid,
        id: uuid::Uuid,
        started_at: chrono::DateTime<chrono::Utc>,
        status: impl Into<String>,
        tables_failed: i32,
        tables_scanned: i32,
    ) -> Self {
        Self {
            completed_at: None,
            data_container_id,
            error: None,
            id,
            started_at,
            status: status.into(),
            tables_failed,
            tables_scanned,
            tables_total: None,
            triggered_by: None,
            extra: serde_json::Map::new(),
        }
    }
}
