// this file is @generated
use serde::{Deserialize, Serialize};

/// Request to create a contextual restriction.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateContextualRestrictionBody {
    pub data_selector: serde_json::Value,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub priority: Option<i32>,

    pub user_requirement: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateContextualRestrictionBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_selector: serde_json::Value,
        name: impl Into<String>,
        user_requirement: serde_json::Value,
    ) -> Self {
        Self {
            data_selector,
            description: None,
            enabled: None,
            name: name.into(),
            priority: None,
            user_requirement,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `priority`.
    #[must_use]
    pub fn priority(mut self, priority: impl Into<i32>) -> Self {
        self.priority = Some(priority.into());
        self
    }
}
