// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    workstation_template_scope_dto::WorkstationTemplateScopeDto,
    workstation_tool_dto::WorkstationToolDto,
};

/// Request body for creating a workstation template.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateWorkstationTemplateRequest {
    /// Fully-qualified base image reference. Must be on the vetted-base
    /// allow-list (`DEV_WORKSTATION_VETTED_BASE_IMAGES` env, plus the platform
    /// default the Helm chart derives from `global.registry`).
    #[serde(rename = "baseImage")]
    pub base_image: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Human-facing catalog name.
    #[serde(rename = "displayName")]
    pub display_name: String,

    /// URL of the icon shown on the catalog card.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub icon: Option<String>,

    /// Facet badge for catalog filtering (e.g. `"python"`, `"rust"`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub language: Option<String>,

    /// Desired CRD name (ASCII, slugified by the server). When absent, the
    /// server generates a name from `displayName`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Organization the template is created in. Required for `org` and `user`
    /// scopes.
    #[serde(rename = "organizationId")]
    pub organization_id: uuid::Uuid,

    pub scope: WorkstationTemplateScopeDto,

    /// Raw, idempotent bash setup script. When non-empty, takes precedence over
    /// the `tooling`-generated script.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub script: Option<String>,

    /// High-level tool declarations. Resolved into a setup script by the server
    /// when `script` is absent or empty.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tooling: Option<Vec<WorkstationToolDto>>,

    /// Semver string (e.g. `"1.0.0"`).
    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateWorkstationTemplateRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_image: impl Into<String>,
        display_name: impl Into<String>,
        organization_id: uuid::Uuid,
        scope: WorkstationTemplateScopeDto,
        version: impl Into<String>,
    ) -> Self {
        Self {
            base_image: base_image.into(),
            description: None,
            display_name: display_name.into(),
            icon: None,
            language: None,
            name: None,
            organization_id,
            scope,
            script: None,
            tooling: None,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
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

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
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
}
