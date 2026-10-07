// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    dev_workstation_status_response::DevWorkstationStatusResponse,
    workstation_repository_response::WorkstationRepositoryResponse,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// Inference provider from the live CR (`sapience` | `openrouter` |
    /// `claude`). Populated on the detail GET only (the CR read is per-resource);
    /// `null` in list responses. Drives provider-dependent UI such as the
    /// Agents tab surface (opencode chat vs Claude Code terminals).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub inference_provider: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub owner_user_id: String,

    /// Dev-server ports this workstation *declares* for preview
    /// (`spec.preview.ports`; empty by default — nothing is declared unless a
    /// template pins it). It is the picker's fallback while the live call is in
    /// flight, not the allowed set: the live set — declared plus whatever is
    /// actually listening — comes from `GET /api/dev/workstations/{id}/ports`.
    pub preview_ports: Vec<i32>,

    pub repo_ref: String,

    /// Primary repository. Kept as a flat field for existing clients; it is
    /// always `repositories[0]`.
    pub repo_url: String,

    /// Every repository the workstation clones, primary first.
    pub repositories: Vec<WorkstationRepositoryResponse>,

    /// Secret reference used to browse repositories with the workstation's
    /// SCM credential. The credential value is never exposed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scm_secret_id: Option<uuid::Uuid>,

    pub status: DevWorkstationStatusResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        owner_user_id: impl Into<String>,
        preview_ports: Vec<i32>,
        repo_ref: impl Into<String>,
        repo_url: impl Into<String>,
        repositories: Vec<WorkstationRepositoryResponse>,
        status: DevWorkstationStatusResponse,
    ) -> Self {
        Self {
            created_at,
            harbor_id,
            id,
            inference_provider: None,
            name: name.into(),
            organization_id,
            owner_user_id: owner_user_id.into(),
            preview_ports,
            repo_ref: repo_ref.into(),
            repo_url: repo_url.into(),
            repositories,
            scm_secret_id: None,
            status,
            extra: serde_json::Map::new(),
        }
    }
}
