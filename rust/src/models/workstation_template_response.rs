// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    workstation_template_scope_dto::WorkstationTemplateScopeDto,
    workstation_tool_dto::WorkstationToolDto,
};

/// A workstation template as returned by the API.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkstationTemplateResponse {
    /// Base image the workstation pod will run on.
    #[serde(rename = "baseImage")]
    pub base_image: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(rename = "displayName")]
    pub display_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub icon: Option<String>,

    /// Language facet badge.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub language: Option<String>,

    /// Kubernetes CRD name — the stable identifier for subsequent API calls.
    pub name: String,

    #[serde(rename = "organizationId", skip_serializing_if = "Option::is_none")]
    pub organization_id: Option<uuid::Uuid>,

    #[serde(rename = "ownerUserId", skip_serializing_if = "Option::is_none")]
    pub owner_user_id: Option<String>,

    pub scope: WorkstationTemplateScopeDto,

    /// The resolved setup script that the operator runs at provisioning.
    /// `null` when neither tooling nor an explicit script is declared.
    #[serde(rename = "setupScript", skip_serializing_if = "Option::is_none")]
    pub setup_script: Option<String>,

    /// Declared tooling list.
    pub tooling: Vec<WorkstationToolDto>,

    /// Semver string.
    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationTemplateResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_image: impl Into<String>,
        display_name: impl Into<String>,
        name: impl Into<String>,
        scope: WorkstationTemplateScopeDto,
        tooling: Vec<WorkstationToolDto>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            base_image: base_image.into(),
            description: None,
            display_name: display_name.into(),
            icon: None,
            language: None,
            name: name.into(),
            organization_id: None,
            owner_user_id: None,
            scope,
            setup_script: None,
            tooling,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}
