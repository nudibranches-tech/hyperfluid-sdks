// this file is @generated
use super::bucket_transfer_result::BucketTransferResult;

/// A copy or a move of selected objects. It counts them, and never lists their keys.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketTransferLog {
    /// The principal behind the operation as `<kind>:<console id>`, as
    /// `ArchiveTransferLog.actor`.
    pub actor: String,

    /// The bucket the objects are read from.
    pub bucket_name: String,

    pub destination_bucket_name: String,

    /// The folder they are written under; `""` for the root of the bucket.
    pub destination_prefix: String,

    /// The objects and folders the principal selected.
    pub entry_count: i64,

    /// Why it failed, or what a completed one left undone.
    pub error_code: Option<String>,

    pub harbor_id: uuid::Uuid,

    /// The counts below are set once the operation ended.
    pub objects_copied: Option<i64>,

    pub objects_skipped: Option<i64>,

    /// The objects a copy or a move wrote without the storage confirming it. Their
    /// originals were kept, and they count in none of the above.
    pub objects_unconfirmed: Option<i64>,

    /// `fail`, `skip` or `overwrite`.
    pub on_conflict: String,

    pub operation_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub result: BucketTransferResult,

    pub sources_deleted: Option<i64>,

    pub sources_kept: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketTransferLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: impl Into<String>,
        bucket_name: impl Into<String>,
        destination_bucket_name: impl Into<String>,
        destination_prefix: impl Into<String>,
        entry_count: i64,
        harbor_id: uuid::Uuid,
        on_conflict: impl Into<String>,
        operation_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        result: impl Into<BucketTransferResult>,
    ) -> Self {
        Self {
            actor: actor.into(),
            bucket_name: bucket_name.into(),
            destination_bucket_name: destination_bucket_name.into(),
            destination_prefix: destination_prefix.into(),
            entry_count,
            error_code: None,
            harbor_id,
            objects_copied: None,
            objects_skipped: None,
            objects_unconfirmed: None,
            on_conflict: on_conflict.into(),
            operation_id,
            organization_id,
            result: result.into(),
            sources_deleted: None,
            sources_kept: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketTransferLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("bucket_name")?;
        let field_2 = fields.required("destination_bucket_name")?;
        let field_3 = fields.required("destination_prefix")?;
        let field_4 = fields.required("entry_count")?;
        let field_5 = fields.optional("error_code")?;
        let field_6 = fields.required("harbor_id")?;
        let field_7 = fields.optional("objects_copied")?;
        let field_8 = fields.optional("objects_skipped")?;
        let field_9 = fields.optional("objects_unconfirmed")?;
        let field_10 = fields.required("on_conflict")?;
        let field_11 = fields.required("operation_id")?;
        let field_12 = fields.required("organization_id")?;
        let field_13 = fields.required("result")?;
        let field_14 = fields.optional("sources_deleted")?;
        let field_15 = fields.optional("sources_kept")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            bucket_name: field_1,
            destination_bucket_name: field_2,
            destination_prefix: field_3,
            entry_count: field_4,
            error_code: field_5,
            harbor_id: field_6,
            objects_copied: field_7,
            objects_skipped: field_8,
            objects_unconfirmed: field_9,
            on_conflict: field_10,
            operation_id: field_11,
            organization_id: field_12,
            result: field_13,
            sources_deleted: field_14,
            sources_kept: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketTransferLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("bucket_name", &self.bucket_name)?;
        out.put("destination_bucket_name", &self.destination_bucket_name)?;
        out.put("destination_prefix", &self.destination_prefix)?;
        out.put("entry_count", &self.entry_count)?;
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "objects_copied", &self.objects_copied)?;
        crate::models::codec::put_some(out, "objects_skipped", &self.objects_skipped)?;
        crate::models::codec::put_some(out, "objects_unconfirmed", &self.objects_unconfirmed)?;
        out.put("on_conflict", &self.on_conflict)?;
        out.put("operation_id", &self.operation_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("result", &self.result)?;
        crate::models::codec::put_some(out, "sources_deleted", &self.sources_deleted)?;
        crate::models::codec::put_some(out, "sources_kept", &self.sources_kept)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketTransferLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketTransferLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
