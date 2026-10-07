// this file is @generated
use serde::{Deserialize, Serialize};

/// Head pod sizing. `None` fields resolve to the platform default.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct NextflowHeadRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowHeadRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu: None,
            memory: None,
            extra: serde_json::Map::new(),
        }
    }
}
