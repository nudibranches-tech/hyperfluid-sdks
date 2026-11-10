// this file is @generated
use super::{
    archive_file_type::ArchiveFileType, archive_operation_status::ArchiveOperationStatus,
    archive_operation_type::ArchiveOperationType, deduping_strategy::DedupingStrategy,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketArchiveOperation {
    /// The bucket the operation acts on: export source / import target.
    pub bucket_name: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub deduping_strategy: Option<DedupingStrategy>,

    /// The staging bucket holding the archive object: export destination / import source.
    pub destination_bucket_name: String,

    pub error_message: Option<String>,

    /// The name of the archive file
    pub file_name: String,

    /// The path of the archive file
    pub file_path: Option<String>,

    /// The size of the archive file
    pub file_size: Option<i64>,

    pub file_type: ArchiveFileType,

    /// The Harbor owning both the operated bucket and the staging bucket.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub operation_type: ArchiveOperationType,

    pub organization_id: uuid::Uuid,

    /// If the operation is an import, the prefix to add to all files when extracting the archive
    /// If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)
    pub prefix: Option<String>,

    pub status: ArchiveOperationStatus,

    /// Whether to strip the prefix from file paths when creating the archive (export only)
    pub strip_prefix: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketArchiveOperation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        destination_bucket_name: impl Into<String>,
        file_name: impl Into<String>,
        file_type: impl Into<ArchiveFileType>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        operation_type: impl Into<ArchiveOperationType>,
        organization_id: uuid::Uuid,
        status: impl Into<ArchiveOperationStatus>,
        strip_prefix: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            created_at,
            deduping_strategy: None,
            destination_bucket_name: destination_bucket_name.into(),
            error_message: None,
            file_name: file_name.into(),
            file_path: None,
            file_size: None,
            file_type: file_type.into(),
            harbor_id,
            id,
            operation_type: operation_type.into(),
            organization_id,
            prefix: None,
            status: status.into(),
            strip_prefix,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketArchiveOperation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("deduping_strategy")?;
        let field_3 = fields.required("destination_bucket_name")?;
        let field_4 = fields.optional("error_message")?;
        let field_5 = fields.required("file_name")?;
        let field_6 = fields.optional("file_path")?;
        let field_7 = fields.optional("file_size")?;
        let field_8 = fields.required("file_type")?;
        let field_9 = fields.required("harbor_id")?;
        let field_10 = fields.required("id")?;
        let field_11 = fields.required("operation_type")?;
        let field_12 = fields.required("organization_id")?;
        let field_13 = fields.optional("prefix")?;
        let field_14 = fields.required("status")?;
        let field_15 = fields.required("strip_prefix")?;
        let field_16 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            created_at: field_1,
            deduping_strategy: field_2,
            destination_bucket_name: field_3,
            error_message: field_4,
            file_name: field_5,
            file_path: field_6,
            file_size: field_7,
            file_type: field_8,
            harbor_id: field_9,
            id: field_10,
            operation_type: field_11,
            organization_id: field_12,
            prefix: field_13,
            status: field_14,
            strip_prefix: field_15,
            updated_at: field_16,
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
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "deduping_strategy", &self.deduping_strategy)?;
        out.put("destination_bucket_name", &self.destination_bucket_name)?;
        crate::models::codec::put_some(out, "error_message", &self.error_message)?;
        out.put("file_name", &self.file_name)?;
        crate::models::codec::put_some(out, "file_path", &self.file_path)?;
        crate::models::codec::put_some(out, "file_size", &self.file_size)?;
        out.put("file_type", &self.file_type)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("operation_type", &self.operation_type)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        out.put("status", &self.status)?;
        out.put("strip_prefix", &self.strip_prefix)?;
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
