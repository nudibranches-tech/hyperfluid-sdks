// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SetThresholdsBody {
    pub critical_pct: i32,

    pub warning_pct: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetThresholdsBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(critical_pct: i32, warning_pct: i32) -> Self {
        Self {
            critical_pct,
            warning_pct,
            extra: serde_json::Map::new(),
        }
    }
}
