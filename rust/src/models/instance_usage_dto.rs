// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct InstanceUsageDto {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_millicores: Option<f64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_mib: Option<f64>,

    pub name: String,

    /// Container restarts of this instance over the range.
    pub restarts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstanceUsageDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, restarts: i64) -> Self {
        Self {
            cpu_millicores: None,
            memory_mib: None,
            name: name.into(),
            restarts,
            extra: serde_json::Map::new(),
        }
    }
}
