// this file is @generated
use serde::{Deserialize, Serialize};

use super::iceberg_health_scan::IcebergHealthScan;

/// The catalog at a glance.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergHealthSummary {
    pub delete_files_total: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_scan: Option<IcebergHealthScan>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub newest_measured_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Oldest measurement in the set: how far behind the whole picture is.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oldest_measured_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Data files compaction could plausibly remove, summed over tables that
    /// need it.
    pub reclaimable_files: i64,

    /// Small data files across the catalog — the raw size of the compaction
    /// backlog.
    pub small_files_total: i64,

    pub tables_critical: i64,

    pub tables_healthy: i64,

    pub tables_measured: i64,

    /// Tables that need attention and that the maintenance schedule does not
    /// cover — work the nightly run will never do, however green it looks.
    pub tables_needing_attention_out_of_scope: i64,

    pub tables_unknown: i64,

    pub tables_warning: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergHealthSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        delete_files_total: i64,
        reclaimable_files: i64,
        small_files_total: i64,
        tables_critical: i64,
        tables_healthy: i64,
        tables_measured: i64,
        tables_needing_attention_out_of_scope: i64,
        tables_unknown: i64,
        tables_warning: i64,
    ) -> Self {
        Self {
            delete_files_total,
            last_scan: None,
            newest_measured_at: None,
            oldest_measured_at: None,
            reclaimable_files,
            small_files_total,
            tables_critical,
            tables_healthy,
            tables_measured,
            tables_needing_attention_out_of_scope,
            tables_unknown,
            tables_warning,
            extra: serde_json::Map::new(),
        }
    }
}
