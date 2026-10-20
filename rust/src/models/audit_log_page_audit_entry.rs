// this file is @generated
use serde::{Deserialize, Serialize};

use super::audit_log_page_audit_entry_data_item::AuditLogPageAuditEntryDataItem;

/// One keyset-paged slice of an audit read. No total: counting needs a second full scan, so a
/// reader pages forward by `next_cursor` until `has_more` is false.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogPageAuditEntry {
    pub data: Vec<AuditLogPageAuditEntryDataItem>,

    pub has_more: bool,

    /// Pass back as `cursor` for the next page; `None` on the last page.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub next_cursor: Option<String>,

    /// Earliest instant the read covered: the caller's `from`, or the default window's start.
    /// Rows older than this were not searched.
    pub window_start: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogPageAuditEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data: Vec<AuditLogPageAuditEntryDataItem>,
        has_more: bool,
        window_start: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            data,
            has_more,
            next_cursor: None,
            window_start,
            extra: serde_json::Map::new(),
        }
    }
}
