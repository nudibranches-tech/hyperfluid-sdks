// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ComputeDockCrdPartition {
    pub cpu: String,

    pub default: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub gpu: Option<i32>,

    pub memory: String,

    pub name: String,

    pub node_max: i32,

    pub node_min: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub walltime_max: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockCrdPartition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        default: bool,
        memory: impl Into<String>,
        name: impl Into<String>,
        node_max: i32,
        node_min: i32,
    ) -> Self {
        Self {
            cpu: cpu.into(),
            default,
            gpu: None,
            memory: memory.into(),
            name: name.into(),
            node_max,
            node_min,
            walltime_max: None,
            extra: serde_json::Map::new(),
        }
    }
}
