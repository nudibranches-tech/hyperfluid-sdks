// this file is @generated

/// An object version a versioned delete named, as the gateway records it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct S3VersionedKey {
    pub key: String,

    pub version_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3VersionedKey {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, version_id: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            version_id: version_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for S3VersionedKey {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("version_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            version_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for S3VersionedKey {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("version_id", &self.version_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for S3VersionedKey {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for S3VersionedKey {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
