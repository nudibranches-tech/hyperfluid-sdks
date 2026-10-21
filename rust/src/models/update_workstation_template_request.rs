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

    /// Sets `base_image`.
    #[must_use]
    pub fn base_image(mut self, base_image: impl Into<String>) -> Self {
        self.base_image = Some(base_image.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(display_name.into());
        self
    }

    /// Sets `icon`.
    #[must_use]
    pub fn icon(mut self, icon: impl Into<String>) -> Self {
        self.icon = Some(icon.into());
        self
    }

    /// Sets `language`.
    #[must_use]
    pub fn language(mut self, language: impl Into<String>) -> Self {
        self.language = Some(language.into());
        self
    }

    /// Sets `script`.
    #[must_use]
    pub fn script(mut self, script: impl Into<String>) -> Self {
        self.script = Some(script.into());
        self
    }

    /// Sets `tooling`.
    #[must_use]
    pub fn tooling(mut self, tooling: impl Into<Vec<WorkstationToolDto>>) -> Self {
        self.tooling = Some(tooling.into());
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(version.into());
        self
    }
}
