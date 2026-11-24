// this file is @generated
use super::bucket_tag_input::BucketTagInput;

/// Which objects a rule applies to. Absent, or with nothing set, the whole
/// bucket.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct LifecycleFilterInput {
    pub object_size_greater_than: Option<i64>,

    pub object_size_less_than: Option<i64>,

    pub prefix: Option<String>,

    pub tags: Option<Vec<BucketTagInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LifecycleFilterInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            object_size_greater_than: None,
            object_size_less_than: None,
            prefix: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `object_size_greater_than`.
    #[must_use]
    pub fn object_size_greater_than(mut self, object_size_greater_than: impl Into<i64>) -> Self {
        self.object_size_greater_than = Some(object_size_greater_than.into());
        self
    }

    /// Sets `object_size_less_than`.
    #[must_use]
    pub fn object_size_less_than(mut self, object_size_less_than: impl Into<i64>) -> Self {
        self.object_size_less_than = Some(object_size_less_than.into());
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<BucketTagInput>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for LifecycleFilterInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("object_size_greater_than")?;
        let field_1 = fields.optional("object_size_less_than")?;
        let field_2 = fields.optional("prefix")?;
        let field_3 = fields.optional("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            object_size_greater_than: field_0,
            object_size_less_than: field_1,
            prefix: field_2,
            tags: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LifecycleFilterInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "object_size_greater_than",
            &self.object_size_greater_than,
        )?;
        crate::models::codec::put_some(out, "object_size_less_than", &self.object_size_less_than)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LifecycleFilterInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LifecycleFilterInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
