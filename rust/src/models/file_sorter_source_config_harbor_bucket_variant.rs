// this file is @generated

/// ADR-0008 path: resolve via Harbor-scoped HFBucket CRD.
#[derive(Clone, Debug, PartialEq)]
pub struct FileSorterSourceConfigHarborBucketVariant {
    /// HFBucket CRD name (must be Ready)
    pub bucket_name: String,

    /// Optional folder prefix within the bucket
    pub folder_prefix: Option<String>,

    /// Harbor UUID that owns the bucket
    pub harbor_id: uuid::Uuid,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSorterSourceConfigHarborBucketVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, harbor_id: uuid::Uuid) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            folder_prefix: None,
            harbor_id,
            r#type: "harbor_bucket".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `folder_prefix`.
    #[must_use]
    pub fn folder_prefix(mut self, folder_prefix: impl Into<String>) -> Self {
        self.folder_prefix = Some(folder_prefix.into());
        self
    }
}

impl crate::models::codec::Decode for FileSorterSourceConfigHarborBucketVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.optional("folder_prefix")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            folder_prefix: field_1,
            harbor_id: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileSorterSourceConfigHarborBucketVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "folder_prefix", &self.folder_prefix)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileSorterSourceConfigHarborBucketVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileSorterSourceConfigHarborBucketVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
