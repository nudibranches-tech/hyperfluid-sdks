// this file is @generated
use serde::{Deserialize, Serialize};

/// One operation (compaction, expiry, orphan removal, analyze) on one table.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OptimizeOperationResult {
    pub duration_ms: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    pub name: String,

    /// `ok`, `failed` or `skipped`.
    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OptimizeOperationResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(duration_ms: i64, name: impl Into<String>, status: impl Into<String>) -> Self {
        Self {
            duration_ms,
            error: None,
            name: name.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}
