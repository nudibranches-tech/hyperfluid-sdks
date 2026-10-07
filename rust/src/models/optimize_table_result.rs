// this file is @generated
use serde::{Deserialize, Serialize};

use super::optimize_operation_result::OptimizeOperationResult;

/// What one table looked like before and after its operations ran.
///
/// Trino's `ALTER TABLE … EXECUTE optimize` reports nothing about what it did,
/// so these are measured by the runner from the table's own `$files` and
/// `$snapshots` metadata tables on either side of the operations. `None` means
/// the measurement itself failed — never zero, which would read as "nothing to
/// reclaim".
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OptimizeTableResult {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bytes_after: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub bytes_before: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub duration_ms: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub files_after: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub files_before: Option<i64>,

    /// The table's full physical layout as the run LEFT it, which is what the
    /// health store is graded on. Absent for a skipped table (nothing was
    /// measured) and for a report from a runner that predates the field, so an
    /// older image degrades to "health is not refreshed by runs" rather than to
    /// a wall of blank measurements.
    ///
    /// Opaque in the OpenAPI on purpose: it is transport from the runner into
    /// the health store, and nothing in the console reads it off a run. The
    /// typed shape the UI does read is `IcebergTableHealth`, from the health
    /// routes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layout: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub operations: Vec<OptimizeOperationResult>,

    /// Why the table was skipped (unchanged since last run, out of time budget,
    /// excluded by pattern).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub skip_reason: Option<String>,

    /// Snapshot id current at the end of the table's run — the value the next
    /// run compares against when `skip_unchanged` is on.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub snapshot_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub snapshots_after: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub snapshots_before: Option<i64>,

    /// `pending` (in scope, not started), `running` (in flight), `ok`, `failed`
    /// or `skipped`.
    pub status: String,

    pub table: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OptimizeTableResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        operations: Vec<OptimizeOperationResult>,
        status: impl Into<String>,
        table: impl Into<String>,
    ) -> Self {
        Self {
            bytes_after: None,
            bytes_before: None,
            duration_ms: None,
            files_after: None,
            files_before: None,
            layout: None,
            operations,
            skip_reason: None,
            snapshot_id: None,
            snapshots_after: None,
            snapshots_before: None,
            status: status.into(),
            table: table.into(),
            extra: serde_json::Map::new(),
        }
    }
}
