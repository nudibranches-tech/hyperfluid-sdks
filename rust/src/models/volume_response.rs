// this file is @generated
use super::{
    effective_volume_backend::EffectiveVolumeBackend, hf_volume_phase::HfVolumePhase,
    volume_attachment_dto::VolumeAttachmentDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeResponse {
    pub attachment: Option<VolumeAttachmentDto>,

    /// Usable capacity of the claim in bytes, once the claim is bound.
    pub capacity_bytes: Option<i64>,

    /// The conditions the operator last reported.
    pub conditions: serde_json::Value,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    /// Whether the volume's storage class can grow a bound claim. Absent
    /// until the operator has found out.
    pub expandable: Option<bool>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub phase: HfVolumePhase,

    /// The size the volume was created or last grown to, in GiB.
    pub size_gib: i32,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Whether the volume is backed up (`spec.volumeBackup`). Set by the single-volume read
    /// and the patch only; `null` in lists or when the resource could not be read.
    pub volume_backup_enabled: Option<bool>,

    /// The backup target (its name) the volume's points go to, `null` for the platform's.
    pub volume_backup_target: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        conditions: serde_json::Value,
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        phase: impl Into<HfVolumePhase>,
        size_gib: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            attachment: None,
            capacity_bytes: None,
            conditions,
            created_at,
            description: None,
            effective_volume_backend: None,
            expandable: None,
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            phase: phase.into(),
            size_gib,
            updated_at,
            volume_backup_enabled: None,
            volume_backup_target: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("attachment")?;
        let field_1 = fields.optional("capacity_bytes")?;
        let field_2 = fields.required("conditions")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.optional("description")?;
        let field_5 = fields.optional("effective_volume_backend")?;
        let field_6 = fields.optional("expandable")?;
        let field_7 = fields.required("harbor_id")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("name")?;
        let field_10 = fields.required("organization_id")?;
        let field_11 = fields.required("phase")?;
        let field_12 = fields.required("size_gib")?;
        let field_13 = fields.required("updated_at")?;
        let field_14 = fields.optional("volume_backup_enabled")?;
        let field_15 = fields.optional("volume_backup_target")?;
        let rest = fields.rest()?;
        Ok(Self {
            attachment: field_0,
            capacity_bytes: field_1,
            conditions: field_2,
            created_at: field_3,
            description: field_4,
            effective_volume_backend: field_5,
            expandable: field_6,
            harbor_id: field_7,
            id: field_8,
            name: field_9,
            organization_id: field_10,
            phase: field_11,
            size_gib: field_12,
            updated_at: field_13,
            volume_backup_enabled: field_14,
            volume_backup_target: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "attachment", &self.attachment)?;
        crate::models::codec::put_some(out, "capacity_bytes", &self.capacity_bytes)?;
        out.put("conditions", &self.conditions)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        crate::models::codec::put_some(out, "expandable", &self.expandable)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("phase", &self.phase)?;
        out.put("size_gib", &self.size_gib)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "volume_backup_enabled", &self.volume_backup_enabled)?;
        crate::models::codec::put_some(out, "volume_backup_target", &self.volume_backup_target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
