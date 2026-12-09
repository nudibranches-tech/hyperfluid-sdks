// this file is @generated

/// Parts left out to keep the transcript under 4 MiB: the oldest after the prompt.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TranscriptPartOmittedVariant {
    pub count: i32,

    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TranscriptPartOmittedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i32) -> Self {
        Self {
            count,
            kind: "omitted".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TranscriptPartOmittedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            kind: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TranscriptPartOmittedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TranscriptPartOmittedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TranscriptPartOmittedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
