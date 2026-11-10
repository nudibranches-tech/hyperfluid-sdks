// this file is @generated

/// Simple single PUT upload for files below the multipart threshold.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrepareArchiveImportResponseSimpleVariant {
    pub file_path: String,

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
            file_path: file_path.into(),
            upload_type: "simple".into(),
            upload_url: upload_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrepareArchiveImportResponseSimpleVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("file_path")?;
        let field_1 = fields.required("upload_type")?;
        let field_2 = fields.required("upload_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            file_path: field_0,
            upload_type: field_1,
            upload_url: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrepareArchiveImportResponseSimpleVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("file_path", &self.file_path)?;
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
