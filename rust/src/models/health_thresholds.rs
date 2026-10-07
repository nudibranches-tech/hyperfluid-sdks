// this file is @generated
use serde::{Deserialize, Serialize};

/// What "too small", "too many deletes" and "too much history" currently mean
/// for this catalog.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HealthThresholds {
    /// True when these came from the catalog's own maintenance schedule rather
    /// than from the defaults.
    pub from_schedule: bool,

    /// Derived from the schedule's `compact_files.file_size_threshold`, or the
    /// platform default when no schedule exists.
    pub small_file_threshold_bytes: i64,

    /// Derived from `expire_snapshots.retention_threshold`, in days.
    pub snapshot_retention_days: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HealthThresholds {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from_schedule: bool,
        small_file_threshold_bytes: i64,
        snapshot_retention_days: f64,
    ) -> Self {
        Self {
            from_schedule,
            small_file_threshold_bytes,
            snapshot_retention_days,
            extra: serde_json::Map::new(),
        }
    }
}
