// this file is @generated

/// A key of a kind's `config`, with what it means.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ConfigKeyView {
    pub key: String,

    pub what: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConfigKeyView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, what: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            what: what.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConfigKeyView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("what")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            what: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConfigKeyView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("what", &self.what)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConfigKeyView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConfigKeyView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
