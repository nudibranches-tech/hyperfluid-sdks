// this file is @generated
use serde::{Deserialize, Serialize};

/// Open Data connector source configuration
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OpenDataSourceConfig {
    /// Dataset identifier from the open data catalog (e.g., "rnic")
    pub dataset_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenDataSourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(dataset_id: impl Into<String>) -> Self {
        Self {
            dataset_id: dataset_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
