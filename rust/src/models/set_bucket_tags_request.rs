// this file is @generated
use super::bucket_tag_input::BucketTagInput;

/// The tag set a bucket should hold, replacing the whole set (S3 semantics).
#[derive(Clone, Debug, PartialEq)]
pub struct SetBucketTagsRequest {
    /// The bucket's tags, checked as the creation checks them: at most 49
    /// (the platform's ownership tag takes the 50th), no key under the
    /// reserved prefix or `aws:`, no key twice. `[]` removes them, as
    /// `DELETE …/tags` does.
    pub tags: Vec<BucketTagInput>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetBucketTagsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tags: Vec<BucketTagInput>) -> Self {
        Self {
            tags,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetBucketTagsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            tags: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetBucketTagsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetBucketTagsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetBucketTagsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
