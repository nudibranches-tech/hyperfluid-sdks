// this file is @generated
use super::{
    data_deletion_gate::DataDeletionGate, final_backup_view::FinalBackupView,
    place_resource_view::PlaceResourceView,
};

/// A Staging or Production place that stopped running, with what it left behind.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DecommissionView {
    pub backups: Vec<FinalBackupView>,

    /// What to type to confirm: `<product slug>/<environment>`.
    pub confirm_text: String,

    pub data_deleted_at: Option<chrono::DateTime<chrono::Utc>>,

    pub data_deleted_by: Option<uuid::Uuid>,

    pub decommissioned_at: chrono::DateTime<chrono::Utc>,

    pub decommissioned_by: uuid::Uuid,

    pub deletion: DataDeletionGate,

    /// The databases, buckets and secrets it keeps, detached, until "Delete data".
    pub detached: Vec<PlaceResourceView>,

    /// The release it ran when it stopped.
    pub release_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecommissionView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backups: Vec<FinalBackupView>,
        confirm_text: impl Into<String>,
        decommissioned_at: chrono::DateTime<chrono::Utc>,
        decommissioned_by: uuid::Uuid,
        deletion: DataDeletionGate,
        detached: Vec<PlaceResourceView>,
    ) -> Self {
        Self {
            backups,
            confirm_text: confirm_text.into(),
            data_deleted_at: None,
            data_deleted_by: None,
            decommissioned_at,
            decommissioned_by,
            deletion,
            detached,
            release_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DecommissionView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backups")?;
        let field_1 = fields.required("confirm_text")?;
        let field_2 = fields.optional("data_deleted_at")?;
        let field_3 = fields.optional("data_deleted_by")?;
        let field_4 = fields.required("decommissioned_at")?;
        let field_5 = fields.required("decommissioned_by")?;
        let field_6 = fields.required("deletion")?;
        let field_7 = fields.required("detached")?;
        let field_8 = fields.optional("release_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            backups: field_0,
            confirm_text: field_1,
            data_deleted_at: field_2,
            data_deleted_by: field_3,
            decommissioned_at: field_4,
            decommissioned_by: field_5,
            deletion: field_6,
            detached: field_7,
            release_id: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecommissionView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backups", &self.backups)?;
        out.put("confirm_text", &self.confirm_text)?;
        crate::models::codec::put_some(out, "data_deleted_at", &self.data_deleted_at)?;
        crate::models::codec::put_some(out, "data_deleted_by", &self.data_deleted_by)?;
        out.put("decommissioned_at", &self.decommissioned_at)?;
        out.put("decommissioned_by", &self.decommissioned_by)?;
        out.put("deletion", &self.deletion)?;
        out.put("detached", &self.detached)?;
        crate::models::codec::put_some(out, "release_id", &self.release_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecommissionView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecommissionView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
