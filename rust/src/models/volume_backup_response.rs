// this file is @generated
use super::{
    volume_backup_location_kind::VolumeBackupLocationKind,
    volume_backup_point_origin::VolumeBackupPointOrigin,
    volume_backup_point_phase::VolumeBackupPointPhase,
    volume_backup_source_kind::VolumeBackupSourceKind,
};

/// One restore point.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeBackupResponse {
    /// The volume (`PersistentVolumeClaim`) it was taken from. Points of a volume deleted and
    /// re-created under the same name share it.
    pub claim_name: String,

    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Why a failed point failed, in plain words.
    pub error: Option<String>,

    /// The point is not finished yet.
    pub in_flight: bool,

    pub location_kind: Option<VolumeBackupLocationKind>,

    /// External points cannot be deleted before this time.
    pub locked_until: Option<chrono::DateTime<chrono::Utc>>,

    /// The point's name, unique in its environment.
    pub name: String,

    pub origin: VolumeBackupPointOrigin,

    pub phase: Option<VolumeBackupPointPhase>,

    /// Size of the volume a restore needs.
    pub restore_size_bytes: Option<i64>,

    /// Bytes the point holds.
    pub size_bytes: Option<i64>,

    /// When the volume was captured.
    pub snapshot_time: Option<chrono::DateTime<chrono::Utc>>,

    pub source_kind: VolumeBackupSourceKind,

    /// The app or workstation, which may no longer exist.
    pub source_name: String,

    /// A workstation's point: only its owner sees it.
    pub workspace: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackupResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        claim_name: impl Into<String>,
        in_flight: bool,
        name: impl Into<String>,
        origin: impl Into<VolumeBackupPointOrigin>,
        source_kind: impl Into<VolumeBackupSourceKind>,
        source_name: impl Into<String>,
        workspace: bool,
    ) -> Self {
        Self {
            claim_name: claim_name.into(),
            completed_at: None,
            created_at: None,
            error: None,
            in_flight,
            location_kind: None,
            locked_until: None,
            name: name.into(),
            origin: origin.into(),
            phase: None,
            restore_size_bytes: None,
            size_bytes: None,
            snapshot_time: None,
            source_kind: source_kind.into(),
            source_name: source_name.into(),
            workspace,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeBackupResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("claim_name")?;
        let field_1 = fields.optional("completed_at")?;
        let field_2 = fields.optional("created_at")?;
        let field_3 = fields.optional("error")?;
        let field_4 = fields.required("in_flight")?;
        let field_5 = fields.optional("location_kind")?;
        let field_6 = fields.optional("locked_until")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.required("origin")?;
        let field_9 = fields.optional("phase")?;
        let field_10 = fields.optional("restore_size_bytes")?;
        let field_11 = fields.optional("size_bytes")?;
        let field_12 = fields.optional("snapshot_time")?;
        let field_13 = fields.required("source_kind")?;
        let field_14 = fields.required("source_name")?;
        let field_15 = fields.required("workspace")?;
        let rest = fields.rest()?;
        Ok(Self {
            claim_name: field_0,
            completed_at: field_1,
            created_at: field_2,
            error: field_3,
            in_flight: field_4,
            location_kind: field_5,
            locked_until: field_6,
            name: field_7,
            origin: field_8,
            phase: field_9,
            restore_size_bytes: field_10,
            size_bytes: field_11,
            snapshot_time: field_12,
            source_kind: field_13,
            source_name: field_14,
            workspace: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackupResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("claim_name", &self.claim_name)?;
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("in_flight", &self.in_flight)?;
        crate::models::codec::put_some(out, "location_kind", &self.location_kind)?;
        crate::models::codec::put_some(out, "locked_until", &self.locked_until)?;
        out.put("name", &self.name)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "restore_size_bytes", &self.restore_size_bytes)?;
        crate::models::codec::put_some(out, "size_bytes", &self.size_bytes)?;
        crate::models::codec::put_some(out, "snapshot_time", &self.snapshot_time)?;
        out.put("source_kind", &self.source_kind)?;
        out.put("source_name", &self.source_name)?;
        out.put("workspace", &self.workspace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackupResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackupResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
