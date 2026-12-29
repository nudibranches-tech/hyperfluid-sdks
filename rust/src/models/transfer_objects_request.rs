// this file is @generated
use super::{
    archive_selection::ArchiveSelection, transfer_conflict::TransferConflict,
    transfer_operation::TransferOperation,
};

#[derive(Clone, Debug, PartialEq)]
pub struct TransferObjectsRequest {
    /// A bucket of the same environment and storage zone; may be the same
    /// bucket.
    pub destination_bucket_name: String,

    /// The folder the objects are written under: empty (the bucket's root) or
    /// ending in `/`.
    pub destination_prefix: Option<String>,

    pub on_conflict: Option<TransferConflict>,

    pub operation: TransferOperation,

    pub selection: ArchiveSelection,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TransferObjectsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination_bucket_name: impl Into<String>,
        operation: impl Into<TransferOperation>,
        selection: ArchiveSelection,
    ) -> Self {
        Self {
            destination_bucket_name: destination_bucket_name.into(),
            destination_prefix: None,
            on_conflict: None,
            operation: operation.into(),
            selection,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(destination_prefix.into());
        self
    }

    /// Sets `on_conflict`.
    #[must_use]
    pub fn on_conflict(mut self, on_conflict: impl Into<TransferConflict>) -> Self {
        self.on_conflict = Some(on_conflict.into());
        self
    }
}

impl crate::models::codec::Decode for TransferObjectsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination_bucket_name")?;
        let field_1 = fields.optional("destination_prefix")?;
        let field_2 = fields.optional("on_conflict")?;
        let field_3 = fields.required("operation")?;
        let field_4 = fields.required("selection")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination_bucket_name: field_0,
            destination_prefix: field_1,
            on_conflict: field_2,
            operation: field_3,
            selection: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TransferObjectsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination_bucket_name", &self.destination_bucket_name)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
        crate::models::codec::put_some(out, "on_conflict", &self.on_conflict)?;
        out.put("operation", &self.operation)?;
        out.put("selection", &self.selection)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TransferObjectsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TransferObjectsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
