// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    table_health_finding_kind::TableHealthFindingKind, table_health_severity::TableHealthSeverity,
};

/// One reason a table is not healthy.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TableHealthFinding {
    pub kind: TableHealthFindingKind,

    /// The measured value. Its unit depends on `kind`; see the variant docs.
    pub observed: f64,

    /// The maintenance operation that fixes it — `compact_files`,
    /// `expire_snapshots`.
    pub remedy: String,

    pub severity: TableHealthSeverity,

    /// The value `observed` had to cross for this finding to fire, on the same
    /// scale. Returned so the UI can say what the verdict was measured against
    /// instead of asking the reader to trust it.
    pub threshold: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TableHealthFinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: TableHealthFindingKind,
        observed: f64,
        remedy: impl Into<String>,
        severity: TableHealthSeverity,
        threshold: f64,
    ) -> Self {
        Self {
            kind,
            observed,
            remedy: remedy.into(),
            severity,
            threshold,
            extra: serde_json::Map::new(),
        }
    }
}
