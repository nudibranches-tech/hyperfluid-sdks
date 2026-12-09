// this file is @generated

/// A range of commits of a branch, `base` excluded.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunCommits {
    pub base: String,

    pub head: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunCommits {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(base: impl Into<String>, head: impl Into<String>) -> Self {
        Self {
            base: base.into(),
            head: head.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunCommits {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("base")?;
        let field_1 = fields.required("head")?;
        let rest = fields.rest()?;
        Ok(Self {
            base: field_0,
            head: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunCommits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("base", &self.base)?;
        out.put("head", &self.head)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunCommits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunCommits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
