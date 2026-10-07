// this file is @generated
use serde::{Deserialize, Serialize};

/// Rolling outcome of a catalog's maintenance, over the summary window.
///
/// Everything here is derived from runs the console recorded, not from the
/// metrics store: the runner is a batch pod that is gone by the time anyone
/// looks, so its outcome numbers are reported to us and kept, rather than
/// scraped.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergOptimizeSummary {
    /// Median-free on purpose: the average is what a capacity conversation
    /// uses, and a single run's outlier is visible in the history right below.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub avg_duration_ms: Option<i64>,

    /// Storage the window's runs handed back, i.e. sum of `bytes_before -
    /// bytes_after` over runs where both were measured. Can be negative:
    /// compaction rewrites files and a run can legitimately end up larger.
    pub bytes_reclaimed: i64,

    /// Files merged away, same basis as `bytes_reclaimed`.
    pub files_removed: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_run_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_run_status: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_success_at: Option<chrono::DateTime<chrono::Utc>>,

    pub runs_failed: i64,

    /// Runs still in flight (or never terminated) at read time.
    pub runs_running: i64,

    pub runs_succeeded: i64,

    pub runs_total: i64,

    pub snapshots_expired: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables_last_run: Option<i32>,

    /// Length of the window these totals cover.
    pub window_days: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergOptimizeSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bytes_reclaimed: i64,
        files_removed: i64,
        runs_failed: i64,
        runs_running: i64,
        runs_succeeded: i64,
        runs_total: i64,
        snapshots_expired: i64,
        window_days: i32,
    ) -> Self {
        Self {
            avg_duration_ms: None,
            bytes_reclaimed,
            files_removed,
            last_run_at: None,
            last_run_status: None,
            last_success_at: None,
            runs_failed,
            runs_running,
            runs_succeeded,
            runs_total,
            snapshots_expired,
            tables_last_run: None,
            window_days,
            extra: serde_json::Map::new(),
        }
    }
}
