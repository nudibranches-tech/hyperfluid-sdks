// this file is @generated
use serde::{Deserialize, Serialize};

/// What the runner needs back to do its job: which run it owns, and the
/// snapshot each table was last left optimized at (the `skip_unchanged`
/// comparison basis).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RegisterOptimizeRunResponse {
    /// Fully qualified table name (`catalog.schema.table`, exactly as the run
    /// reports it in `table_results`) → the snapshot id the most recent run
    /// that finished that table left it at. Empty when `skip_unchanged` is off,
    /// or when no run has finished a table yet.
    pub previous_snapshots: std::collections::HashMap<String, String>,

    pub run_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterOptimizeRunResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        previous_snapshots: std::collections::HashMap<String, String>,
        run_id: uuid::Uuid,
    ) -> Self {
        Self {
            previous_snapshots,
            run_id,
            extra: serde_json::Map::new(),
        }
    }
}
