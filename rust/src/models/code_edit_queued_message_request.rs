// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CodeEditQueuedMessageRequest {
    /// The new text; it replaces the old one whole.
    pub content: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeEditQueuedMessageRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeEditQueuedMessageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeEditQueuedMessageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeEditQueuedMessageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeEditQueuedMessageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
