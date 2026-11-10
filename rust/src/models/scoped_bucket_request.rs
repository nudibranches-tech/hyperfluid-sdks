// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ScopedBucketRequest {
    pub bucket: String,

    /// Object-key prefixes the key is confined to within `bucket`. Empty means
    /// the whole bucket. One grant set is written per prefix.
    pub prefixes: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScopedBucketRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket: impl Into<String>) -> Self {
        Self {
            bucket: bucket.into(),
            prefixes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `prefixes`.
    #[must_use]
    pub fn prefixes(mut self, prefixes: impl Into<Vec<String>>) -> Self {
        self.prefixes = Some(prefixes.into());
        self
    }
}

impl crate::models::codec::Decode for ScopedBucketRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket")?;
        let field_1 = fields.optional("prefixes")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            prefixes: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScopedBucketRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket", &self.bucket)?;
        crate::models::codec::put_some(out, "prefixes", &self.prefixes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScopedBucketRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScopedBucketRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
