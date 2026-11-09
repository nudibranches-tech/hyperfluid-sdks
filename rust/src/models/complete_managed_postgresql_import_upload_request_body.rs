// this file is @generated
use super::completed_part_info::CompletedPartInfo;

#[derive(Clone, Debug, PartialEq)]
pub struct CompleteManagedPostgresqlImportUploadRequestBody {
    pub bucket_name: String,

    /// The `object_key` prepare-upload returned.
    pub object_key: String,

    pub parts: Vec<CompletedPartInfo>,

    pub upload_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CompleteManagedPostgresqlImportUploadRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        object_key: impl Into<String>,
        parts: Vec<CompletedPartInfo>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            object_key: object_key.into(),
            parts,
            upload_id: upload_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CompleteManagedPostgresqlImportUploadRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("object_key")?;
        let field_2 = fields.required("parts")?;
        let field_3 = fields.required("upload_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            object_key: field_1,
            parts: field_2,
            upload_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CompleteManagedPostgresqlImportUploadRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("object_key", &self.object_key)?;
        out.put("parts", &self.parts)?;
        out.put("upload_id", &self.upload_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CompleteManagedPostgresqlImportUploadRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CompleteManagedPostgresqlImportUploadRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
