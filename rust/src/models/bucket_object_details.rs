// this file is @generated
use super::bucket_tag_input::BucketTagInput;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketObjectDetails {
    pub cache_control: Option<String>,

    pub content_disposition: Option<String>,

    pub content_encoding: Option<String>,

    pub content_language: Option<String>,

    pub content_type: Option<String>,

    pub etag: Option<String>,

    /// The object's `x-amz-meta-*` headers, without this prefix.
    pub metadata: std::collections::HashMap<String, String>,

    /// Absent when the storage names none: its default class.
    pub storage_class: Option<String>,

    /// Absent when the storage did not return them, for instance because it has
    /// no object tags.
    pub tags: Option<Vec<BucketTagInput>>,

    /// Absent on a bucket that was never versioned.
    pub version_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObjectDetails {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(metadata: std::collections::HashMap<String, String>) -> Self {
        Self {
            cache_control: None,
            content_disposition: None,
            content_encoding: None,
            content_language: None,
            content_type: None,
            etag: None,
            metadata,
            storage_class: None,
            tags: None,
            version_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketObjectDetails {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cache_control")?;
        let field_1 = fields.optional("content_disposition")?;
        let field_2 = fields.optional("content_encoding")?;
        let field_3 = fields.optional("content_language")?;
        let field_4 = fields.optional("content_type")?;
        let field_5 = fields.optional("etag")?;
        let field_6 = fields.required("metadata")?;
        let field_7 = fields.optional("storage_class")?;
        let field_8 = fields.optional("tags")?;
        let field_9 = fields.optional("version_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            cache_control: field_0,
            content_disposition: field_1,
            content_encoding: field_2,
            content_language: field_3,
            content_type: field_4,
            etag: field_5,
            metadata: field_6,
            storage_class: field_7,
            tags: field_8,
            version_id: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketObjectDetails {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cache_control", &self.cache_control)?;
        crate::models::codec::put_some(out, "content_disposition", &self.content_disposition)?;
        crate::models::codec::put_some(out, "content_encoding", &self.content_encoding)?;
        crate::models::codec::put_some(out, "content_language", &self.content_language)?;
        crate::models::codec::put_some(out, "content_type", &self.content_type)?;
        crate::models::codec::put_some(out, "etag", &self.etag)?;
        out.put("metadata", &self.metadata)?;
        crate::models::codec::put_some(out, "storage_class", &self.storage_class)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "version_id", &self.version_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketObjectDetails {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketObjectDetails {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
