// this file is @generated
use super::completed_part_info::CompletedPartInfo;

#[derive(Clone, Debug, PartialEq)]
pub struct CompleteMultipartUploadRequest {
    /// Staging bucket (same Harbor) holding the parts; absent for transit.
    pub bucket: Option<Option<String>>,

    pub key: String,

    pub parts: Vec<CompletedPartInfo>,

    pub upload_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CompleteMultipartUploadRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        key: impl Into<String>,
        parts: Vec<CompletedPartInfo>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket: None,
            key: key.into(),
            parts,
            upload_id: upload_id.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket`.
    #[must_use]
    pub fn bucket(mut self, bucket: impl Into<String>) -> Self {
        self.bucket = Some(Some(bucket.into()));
        self
    }

    /// Sends `bucket` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket(mut self) -> Self {
        self.bucket = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CompleteMultipartUploadRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("bucket")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("parts")?;
        let field_3 = fields.required("upload_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            key: field_1,
            parts: field_2,
            upload_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CompleteMultipartUploadRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket", &self.bucket)?;
        out.put("key", &self.key)?;
        out.put("parts", &self.parts)?;
        out.put("upload_id", &self.upload_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CompleteMultipartUploadRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CompleteMultipartUploadRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
