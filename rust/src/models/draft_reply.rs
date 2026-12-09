// this file is @generated

/// The Builder's answer, in plain words.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftReply {
    pub answer: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftReply {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(answer: impl Into<String>) -> Self {
        Self {
            answer: answer.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftReply {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answer")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftReply {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answer", &self.answer)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftReply {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftReply {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
