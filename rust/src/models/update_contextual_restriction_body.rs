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
}
