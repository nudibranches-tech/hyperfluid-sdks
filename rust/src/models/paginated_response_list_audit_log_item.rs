// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    paginated_response_list_audit_log_item_data_item::PaginatedResponseListAuditLogItemDataItem,
    pagination_meta::PaginationMeta,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PaginatedResponseListAuditLogItem {
    pub data: Vec<PaginatedResponseListAuditLogItemDataItem>,

    pub meta: PaginationMeta,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PaginatedResponseListAuditLogItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<PaginatedResponseListAuditLogItemDataItem>, meta: PaginationMeta) -> Self {
        Self {
            data,
            meta,
            extra: serde_json::Map::new(),
        }
    }
}
