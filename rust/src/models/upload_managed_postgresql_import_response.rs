// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UploadManagedPostgresqlImportResponse {
    pub bucket_name: String,

    /// ETag of the stored object.
    pub etag: Option<String>,

    /// The sanitised file name the key ends with.
    pub file_name: String,

    /// Key to pass as `object_key` when creating the import.
    pub object_key: String,

    /// Bytes written, equal to the declared `size_bytes`.
    pub size_bytes: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UploadManagedPostgresqlImportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        file_name: impl Into<String>,
        object_key: impl Into<String>,
        size_bytes: i64,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            etag: None,
            file_name: file_name.into(),
            object_key: object_key.into(),
            size_bytes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UploadManagedPostgresqlImportResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.optional("etag")?;
        let field_2 = fields.required("file_name")?;
        let field_3 = fields.required("object_key")?;
        let field_4 = fields.required("size_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            etag: field_1,
            file_name: field_2,
            object_key: field_3,
            size_bytes: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UploadManagedPostgresqlImportResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "etag", &self.etag)?;
        out.put("file_name", &self.file_name)?;
        out.put("object_key", &self.object_key)?;
        out.put("size_bytes", &self.size_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UploadManagedPostgresqlImportResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UploadManagedPostgresqlImportResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
