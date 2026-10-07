// this file is @generated
use serde::{Deserialize, Serialize};

use super::workstation_tool_dto::WorkstationToolDto;

/// Request body for updating an existing workstation template.
/// All fields are optional: absent fields leave the existing value unchanged.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateWorkstationTemplateRequest {
    #[serde(rename = "baseImage", skip_serializing_if = "Option::is_none")]
    pub base_image: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(rename = "displayName", skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub icon: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub language: Option<String>,

    /// Send an empty string `""` to clear the explicit script and fall back to
    /// the tooling-generated one. Absent = do not change the script.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub script: Option<String>,

    /// Replaces the tooling list. When provided (with no `script`), triggers
    /// script regeneration from the new tooling.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tooling: Option<Vec<WorkstationToolDto>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateWorkstationTemplateRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            base_image: None,
            description: None,
            display_name: None,
            icon: None,
            language: None,
            script: None,
            tooling: None,
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}
