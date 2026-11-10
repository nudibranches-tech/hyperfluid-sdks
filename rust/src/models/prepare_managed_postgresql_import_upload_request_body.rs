// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct PrepareManagedPostgresqlImportUploadRequestBody {
    /// One of the instance's harbor's buckets, where the file is staged.
    pub bucket_name: String,

    /// Name of the file being uploaded. Sanitised server-side: the returned
    /// `file_name` is what the object key actually carries.
    pub file_name: String,

    /// Exact size of the file in bytes (at most 2 GiB). Decides between a
    /// single PUT and a multipart upload.
    pub size_bytes: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareManagedPostgresqlImportUploadRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        file_name: impl Into<String>,
        size_bytes: i64,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            file_name: file_name.into(),
            size_bytes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrepareManagedPostgresqlImportUploadRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("file_name")?;
        let field_2 = fields.required("size_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            file_name: field_1,
            size_bytes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrepareManagedPostgresqlImportUploadRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("file_name", &self.file_name)?;
        out.put("size_bytes", &self.size_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrepareManagedPostgresqlImportUploadRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrepareManagedPostgresqlImportUploadRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
