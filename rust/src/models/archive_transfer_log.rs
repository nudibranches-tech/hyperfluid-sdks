// this file is @generated
use super::archive_transfer_action::ArchiveTransferAction;

/// An archive transfer of a bucket. It never carries an object key.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchiveTransferLog {
    pub action: ArchiveTransferAction,

    /// The principal behind the transfer as `<kind>:<console id>`
    /// (`user:<uuid>`, `service_account:<uuid>`), as `VolumeLifecycleLog.actor`.
    pub actor: String,

    /// The bucket the transfer exports from or imports into.
    pub bucket_name: String,

    /// Whether the archive object lives in the environment's transit bucket.
    pub destination_is_transit: bool,

    /// The number of entries the transfer names, when it names them (a
    /// selection); absent for a prefix or a whole bucket.
    pub entry_count: Option<i64>,

    pub harbor_id: uuid::Uuid,

    pub operation_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveTransferLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<ArchiveTransferAction>,
        actor: impl Into<String>,
        bucket_name: impl Into<String>,
        destination_is_transit: bool,
        harbor_id: uuid::Uuid,
        operation_id: uuid::Uuid,
        organization_id: uuid::Uuid,
    ) -> Self {
        Self {
            action: action.into(),
            actor: actor.into(),
            bucket_name: bucket_name.into(),
            destination_is_transit,
            entry_count: None,
            harbor_id,
            operation_id,
            organization_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchiveTransferLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.required("bucket_name")?;
        let field_3 = fields.required("destination_is_transit")?;
        let field_4 = fields.optional("entry_count")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("operation_id")?;
        let field_7 = fields.required("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor: field_1,
            bucket_name: field_2,
            destination_is_transit: field_3,
            entry_count: field_4,
            harbor_id: field_5,
            operation_id: field_6,
            organization_id: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchiveTransferLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("actor", &self.actor)?;
        out.put("bucket_name", &self.bucket_name)?;
        out.put("destination_is_transit", &self.destination_is_transit)?;
        crate::models::codec::put_some(out, "entry_count", &self.entry_count)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("operation_id", &self.operation_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchiveTransferLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchiveTransferLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
