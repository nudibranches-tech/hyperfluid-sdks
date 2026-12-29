// this file is @generated

/// Simple single PUT upload for files below the multipart threshold.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrepareArchiveImportResponseSimpleVariant {
    /// The explicit staging bucket; absent for a transit upload.
    pub bucket: Option<String>,

    pub file_path: String,

    /// The transit upload reservation `archive-import` names.
    pub upload_operation_id: Option<uuid::Uuid>,

    pub upload_type: String,

    pub upload_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareArchiveImportResponseSimpleVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(file_path: impl Into<String>, upload_url: impl Into<String>) -> Self {
        Self {
            bucket: None,
            file_path: file_path.into(),
            upload_operation_id: None,
            upload_type: "simple".into(),
            upload_url: upload_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrepareArchiveImportResponseSimpleVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bucket")?;
        let field_1 = fields.required("file_path")?;
        let field_2 = fields.optional("upload_operation_id")?;
        let field_3 = fields.required("upload_type")?;
        let field_4 = fields.required("upload_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            file_path: field_1,
            upload_operation_id: field_2,
            upload_type: field_3,
            upload_url: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrepareArchiveImportResponseSimpleVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket", &self.bucket)?;
        out.put("file_path", &self.file_path)?;
        crate::models::codec::put_some(out, "upload_operation_id", &self.upload_operation_id)?;
        out.put("upload_type", &self.upload_type)?;
        out.put("upload_url", &self.upload_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrepareArchiveImportResponseSimpleVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrepareArchiveImportResponseSimpleVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
