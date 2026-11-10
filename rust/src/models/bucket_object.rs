// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketObject {
    pub etag: Option<String>,

    pub key: String,

    pub last_modified: String,

    pub size: i64,

    pub storage_class: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObject {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, last_modified: impl Into<String>, size: i64) -> Self {
        Self {
            etag: None,
            key: key.into(),
            last_modified: last_modified.into(),
            size,
            storage_class: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketObject {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("etag")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("last_modified")?;
        let field_3 = fields.required("size")?;
        let field_4 = fields.optional("storage_class")?;
        let rest = fields.rest()?;
        Ok(Self {
            etag: field_0,
            key: field_1,
            last_modified: field_2,
            size: field_3,
            storage_class: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketObject {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "etag", &self.etag)?;
        out.put("key", &self.key)?;
        out.put("last_modified", &self.last_modified)?;
        out.put("size", &self.size)?;
        crate::models::codec::put_some(out, "storage_class", &self.storage_class)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketObject {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketObject {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
