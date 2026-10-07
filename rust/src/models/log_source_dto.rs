// this file is @generated
use serde::{Deserialize, Serialize};

/// A (pod, container) log source in scope, with a hit count — powers the logs
/// explorer's source dropdown (ADR-0020). Independent of the active
/// search/level/source filters so the dropdown stays stable.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct LogSourceDto {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container: Option<String>,

    pub hits: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogSourceDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(hits: i64) -> Self {
        Self {
            container: None,
            hits,
            pod: None,
            extra: serde_json::Map::new(),
        }
    }
}
