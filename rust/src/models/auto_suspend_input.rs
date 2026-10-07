// this file is @generated
use serde::{Deserialize, Serialize};

/// Idle auto-suspend policy.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct AutoSuspendInput {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub idle_minutes: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AutoSuspendInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            enabled: None,
            idle_minutes: None,
            extra: serde_json::Map::new(),
        }
    }
}
