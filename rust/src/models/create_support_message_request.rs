// this file is @generated

/// A tenant reply. Deliberately just a body: there is no field a tenant could
/// set that would make this message invisible to themselves.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateSupportMessageRequest {
    pub body_markdown: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSupportMessageRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(body_markdown: impl Into<String>) -> Self {
        Self {
            body_markdown: body_markdown.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateSupportMessageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("body_markdown")?;
        let rest = fields.rest()?;
        Ok(Self {
            body_markdown: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSupportMessageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("body_markdown", &self.body_markdown)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSupportMessageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSupportMessageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
