// this file is @generated

/// Whether the volumes of an app or a workstation are backed up. At creation, omitting it
/// creates the resource without backups (with them while the `volume_backups_required` rule is
/// on); on an edit, omitting it leaves the choice unchanged.
#[derive(Clone, Debug, PartialEq)]
pub struct VolumeBackupInput {
    /// A backup target of the same environment the points go to: ready, the organization's own
    /// (not the environment's default or the platform's), with TLS verified, and on port 443 or
    /// 80 for an explicit endpoint. Omitted: the platform's placement. The whole choice is
    /// replaced on an edit, so omitting it there moves the points back to the platform.
    pub backup_target_id: Option<Option<uuid::Uuid>>,

    /// `true` backs the volumes up. `false` is refused while the organization's
    /// `volume_backups_required` security rule is on.
    pub enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackupInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool) -> Self {
        Self {
            backup_target_id: None,
            enabled,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backup_target_id`.
    #[must_use]
    pub fn backup_target_id(mut self, backup_target_id: impl Into<uuid::Uuid>) -> Self {
        self.backup_target_id = Some(Some(backup_target_id.into()));
        self
    }

    /// Sends `backup_target_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_backup_target_id(mut self) -> Self {
        self.backup_target_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for VolumeBackupInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("backup_target_id")?;
        let field_1 = fields.required("enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_target_id: field_0,
            enabled: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackupInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_target_id", &self.backup_target_id)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackupInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackupInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
