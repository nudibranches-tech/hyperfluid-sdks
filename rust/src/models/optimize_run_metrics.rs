// this file is @generated
use serde::{Deserialize, Serialize};

/// Run-level totals across every table the run touched.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OptimizeRunMetrics {
    /// True when the run stopped starting tables because it hit its budget.
    pub budget_exhausted: bool,

    pub bytes_after: i64,

    pub bytes_before: i64,

    pub files_after: i64,

    pub files_before: i64,

    pub snapshots_after: i64,

    pub snapshots_before: i64,

    /// Tables the run had to leave alone because a concurrent writer kept
    /// winning the commit. Not failures — the next run tries them again.
    ///
    /// `#[serde(default)]` because a runner image that predates the field still
    /// reports, and a missing count has to read as "none", not as a rejected
    /// report that leaves the run stuck on `running`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables_conflicted: Option<i32>,

    /// Tables skipped because nothing changed since the last successful run.
    pub tables_skipped: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OptimizeRunMetrics {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget_exhausted: bool,
        bytes_after: i64,
        bytes_before: i64,
        files_after: i64,
        files_before: i64,
        snapshots_after: i64,
        snapshots_before: i64,
        tables_skipped: i32,
    ) -> Self {
        Self {
            budget_exhausted,
            bytes_after,
            bytes_before,
            files_after,
            files_before,
            snapshots_after,
            snapshots_before,
            tables_conflicted: None,
            tables_skipped,
            extra: serde_json::Map::new(),
        }
    }
}
