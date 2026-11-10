// this file is @generated

/// Prose (markdown).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessagePartTextVariant {
    /// opencode part id (`prt_...`). Optional for back-compat: rows from an
    /// older BFF omit it and the reducer falls back to append-only ordering.
    pub id: Option<String>,

    pub kind: String,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartTextVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(text: impl Into<String>) -> Self {
        Self {
            id: None,
            kind: "text".into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessagePartTextVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            text: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessagePartTextVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessagePartTextVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessagePartTextVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
