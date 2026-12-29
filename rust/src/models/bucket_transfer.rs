// this file is @generated
use super::transfer_conflict::TransferConflict;

/// The part of an operation only a copy or a move has.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketTransfer {
    /// The folder of the destination bucket the objects are written under:
    /// `""` or a value ending in `/`.
    pub destination_prefix: String,

    /// The verified copies that exist at the destination, once the operation
    /// ended, failed or not.
    pub objects_copied: i64,

    /// The objects left alone because one exists at the destination.
    pub objects_skipped: i64,

    /// The objects a copy or a move wrote without the storage ever confirming it: their
    /// copies may disappear, and count in no other field. The originals were
    /// kept, and are to be copied or moved again.
    pub objects_unconfirmed: i64,

    pub on_conflict: TransferConflict,

    /// The originals a move deleted.
    pub sources_deleted: i64,

    /// The originals a move could not delete, or kept because they or their
    /// copy changed since. Their copies were verified, and count in
    /// `objects_copied`.
    pub sources_kept: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketTransfer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination_prefix: impl Into<String>,
        objects_copied: i64,
        objects_skipped: i64,
        objects_unconfirmed: i64,
        on_conflict: impl Into<TransferConflict>,
        sources_deleted: i64,
        sources_kept: i64,
    ) -> Self {
        Self {
            destination_prefix: destination_prefix.into(),
            objects_copied,
            objects_skipped,
            objects_unconfirmed,
            on_conflict: on_conflict.into(),
            sources_deleted,
            sources_kept,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketTransfer {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination_prefix")?;
        let field_1 = fields.required("objects_copied")?;
        let field_2 = fields.required("objects_skipped")?;
        let field_3 = fields.required("objects_unconfirmed")?;
        let field_4 = fields.required("on_conflict")?;
        let field_5 = fields.required("sources_deleted")?;
        let field_6 = fields.required("sources_kept")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination_prefix: field_0,
            objects_copied: field_1,
            objects_skipped: field_2,
            objects_unconfirmed: field_3,
            on_conflict: field_4,
            sources_deleted: field_5,
            sources_kept: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketTransfer {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination_prefix", &self.destination_prefix)?;
        out.put("objects_copied", &self.objects_copied)?;
        out.put("objects_skipped", &self.objects_skipped)?;
        out.put("objects_unconfirmed", &self.objects_unconfirmed)?;
        out.put("on_conflict", &self.on_conflict)?;
        out.put("sources_deleted", &self.sources_deleted)?;
        out.put("sources_kept", &self.sources_kept)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketTransfer {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketTransfer {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
