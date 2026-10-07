// this file is @generated
use serde::{Deserialize, Serialize};

use super::{scan_state::ScanState, workload_kind::WorkloadKind};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MapBadge {
    pub critical: i32,

    pub exposed: bool,

    pub fixable: i32,

    /// `FixableCounts.high` — fixable findings that are specifically
    /// HIGH-severity, mirroring how `high` above is "high-severity,
    /// fixable or not" and `fixable` above is "fixable, any severity". Lets
    /// the map badge show "N fixable highs" without deriving it client-side.
    pub fixable_high: i32,

    pub high: i32,

    pub kind: WorkloadKind,

    pub name: String,

    pub scan_state: ScanState,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub severity_max: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MapBadge {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        critical: i32,
        exposed: bool,
        fixable: i32,
        fixable_high: i32,
        high: i32,
        kind: WorkloadKind,
        name: impl Into<String>,
        scan_state: ScanState,
    ) -> Self {
        Self {
            critical,
            exposed,
            fixable,
            fixable_high,
            high,
            kind,
            name: name.into(),
            scan_state,
            severity_max: None,
            extra: serde_json::Map::new(),
        }
    }
}
