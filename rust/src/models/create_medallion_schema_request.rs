// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateMedallionSchemaRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cdc_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tier: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateMedallionSchemaRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            cdc_enabled: None,
            description: None,
            name: name.into(),
            tier: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cdc_enabled`.
    #[must_use]
    pub fn cdc_enabled(mut self, cdc_enabled: impl Into<bool>) -> Self {
        self.cdc_enabled = Some(cdc_enabled.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `tier`.
    #[must_use]
    pub fn tier(mut self, tier: impl Into<String>) -> Self {
        self.tier = Some(tier.into());
        self
    }
}
