// this file is @generated
use serde::{Deserialize, Serialize};

/// The envelope a `custom` flavor must fit in, as quantity strings.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomFlavorBoundsDto {
    pub cpu_max: String,

    pub cpu_min: String,

    pub disk_max: String,

    pub disk_min: String,

    pub memory_max: String,

    pub memory_min: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomFlavorBoundsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu_max: impl Into<String>,
        cpu_min: impl Into<String>,
        disk_max: impl Into<String>,
        disk_min: impl Into<String>,
        memory_max: impl Into<String>,
        memory_min: impl Into<String>,
    ) -> Self {
        Self {
            cpu_max: cpu_max.into(),
            cpu_min: cpu_min.into(),
            disk_max: disk_max.into(),
            disk_min: disk_min.into(),
            memory_max: memory_max.into(),
            memory_min: memory_min.into(),
            extra: serde_json::Map::new(),
        }
    }
}
