// this file is @generated
use serde::{Deserialize, Serialize};

/// The pipeline's own health, independent of any single scan's outcome — see
/// [`crate::hf_console::domain::workload_security::risk::pipeline_health`].
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ScanPipelineHealth {
    /// The pipeline cannot be trusted at all right now (stale inventory, no
    /// successful scan far past the interval while digests exist, or a
    /// dangerously outdated vulnerability database) — the UI should show a
    /// blocking banner, not just a warning badge.
    pub broken: bool,

    /// Degraded but still trustworthy (elevated failure rate, or a backed-up
    /// queue) — worth a warning, not a blocking banner.
    pub degraded: bool,

    /// `true` when `workload_security.enabled = false` (chart/config) — the
    /// feature was deliberately switched off, so `broken`/`degraded` are
    /// always `false` here too (a disabled feature is not a pipeline
    /// failure, and the chart-gated vmalert rules key on `broken`/
    /// `degraded`, so a disabled deployment must not spuriously page).
    pub disabled: bool,

    pub failed: i64,

    pub inflight: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub inventory_age_seconds: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub oldest_success_age_seconds: Option<i64>,

    pub reasons: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trivy_db_age_hours: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScanPipelineHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        broken: bool,
        degraded: bool,
        disabled: bool,
        failed: i64,
        inflight: i64,
        reasons: Vec<String>,
    ) -> Self {
        Self {
            broken,
            degraded,
            disabled,
            failed,
            inflight,
            inventory_age_seconds: None,
            oldest_success_age_seconds: None,
            reasons,
            trivy_db_age_hours: None,
            extra: serde_json::Map::new(),
        }
    }
}
