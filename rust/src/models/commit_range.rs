// this file is @generated

/// A stretch of `main` no applied Change carried: `(from, to]`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CommitRange {
    pub from: String,

    pub to: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CommitRange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(from: impl Into<String>, to: impl Into<String>) -> Self {
        Self {
            from: from.into(),
            to: to.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CommitRange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            to: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CommitRange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CommitRange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CommitRange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
