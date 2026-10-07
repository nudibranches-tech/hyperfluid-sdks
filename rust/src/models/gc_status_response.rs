// this file is @generated
use serde::{Deserialize, Serialize};

/// GC schedule and last-run status for a harbor's registry.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GcStatusResponse {
    /// Result of the most-recent GC job: `"Running"`, `"Succeeded"`, or
    /// `"Failed"`. `null` until the first GC run is recorded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_gc_result: Option<String>,

    /// RFC3339 timestamp of the most-recent GC job's completion (or creation
    /// time if still running). `null` until the first GC run completes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_gc_time: Option<String>,

    /// Active cron schedule (5-field). Falls back to `"0 3 * * *"` when not
    /// set on the spec — matches the operator default.
    pub schedule: String,

    /// Whether the daily GC CronJob is suspended. `false` when not set on the spec.
    pub suspended: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GcStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schedule: impl Into<String>, suspended: bool) -> Self {
        Self {
            last_gc_result: None,
            last_gc_time: None,
            schedule: schedule.into(),
            suspended,
            extra: serde_json::Map::new(),
        }
    }
}
