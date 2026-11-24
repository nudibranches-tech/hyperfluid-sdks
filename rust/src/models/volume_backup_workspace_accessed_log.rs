// this file is @generated

/// Audit payload for a use of `volume_backup:manage_workspaces`. The actor is the enclosing
/// request's `oauth_id`; the owners are the workstation owners whose points were reached.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeBackupWorkspaceAccessedLog {
    /// `list`, `read` or `create`.
    pub action: String,

    /// The restore points read or created, when the request named them.
    pub backups: Option<Vec<String>>,

    pub harbor_id: uuid::Uuid,

    pub owner_user_ids: Vec<uuid::Uuid>,

    /// The workstations whose points were reached.
    pub workstations: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackupWorkspaceAccessedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        harbor_id: uuid::Uuid,
        owner_user_ids: Vec<uuid::Uuid>,
        workstations: Vec<String>,
    ) -> Self {
        Self {
            action: action.into(),
            backups: None,
            harbor_id,
            owner_user_ids,
            workstations,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeBackupWorkspaceAccessedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("backups")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("owner_user_ids")?;
        let field_4 = fields.required("workstations")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            backups: field_1,
            harbor_id: field_2,
            owner_user_ids: field_3,
            workstations: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackupWorkspaceAccessedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "backups", &self.backups)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("owner_user_ids", &self.owner_user_ids)?;
        out.put("workstations", &self.workstations)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackupWorkspaceAccessedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackupWorkspaceAccessedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
