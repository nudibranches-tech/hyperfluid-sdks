// this file is @generated
use serde::{Deserialize, Serialize};

/// Ceiling on the task namespace. `None` fields resolve to the platform
/// defaults.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct NextflowTaskQuotaRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_pods: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowTaskQuotaRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu: None,
            max_pods: None,
            memory: None,
            extra: serde_json::Map::new(),
        }
    }
}
