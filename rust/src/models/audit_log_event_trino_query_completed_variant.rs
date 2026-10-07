// this file is @generated
use serde::{Deserialize, Serialize};

use super::trino_query_completed_log::TrinoQueryCompletedLog;

/// A Trino query completed — the SQL + outcome trace root beyond OPA
/// (ADR-0040 roadmap item 4), from the coordinator's built-in HTTP event
/// listener.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventTrinoQueryCompletedVariant {
    pub data: TrinoQueryCompletedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventTrinoQueryCompletedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: TrinoQueryCompletedLog) -> Self {
        Self {
            data,
            r#type: "trino_query_completed".into(),
            extra: serde_json::Map::new(),
        }
    }
}
