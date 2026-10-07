// this file is @generated
use serde::{Deserialize, Serialize};

use super::{table_health_finding::TableHealthFinding, table_health_severity::TableHealthSeverity};

/// One table, measured and graded.
///
/// The raw measurement travels with the verdict on purpose: a badge nobody can
/// check is a badge nobody believes, and the numbers are what make "compact
/// this" an argument rather than an instruction.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergTableHealth {
    /// Mean data file size — the number the compaction target is set against.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub avg_data_file_bytes: Option<i64>,

    /// Roughly how few data files compaction could leave behind. A floor, not
    /// a promise: Iceberg will not merge across partitions.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub compacted_file_estimate: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_file_count: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub delete_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub delete_file_count: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub file_count: Option<i64>,

    pub findings: Vec<TableHealthFinding>,

    /// Whether the catalog's maintenance schedule would touch this table.
    ///
    /// A fragmented table its own schedule excludes is the finding nobody goes
    /// looking for: the maintenance page says everything succeeded, because
    /// everything it was allowed to touch did.
    pub in_maintenance_scope: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_commit_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_data_file_bytes: Option<i64>,

    pub measured_at: chrono::DateTime<chrono::Utc>,

    /// `scan` (an on-demand sweep) or `run` (a maintenance run reporting the
    /// state it left the table in).
    pub measured_by: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub min_data_file_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub oldest_snapshot_at: Option<chrono::DateTime<chrono::Utc>>,

    /// True when only the basic `$files` aggregate could be read, so
    /// file-content-dependent findings could not be evaluated at all. The
    /// severity then covers less than it appears to, and the UI says so.
    pub partial_measurement: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub record_count: Option<i64>,

    pub schema_name: String,

    pub severity: TableHealthSeverity,

    /// Bare table name, split out so the UI does not have to parse the FQN.
    pub short_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub small_data_file_count: Option<i64>,

    /// Share of data files below the threshold, `0..1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub small_file_ratio: Option<f64>,

    /// The threshold this measurement's small-file count was taken against.
    /// Shown so a reader can tell a stale grading from a current one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub small_file_threshold_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub snapshot_count: Option<i64>,

    /// `catalog.schema.table` — the same string a maintenance run reports.
    pub table_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub total_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergTableHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        findings: Vec<TableHealthFinding>,
        in_maintenance_scope: bool,
        measured_at: chrono::DateTime<chrono::Utc>,
        measured_by: impl Into<String>,
        partial_measurement: bool,
        schema_name: impl Into<String>,
        severity: TableHealthSeverity,
        short_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            avg_data_file_bytes: None,
            compacted_file_estimate: None,
            data_bytes: None,
            data_file_count: None,
            delete_bytes: None,
            delete_file_count: None,
            file_count: None,
            findings,
            in_maintenance_scope,
            last_commit_at: None,
            max_data_file_bytes: None,
            measured_at,
            measured_by: measured_by.into(),
            min_data_file_bytes: None,
            oldest_snapshot_at: None,
            partial_measurement,
            record_count: None,
            schema_name: schema_name.into(),
            severity,
            short_name: short_name.into(),
            small_data_file_count: None,
            small_file_ratio: None,
            small_file_threshold_bytes: None,
            snapshot_count: None,
            table_name: table_name.into(),
            total_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}
