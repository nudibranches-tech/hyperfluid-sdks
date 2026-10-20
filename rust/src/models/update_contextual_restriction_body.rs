// this file is @generated
use serde::{Deserialize, Serialize};

/// Request to update a contextual restriction.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateContextualRestrictionBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_selector: Option<serde_json::Value>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub priority: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub user_requirement: Option<serde_json::Value>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateContextualRestrictionBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            data_selector: None,
            description: None,
            enabled: None,
            name: None,
            priority: None,
            user_requirement: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `data_selector`.
    #[must_use]
    pub fn data_selector(mut self, data_selector: impl Into<serde_json::Value>) -> Self {
        self.data_selector = Some(data_selector.into());
        self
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

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }

    /// Sets `priority`.
    #[must_use]
    pub fn priority(mut self, priority: impl Into<i32>) -> Self {
        self.priority = Some(priority.into());
        self
    }

    /// Sets `user_requirement`.
    #[must_use]
    pub fn user_requirement(mut self, user_requirement: impl Into<serde_json::Value>) -> Self {
        self.user_requirement = Some(user_requirement.into());
        self
    }
}
