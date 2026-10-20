// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for one usage sweep over one organization's buckets on one
/// backend. It names who read (the collector's principal), where (the
/// backend and its driver), how much (buckets read, and those whose read
/// failed) and when; never a bucket's content, key or credential.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObjectStorageUsageCollectedLog {
    /// The `ObjectStorageBackend` (the zone id) the buckets live on.
    pub backend: String,

    /// Buckets whose read failed (nothing recorded for them this sweep).
    pub buckets_failed: i32,

    /// Buckets whose usage was read and recorded.
    pub buckets_read: i32,

    /// `cephRgw` or `s3`.
    pub driver: String,

    pub finished_at: chrono::DateTime<chrono::Utc>,

    /// Always [`OBJECT_STORAGE_USAGE_COLLECTOR_PRINCIPAL`].
    pub principal: String,

    pub started_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectStorageUsageCollectedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backend: impl Into<String>,
        buckets_failed: i32,
        buckets_read: i32,
        driver: impl Into<String>,
        finished_at: chrono::DateTime<chrono::Utc>,
        principal: impl Into<String>,
        started_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            backend: backend.into(),
            buckets_failed,
            buckets_read,
            driver: driver.into(),
            finished_at,
            principal: principal.into(),
            started_at,
            extra: serde_json::Map::new(),
        }
    }
}
