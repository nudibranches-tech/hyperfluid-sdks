// this file is @generated
use serde::{Deserialize, Serialize};

/// A colored KPI threshold (issue #2959): when the stat value crosses `at`,
/// render it in `color`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct KpiThreshold {
    pub at: f64,

    /// "success" | "warning" | "danger".
    pub color: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KpiThreshold {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: f64, color: impl Into<String>) -> Self {
        Self {
            at,
            color: color.into(),
            extra: serde_json::Map::new(),
        }
    }
}
