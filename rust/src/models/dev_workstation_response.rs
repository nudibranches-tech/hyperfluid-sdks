// this file is @generated
use super::{
    dev_workstation_status_response::DevWorkstationStatusResponse,
    workstation_repository_response::WorkstationRepositoryResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// Inference provider from the live CR (`sapience` | `openrouter` |
    /// `claude`). Populated on the detail GET only (the CR read is per-resource);
    /// `null` in list responses. Drives provider-dependent UI such as the
    /// Agents tab surface (opencode chat vs Claude Code terminals).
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
    pub scm_secret_id: Option<uuid::Uuid>,

    pub status: DevWorkstationStatusResponse,

    /// Whether the workspace is backed up (ADR-0063 D2), from the live CR. Populated on the
    /// detail GET and the PATCH only; `null` in list responses.
    pub volume_backup_enabled: Option<bool>,

    /// The backup target (its name) the workspace points go to, `null` for the platform's
    /// placement. Populated like `volume_backup_enabled`.
    pub volume_backup_target: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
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
            volume_backup_enabled: None,
            volume_backup_target: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.optional("inference_provider")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("organization_id")?;
        let field_6 = fields.required("owner_user_id")?;
        let field_7 = fields.required("preview_ports")?;
        let field_8 = fields.required("repo_ref")?;
        let field_9 = fields.required("repo_url")?;
        let field_10 = fields.required("repositories")?;
        let field_11 = fields.optional("scm_secret_id")?;
        let field_12 = fields.required("status")?;
        let field_13 = fields.optional("volume_backup_enabled")?;
        let field_14 = fields.optional("volume_backup_target")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            harbor_id: field_1,
            id: field_2,
            inference_provider: field_3,
            name: field_4,
            organization_id: field_5,
            owner_user_id: field_6,
            preview_ports: field_7,
            repo_ref: field_8,
            repo_url: field_9,
            repositories: field_10,
            scm_secret_id: field_11,
            status: field_12,
            volume_backup_enabled: field_13,
            volume_backup_target: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "inference_provider", &self.inference_provider)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("owner_user_id", &self.owner_user_id)?;
        out.put("preview_ports", &self.preview_ports)?;
        out.put("repo_ref", &self.repo_ref)?;
        out.put("repo_url", &self.repo_url)?;
        out.put("repositories", &self.repositories)?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "volume_backup_enabled", &self.volume_backup_enabled)?;
        crate::models::codec::put_some(out, "volume_backup_target", &self.volume_backup_target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
