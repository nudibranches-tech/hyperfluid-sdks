// this file is @generated
use super::multipart_part_url::MultipartPartUrl;

/// Multipart upload for large files.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrepareArchiveImportResponseMultipartVariant {
    /// The explicit staging bucket; absent for a transit upload, in which
    /// case complete and abort omit it too.
    pub bucket: Option<String>,

    pub file_path: String,

    pub key: String,

    pub part_size: i64,

    pub part_urls: Vec<MultipartPartUrl>,

    pub upload_id: String,

    /// The transit upload reservation `archive-import` names.
    pub upload_operation_id: Option<uuid::Uuid>,

    pub upload_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareArchiveImportResponseMultipartVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        file_path: impl Into<String>,
        key: impl Into<String>,
        part_size: i64,
        part_urls: Vec<MultipartPartUrl>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket: None,
            file_path: file_path.into(),
            key: key.into(),
            part_size,
            part_urls,
            upload_id: upload_id.into(),
            upload_operation_id: None,
            upload_type: "multipart".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrepareArchiveImportResponseMultipartVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bucket")?;
        let field_1 = fields.required("file_path")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("part_size")?;
        let field_4 = fields.required("part_urls")?;
        let field_5 = fields.required("upload_id")?;
        let field_6 = fields.optional("upload_operation_id")?;
        let field_7 = fields.required("upload_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            file_path: field_1,
            key: field_2,
            part_size: field_3,
            part_urls: field_4,
            upload_id: field_5,
            upload_operation_id: field_6,
            upload_type: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrepareArchiveImportResponseMultipartVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket", &self.bucket)?;
        out.put("file_path", &self.file_path)?;
        out.put("key", &self.key)?;
        out.put("part_size", &self.part_size)?;
        out.put("part_urls", &self.part_urls)?;
        out.put("upload_id", &self.upload_id)?;
        crate::models::codec::put_some(out, "upload_operation_id", &self.upload_operation_id)?;
        out.put("upload_type", &self.upload_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrepareArchiveImportResponseMultipartVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrepareArchiveImportResponseMultipartVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
