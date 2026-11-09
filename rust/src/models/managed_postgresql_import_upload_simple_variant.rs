// this file is @generated

/// One `PUT` of the whole file to `upload_url`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportUploadSimpleVariant {
    pub upload_type: String,

    pub upload_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportUploadSimpleVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(upload_url: impl Into<String>) -> Self {
        Self {
            upload_type: "simple".into(),
            upload_url: upload_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlImportUploadSimpleVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("upload_type")?;
        let field_1 = fields.required("upload_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            upload_type: field_0,
            upload_url: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlImportUploadSimpleVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("upload_type", &self.upload_type)?;
        out.put("upload_url", &self.upload_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlImportUploadSimpleVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlImportUploadSimpleVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
