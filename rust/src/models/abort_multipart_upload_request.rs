// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AbortMultipartUploadRequest {
    pub bucket: String,

    pub key: String,

    pub upload_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AbortMultipartUploadRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket: impl Into<String>,
        key: impl Into<String>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket: bucket.into(),
            key: key.into(),
            upload_id: upload_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AbortMultipartUploadRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("upload_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            key: field_1,
            upload_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AbortMultipartUploadRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket", &self.bucket)?;
        out.put("key", &self.key)?;
        out.put("upload_id", &self.upload_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AbortMultipartUploadRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AbortMultipartUploadRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
