// this file is @generated
use serde::{Deserialize, Serialize};

use super::list_audit_log_item::ListAuditLogItem;

/// The live tail: raw, per-decision rows not yet compacted into the durable log.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct LiveAuditLog {
    /// The durable log's watermark; rows start one rollup overlap before it, so the newest few
    /// minutes of the durable log also appear here. `None` when no rollup has run yet, in which
    /// case the tail is bounded to the last hour instead.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub complete_as_of: Option<chrono::DateTime<chrono::Utc>>,

    /// Newest first, capped by the request `limit`.
    pub data: Vec<ListAuditLogItem>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LiveAuditLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<ListAuditLogItem>) -> Self {
        Self {
            complete_as_of: None,
            data,
            extra: serde_json::Map::new(),
        }
    }
}
