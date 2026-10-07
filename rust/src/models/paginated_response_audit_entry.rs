// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    paginated_response_audit_entry_data_item::PaginatedResponseAuditEntryDataItem,
    pagination_meta::PaginationMeta,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PaginatedResponseAuditEntry {
    pub data: Vec<PaginatedResponseAuditEntryDataItem>,

    pub meta: PaginationMeta,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PaginatedResponseAuditEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<PaginatedResponseAuditEntryDataItem>, meta: PaginationMeta) -> Self {
        Self {
            data,
            meta,
            extra: serde_json::Map::new(),
        }
    }
}
