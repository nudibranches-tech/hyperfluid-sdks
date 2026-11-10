// this file is @generated
use super::managed_postgresql_import_upload::ManagedPostgresqlImportUpload;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrepareManagedPostgresqlImportUploadResponse {
    pub bucket_name: String,

    /// When the upload URLs stop working.
    pub expires_at: chrono::DateTime<chrono::Utc>,

    /// The sanitised file name the key ends with.
    pub file_name: String,

    /// Key to pass as `object_key` when creating the import.
    pub object_key: String,

    pub upload: ManagedPostgresqlImportUpload,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareManagedPostgresqlImportUploadResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        expires_at: chrono::DateTime<chrono::Utc>,
        file_name: impl Into<String>,
        object_key: impl Into<String>,
        upload: impl Into<ManagedPostgresqlImportUpload>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            expires_at,
            file_name: file_name.into(),
            object_key: object_key.into(),
            upload: upload.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrepareManagedPostgresqlImportUploadResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("expires_at")?;
        let field_2 = fields.required("file_name")?;
        let field_3 = fields.required("object_key")?;
        let field_4 = fields.required("upload")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            expires_at: field_1,
            file_name: field_2,
            object_key: field_3,
            upload: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrepareManagedPostgresqlImportUploadResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("file_name", &self.file_name)?;
        out.put("object_key", &self.object_key)?;
        out.put("upload", &self.upload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrepareManagedPostgresqlImportUploadResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrepareManagedPostgresqlImportUploadResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
