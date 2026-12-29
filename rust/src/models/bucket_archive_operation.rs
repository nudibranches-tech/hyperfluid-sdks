// this file is @generated
use super::{
    archive_file_type::ArchiveFileType, archive_operation_status::ArchiveOperationStatus,
    archive_operation_type::ArchiveOperationType, archive_selection::ArchiveSelection,
    bucket_transfer::BucketTransfer, deduping_strategy::DedupingStrategy,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketArchiveOperation {
    /// The bucket the operation acts on: export source / import target.
    pub bucket_name: String,

    /// The source bytes the running attempt has read.
    pub bytes_done: i64,

    /// The source bytes the running attempt will read, once its listing is done.
    pub bytes_total: Option<i64>,

    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub deduping_strategy: Option<DedupingStrategy>,

    /// The staging bucket holding the archive object: export destination / import source.
    /// For a copy or a move, the bucket the objects are written into.
    pub destination_bucket_name: String,

    /// Whether the archive object lives in the environment's transit bucket.
    pub destination_is_transit: bool,

    /// Stable machine-readable failure code, for clients to translate. On a
    /// `completed` export it is a warning about the archive, which can be
    /// downloaded: files were deleted meanwhile and are not in it, or it is
    /// too large to be imported back. On a `completed` move, originals were
    /// not deleted; on a `completed` copy or move, selected objects were
    /// deleted before they were copied.
    pub error_code: Option<String>,

    pub error_message: Option<String>,

    /// When a transit export's download window closes.
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The name of the archive file; `copy` or `move` for a copy or a move,
    /// which has none
    pub file_name: String,

    /// The path of the archive file
    pub file_path: Option<String>,

    /// The size of the archive file
    pub file_size: Option<i64>,

    pub file_type: ArchiveFileType,

    /// The Harbor owning both the operated bucket and the staging bucket.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// The objects the running attempt has written.
    pub objects_done: i64,

    /// The objects the running attempt will write, once its listing is done.
    pub objects_total: Option<i64>,

    pub operation_type: ArchiveOperationType,

    pub organization_id: uuid::Uuid,

    /// If the operation is an import, the prefix to add to all files when extracting the archive
    /// If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)
    pub prefix: Option<String>,

    pub selection: Option<ArchiveSelection>,

    pub status: ArchiveOperationStatus,

    /// Whether to strip the prefix from file paths when creating the archive (export only)
    pub strip_prefix: bool,

    pub transfer: Option<BucketTransfer>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketArchiveOperation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        bytes_done: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        destination_bucket_name: impl Into<String>,
        destination_is_transit: bool,
        file_name: impl Into<String>,
        file_type: impl Into<ArchiveFileType>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        objects_done: i64,
        operation_type: impl Into<ArchiveOperationType>,
        organization_id: uuid::Uuid,
        status: impl Into<ArchiveOperationStatus>,
        strip_prefix: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            bytes_done,
            bytes_total: None,
            completed_at: None,
            created_at,
            deduping_strategy: None,
            destination_bucket_name: destination_bucket_name.into(),
            destination_is_transit,
            error_code: None,
            error_message: None,
            expires_at: None,
            file_name: file_name.into(),
            file_path: None,
            file_size: None,
            file_type: file_type.into(),
            harbor_id,
            id,
            objects_done,
            objects_total: None,
            operation_type: operation_type.into(),
            organization_id,
            prefix: None,
            selection: None,
            status: status.into(),
            strip_prefix,
            transfer: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketArchiveOperation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("bytes_done")?;
        let field_2 = fields.optional("bytes_total")?;
        let field_3 = fields.optional("completed_at")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.optional("deduping_strategy")?;
        let field_6 = fields.required("destination_bucket_name")?;
        let field_7 = fields.required("destination_is_transit")?;
        let field_8 = fields.optional("error_code")?;
        let field_9 = fields.optional("error_message")?;
        let field_10 = fields.optional("expires_at")?;
        let field_11 = fields.required("file_name")?;
        let field_12 = fields.optional("file_path")?;
        let field_13 = fields.optional("file_size")?;
        let field_14 = fields.required("file_type")?;
        let field_15 = fields.required("harbor_id")?;
        let field_16 = fields.required("id")?;
        let field_17 = fields.required("objects_done")?;
        let field_18 = fields.optional("objects_total")?;
        let field_19 = fields.required("operation_type")?;
        let field_20 = fields.required("organization_id")?;
        let field_21 = fields.optional("prefix")?;
        let field_22 = fields.optional("selection")?;
        let field_23 = fields.required("status")?;
        let field_24 = fields.required("strip_prefix")?;
        let field_25 = fields.optional("transfer")?;
        let field_26 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            bytes_done: field_1,
            bytes_total: field_2,
            completed_at: field_3,
            created_at: field_4,
            deduping_strategy: field_5,
            destination_bucket_name: field_6,
            destination_is_transit: field_7,
            error_code: field_8,
            error_message: field_9,
            expires_at: field_10,
            file_name: field_11,
            file_path: field_12,
            file_size: field_13,
            file_type: field_14,
            harbor_id: field_15,
            id: field_16,
            objects_done: field_17,
            objects_total: field_18,
            operation_type: field_19,
            organization_id: field_20,
            prefix: field_21,
            selection: field_22,
            status: field_23,
            strip_prefix: field_24,
            transfer: field_25,
            updated_at: field_26,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketArchiveOperation {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("bytes_done", &self.bytes_done)?;
        crate::models::codec::put_some(out, "bytes_total", &self.bytes_total)?;
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "deduping_strategy", &self.deduping_strategy)?;
        out.put("destination_bucket_name", &self.destination_bucket_name)?;
        out.put("destination_is_transit", &self.destination_is_transit)?;
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        crate::models::codec::put_some(out, "error_message", &self.error_message)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("file_name", &self.file_name)?;
        crate::models::codec::put_some(out, "file_path", &self.file_path)?;
        crate::models::codec::put_some(out, "file_size", &self.file_size)?;
        out.put("file_type", &self.file_type)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("objects_done", &self.objects_done)?;
        crate::models::codec::put_some(out, "objects_total", &self.objects_total)?;
        out.put("operation_type", &self.operation_type)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::put_some(out, "selection", &self.selection)?;
        out.put("status", &self.status)?;
        out.put("strip_prefix", &self.strip_prefix)?;
        crate::models::codec::put_some(out, "transfer", &self.transfer)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketArchiveOperation {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketArchiveOperation {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
