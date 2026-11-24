// this file is @generated
use super::{
    volume_backup_source_kind::VolumeBackupSourceKind, volume_restore_mode::VolumeRestoreMode,
    volume_restore_phase::VolumeRestorePhase,
};

/// One restore.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeRestoreResponse {
    /// The restore point it brings back.
    pub backup_name: String,

    /// The volume (`PersistentVolumeClaim`) it creates or replaces.
    pub claim_name: String,

    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub consumer_kind: VolumeBackupSourceKind,

    pub consumer_name: String,

    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The forge: its database, brought back with the volume.
    pub database_name: Option<String>,

    /// The forge: the instant the volume and the database come back to.
    pub database_target: Option<chrono::DateTime<chrono::Utc>>,

    /// Why a failed restore failed, in plain words.
    pub error: Option<String>,

    /// The restore failed after the old volume was deleted: the volume stays held, and
    /// `DELETE /volume-restores/{name}` releases it to start with an empty volume.
    pub hold_retained: bool,

    /// The restore is not finished yet.
    pub in_flight: bool,

    pub mode: VolumeRestoreMode,

    /// The restore's name, unique in its environment.
    pub name: String,

    pub phase: Option<VolumeRestorePhase>,

    /// The point taken of the volume before an `InPlace` restore replaced it.
    pub safety_backup_name: Option<String>,

    /// The forge: what the check found when it did not pass.
    pub verification: Option<String>,

    /// The forge: whether `forgejo doctor` and `git fsck` passed; `null` until checked.
    pub verified: Option<bool>,

    /// A workstation's restore: only the user who asked sees it.
    pub workspace: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeRestoreResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backup_name: impl Into<String>,
        claim_name: impl Into<String>,
        consumer_kind: impl Into<VolumeBackupSourceKind>,
        consumer_name: impl Into<String>,
        hold_retained: bool,
        in_flight: bool,
        mode: impl Into<VolumeRestoreMode>,
        name: impl Into<String>,
        workspace: bool,
    ) -> Self {
        Self {
            backup_name: backup_name.into(),
            claim_name: claim_name.into(),
            completed_at: None,
            consumer_kind: consumer_kind.into(),
            consumer_name: consumer_name.into(),
            created_at: None,
            database_name: None,
            database_target: None,
            error: None,
            hold_retained,
            in_flight,
            mode: mode.into(),
            name: name.into(),
            phase: None,
            safety_backup_name: None,
            verification: None,
            verified: None,
            workspace,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeRestoreResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backup_name")?;
        let field_1 = fields.required("claim_name")?;
        let field_2 = fields.optional("completed_at")?;
        let field_3 = fields.required("consumer_kind")?;
        let field_4 = fields.required("consumer_name")?;
        let field_5 = fields.optional("created_at")?;
        let field_6 = fields.optional("database_name")?;
        let field_7 = fields.optional("database_target")?;
        let field_8 = fields.optional("error")?;
        let field_9 = fields.required("hold_retained")?;
        let field_10 = fields.required("in_flight")?;
        let field_11 = fields.required("mode")?;
        let field_12 = fields.required("name")?;
        let field_13 = fields.optional("phase")?;
        let field_14 = fields.optional("safety_backup_name")?;
        let field_15 = fields.optional("verification")?;
        let field_16 = fields.optional("verified")?;
        let field_17 = fields.required("workspace")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_name: field_0,
            claim_name: field_1,
            completed_at: field_2,
            consumer_kind: field_3,
            consumer_name: field_4,
            created_at: field_5,
            database_name: field_6,
            database_target: field_7,
            error: field_8,
            hold_retained: field_9,
            in_flight: field_10,
            mode: field_11,
            name: field_12,
            phase: field_13,
            safety_backup_name: field_14,
            verification: field_15,
            verified: field_16,
            workspace: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeRestoreResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backup_name", &self.backup_name)?;
        out.put("claim_name", &self.claim_name)?;
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        out.put("consumer_kind", &self.consumer_kind)?;
        out.put("consumer_name", &self.consumer_name)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "database_name", &self.database_name)?;
        crate::models::codec::put_some(out, "database_target", &self.database_target)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("hold_retained", &self.hold_retained)?;
        out.put("in_flight", &self.in_flight)?;
        out.put("mode", &self.mode)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "safety_backup_name", &self.safety_backup_name)?;
        crate::models::codec::put_some(out, "verification", &self.verification)?;
        crate::models::codec::put_some(out, "verified", &self.verified)?;
        out.put("workspace", &self.workspace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeRestoreResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeRestoreResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
