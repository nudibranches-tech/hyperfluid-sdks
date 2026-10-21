// this file is @generated
use serde::{Deserialize, Serialize};

use super::object_storage_usage_collected_log::ObjectStorageUsageCollectedLog;

/// The platform's usage sweep read the organization's buckets on one
/// backend (ADR-0048 D5: the collector's principal is named, and it is
/// audited like every other job that reads object data). One event per
/// sweep per (organization, backend), reported by the operator through
/// the internal API.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventObjectStorageUsageCollectedVariant {
    pub data: ObjectStorageUsageCollectedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventObjectStorageUsageCollectedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ObjectStorageUsageCollectedLog) -> Self {
        Self {
            data,
            r#type: "object_storage_usage_collected".into(),
            extra: serde_json::Map::new(),
        }
    }
}
