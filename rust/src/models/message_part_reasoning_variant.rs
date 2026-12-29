// this file is @generated

/// Model reasoning / thinking trace.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessagePartReasoningVariant {
    /// How long it took, in milliseconds; absent while it runs and on
    /// engines that do not say.
    pub duration_ms: Option<i64>,

    /// Id of the part (`prt_...`).
    pub id: Option<String>,

    pub kind: String,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartReasoningVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(text: impl Into<String>) -> Self {
        Self {
            duration_ms: None,
            id: None,
            kind: "reasoning".into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessagePartReasoningVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("duration_ms")?;
        let field_1 = fields.optional("id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            duration_ms: field_0,
            id: field_1,
            kind: field_2,
            text: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessagePartReasoningVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessagePartReasoningVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessagePartReasoningVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
